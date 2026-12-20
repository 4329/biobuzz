package org.firstinspires.ftc.teamcode.subsystem;

import android.util.Log;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.psilynx.psikit.core.Logger;
import org.psilynx.psikit.core.wpi.math.Pose2d;
import org.psilynx.psikit.core.wpi.math.Rotation2d;
import org.psilynx.psikit.ftc.autolog.PsiKitNoAutoLog;

@PsiKitNoAutoLog
public class OdometrySubsystem extends SubsystemBase {
  private SparkFunOTOS otos = null;
  private final Telemetry telemetry;
  private SparkFunOTOS.Pose2D rawPose;

  public OdometrySubsystem(HardwareMap hardwareMap, Telemetry telemetry) {
    this.otos = hardwareMap.get(SparkFunOTOS.class, "otos");
    this.telemetry = telemetry;
    setupOtos();
  }

  private void setupOtos() {
    otos.setLinearUnit(DistanceUnit.INCH);
    otos.setAngularUnit(AngleUnit.DEGREES);

    SparkFunOTOS.Pose2D offset = new SparkFunOTOS.Pose2D(0, 0, 0);
    otos.setOffset(offset);
    otos.setLinearScalar(1.0);
    otos.setAngularScalar(1.0);
    otos.calibrateImu();
    otos.resetTracking();

    SparkFunOTOS.Pose2D currentPosition = new SparkFunOTOS.Pose2D(0, 0, 0);
    otos.setPosition(currentPosition);

    SparkFunOTOS.Version hwVersion = new SparkFunOTOS.Version();
    SparkFunOTOS.Version fwVersion = new SparkFunOTOS.Version();
    otos.getVersionInfo(hwVersion, fwVersion);


    telemetry.addLine("OTOS configured! Press start to get position data!");
    telemetry.addLine();
    telemetry.addLine(String.format("OTOS Hardware Version: v%d.%d", hwVersion.major, hwVersion.minor));
    telemetry.addLine(String.format("OTOS Firmware Version: v%d.%d", fwVersion.major, fwVersion.minor));
  }

  public void setPose(double x, double y, double h) {
    otos.setPosition(new SparkFunOTOS.Pose2D(x, y, h));
  }

  @Override
  public void periodic() {
    super.periodic();
    rawPose = otos.getPosition();
    if (rawPose != null) {
      Log.i("otos POS: ", rawPose.toString());
      telemetry.addData("pose/x", rawPose.x);
      telemetry.addData("pose/y", rawPose.y);
      telemetry.addData("pose/heading", rawPose.h);
      telemetry.addData("pose", "valid");
      Pose2d pose = new Pose2d(
          DistanceUnit.INCH.toMeters(72.0 - rawPose.y),
          DistanceUnit.INCH.toMeters(rawPose.x - 72.0),
          new Rotation2d(AngleUnit.DEGREES.toRadians(rawPose.h) - Math.PI / 2.0)
      );
      Logger.recordOutput("Odometry/RobotPose", pose);
    } else {
      telemetry.addData("pose", "invalid");
    }
  }

  public SparkFunOTOS.Pose2D getPose() {
    return rawPose;
  }
}