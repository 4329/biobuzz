package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.command.AutoCommandFactory;
import org.firstinspires.ftc.teamcode.command.IntakeCommand;
import org.firstinspires.ftc.teamcode.command.IntakeSlowerCommand;
import org.firstinspires.ftc.teamcode.command.LineUpCommand;
import org.firstinspires.ftc.teamcode.command.MecanumDpadCommand;
import org.firstinspires.ftc.teamcode.command.MecanumDriveCommand;
import org.firstinspires.ftc.teamcode.command.OuttakeCommand;
import org.firstinspires.ftc.teamcode.command.RampDoorCloseCommand;
import org.firstinspires.ftc.teamcode.command.RampDoorOpenCommand;
import org.firstinspires.ftc.teamcode.subsystem.ImuSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.RampDoorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.VoltageSubsystem;

public abstract class Teleop extends OpModeBase {
    private LimelightSubsystem lls;
    private GamepadEx driver, operator;
    private ImuSubsystem imuSubsystem;
    private AutoCommandFactory autoCommandFactory;
    private VoltageSubsystem voltageSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private RampDoorSubsystem rampDoorSubsystem;
    private ShooterSubsystem shooterSubsystem;

    @Override
    public void setupOpMode() {
        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);
        MecanumDriveSubsystem mecanumDriveSubsystem = new MecanumDriveSubsystem(hardwareMap);
        imuSubsystem = new ImuSubsystem(hardwareMap, telemetry);
        voltageSubsystem = new VoltageSubsystem(hardwareMap);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        lls = new LimelightSubsystem(hardwareMap, telemetry, getAlliance());
        rampDoorSubsystem = new RampDoorSubsystem(hardwareMap, telemetry);
        shooterSubsystem = new ShooterSubsystem(hardwareMap, telemetry);
        autoCommandFactory = new AutoCommandFactory(mecanumDriveSubsystem, imuSubsystem, telemetry, getAlliance(), voltageSubsystem, shooterSubsystem, rampDoorSubsystem, lls);
        MecanumDriveCommand mecanumDriveCommand = new MecanumDriveCommand(
                mecanumDriveSubsystem,
                imuSubsystem,
                () -> driver.getLeftX(),
                () -> driver.getLeftY(),
                () -> driver.getRightX(),
                () -> driver.getButton(GamepadKeys.Button.LEFT_BUMPER),
                () -> driver.getButton(GamepadKeys.Button.A),
                () -> driver.getButton(GamepadKeys.Button.START),
                () -> driver.getButton(GamepadKeys.Button.BACK),
                telemetry
        );
        driver.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whileHeld(new MecanumDpadCommand(mecanumDriveSubsystem, () -> driver.getButton(GamepadKeys.Button.B), 1, 0, telemetry));
        driver.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whileHeld(new MecanumDpadCommand(mecanumDriveSubsystem, () -> driver.getButton(GamepadKeys.Button.B), 0, -1, telemetry));
        driver.getGamepadButton(GamepadKeys.Button.DPAD_UP).whileHeld(new MecanumDpadCommand(mecanumDriveSubsystem, () -> driver.getButton(GamepadKeys.Button.B), 0, 1, telemetry));
        driver.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whileHeld(new MecanumDpadCommand(mecanumDriveSubsystem, () -> driver.getButton(GamepadKeys.Button.B), -1, 0, telemetry));
        driver.getGamepadButton(GamepadKeys.Button.B).whenPressed(new InstantCommand(() -> imuSubsystem.reset()));
        driver.getGamepadButton(GamepadKeys.Button.Y).whenPressed(new LineUpCommand(lls, mecanumDriveSubsystem));
        mecanumDriveSubsystem.setDefaultCommand(mecanumDriveCommand);
        operator.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whileHeld(new IntakeCommand(intakeSubsystem));
        operator.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whileHeld(new OuttakeCommand(intakeSubsystem));
        operator.getGamepadButton(GamepadKeys.Button.X).whileHeld(new IntakeSlowerCommand(intakeSubsystem));
        operator.getGamepadButton(GamepadKeys.Button.A).whenPressed(new RampDoorOpenCommand(rampDoorSubsystem, telemetry));
        operator.getGamepadButton(GamepadKeys.Button.B).whenPressed(new RampDoorCloseCommand(rampDoorSubsystem, telemetry));
        operator.getGamepadButton(GamepadKeys.Button.Y).whileHeld(autoCommandFactory.shootPollen());
        operator.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(new InstantCommand(() -> intakeSubsystem.upMiniSaws()));
        operator.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(new InstantCommand(() -> intakeSubsystem.downMiniSaws()));
        //register(voltageSubsystem);
        register(voltageSubsystem, shooterSubsystem, rampDoorSubsystem);
    }

    @Override
    public double[] getStartingPose() {
        SparkFunOTOS.Pose2D pose = odometrySubsystem.getPose();
        if (pose != null) {
            return new double[]{pose.x, pose.y, pose.h};
        } else {
            return new double[]{0, 0, 0};
        }
    }
}