package org.firstinspires.ftc.teamcode.opmode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.seattlesolvers.solverslib.command.CommandOpMode;

import org.firstinspires.ftc.teamcode.subsystem.OdometrySubsystem;
import org.firstinspires.ftc.teamcode.subsystem.TelemetryUpdateSubsystem;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.CommandLogger;
import org.firstinspires.ftc.teamcode.util.TelemetryLogger;
import org.psilynx.psikit.core.Logger;
import org.psilynx.psikit.ftc.FtcLogTuning;
import org.psilynx.psikit.ftc.FtcLoggingSession;
import org.psilynx.psikit.ftc.autolog.PsiKitAutoLogSettings;

public abstract class OpModeBase extends CommandOpMode {
  TelemetryUpdateSubsystem telemetryUpdateSubsystem;
  OdometrySubsystem odometrySubsystem;
  private final FtcLoggingSession logginSession = new FtcLoggingSession();

  @Override
  public void initialize() {
    telemetry = new MultipleTelemetry(telemetry, new TelemetryLogger(), FtcDashboard.getInstance().getTelemetry());
    odometrySubsystem = new OdometrySubsystem(hardwareMap, telemetry);
    double[] startingPose = getStartingPose();
    odometrySubsystem.setPose(startingPose[0], startingPose[1], startingPose[2]);
    PsiKitAutoLogSettings.enabledByDefault = true;
    FtcLogTuning.bulkOnlyLogging = true;
    logginSession.start(this, 5000);
    CommandLogger.init();

    telemetryUpdateSubsystem = new TelemetryUpdateSubsystem(telemetry);

    register(telemetryUpdateSubsystem, odometrySubsystem);

    setupOpMode();
  }

  @Override
  public void run() {
    double beforeStart = Logger.getRealTimestamp();
    Logger.periodicBeforeUser();
    logginSession.logOncePerLoop(this);

    double beforeUserEnd = Logger.getRealTimestamp();

    super.run();

    double afterUserStart = Logger.getRealTimestamp();
    Logger.periodicAfterUser(afterUserStart - beforeUserEnd, beforeUserEnd - beforeStart);
  }

  @Override
  public void reset() {
    try {
      super.reset();
    } finally {
      logginSession.end();
    }
  }

  @Override
  public void end() {
    super.end();
    logginSession.end();
  }

  public abstract void setupOpMode();

  public abstract Alliance getAlliance();

  public double[] getStartingPose() {
    return new double[]{0, 0, 0};
  }
}
