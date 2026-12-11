package org.firstinspires.ftc.teamcode.opmode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandOpMode;

import org.firstinspires.ftc.teamcode.command.AutoCommandFactory;
import org.firstinspires.ftc.teamcode.subsystem.ImuSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.RampDoorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.TelemetryUpdateSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.VoltageSubsystem;
import org.firstinspires.ftc.teamcode.util.Alliance;

@Autonomous(name = "Wait Shoot Then ParkAuto")
public class WaitnShootThenParkAuto extends CommandOpMode {


    private MecanumDriveSubsystem mecanumDriveSubsystem;
    private TelemetryUpdateSubsystem telemetryUpdateSubsystem;
    private ImuSubsystem imuSubsystem;
    private AutoCommandFactory autoCommandFactory;
    private VoltageSubsystem voltageSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private RampDoorSubsystem rampDoorSubsystem;
    private ShooterSubsystem shooterSubsystem;
    private LimelightSubsystem limeLightSubsystem;

    @Override
    public void initialize() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        //LoggingUtil.enableCommandLogging();
        mecanumDriveSubsystem = new MecanumDriveSubsystem(hardwareMap);
        telemetryUpdateSubsystem = new TelemetryUpdateSubsystem(telemetry);
        imuSubsystem = new ImuSubsystem(hardwareMap, telemetry);
        voltageSubsystem = new VoltageSubsystem(hardwareMap);
        // intakeSubsystem = new IntakeSubsystem(hardwareMap);
        limeLightSubsystem = new LimelightSubsystem(hardwareMap, telemetry, getAlliance());
        //rampDoorSubsystem = new RampDoorSubsystem(hardwareMap, telemetry);
        // shooterSubsystem = new ShooterSubsystem(hardwareMap, telemetry);
        autoCommandFactory = new AutoCommandFactory(mecanumDriveSubsystem, imuSubsystem, telemetry, getAlliance(), voltageSubsystem, shooterSubsystem, rampDoorSubsystem, limeLightSubsystem);
        register(telemetryUpdateSubsystem, voltageSubsystem /*rampDoorSubsystem*/);
        Command Bob = autoCommandFactory.Waitthenfire();
        schedule(Bob);
    }

    public Alliance getAlliance() {
        return Alliance.RED;
    }
}

