package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;

import org.firstinspires.ftc.teamcode.command.AutoCommandFactory;
import org.firstinspires.ftc.teamcode.subsystem.ImuSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.RampDoorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.VoltageSubsystem;
import org.firstinspires.ftc.teamcode.util.Alliance;

@Autonomous(name = "Wait Shoot Then ParkAuto")
public class WaitnShootThenParkAuto extends OpModeBase {

  private MecanumDriveSubsystem mecanumDriveSubsystem;
  private ImuSubsystem imuSubsystem;
  private AutoCommandFactory autoCommandFactory;
  private VoltageSubsystem voltageSubsystem;
  private IntakeSubsystem intakeSubsystem;
  private RampDoorSubsystem rampDoorSubsystem;
  private ShooterSubsystem shooterSubsystem;
  private LimelightSubsystem limeLightSubsystem;

  @Override
  public void setupOpMode() {
    mecanumDriveSubsystem = new MecanumDriveSubsystem(hardwareMap);
    imuSubsystem = new ImuSubsystem(hardwareMap, telemetry);
    voltageSubsystem = new VoltageSubsystem(hardwareMap);
    // intakeSubsystem = new IntakeSubsystem(hardwareMap);
    limeLightSubsystem = new LimelightSubsystem(hardwareMap, telemetry, getAlliance());
    //rampDoorSubsystem = new RampDoorSubsystem(hardwareMap, telemetry);
    // shooterSubsystem = new ShooterSubsystem(hardwareMap, telemetry);
    autoCommandFactory = new AutoCommandFactory(mecanumDriveSubsystem, imuSubsystem, telemetry, getAlliance(), voltageSubsystem, shooterSubsystem, rampDoorSubsystem, limeLightSubsystem);
    register(voltageSubsystem /*, rampDoorSubsystem, shooterSubsystem*/);
    Command Bob = autoCommandFactory.Waitthenfire();
    schedule(Bob);
  }

  @Override
  public double[] getStartingPose() {
    // blue - return new double[]{82.7, 8, 0};
    return new double[]{58.4, 133, 180};
  }

  // TODO split into RED and BLUE op modes
  public Alliance getAlliance() {
    return Alliance.RED;
  }
}

