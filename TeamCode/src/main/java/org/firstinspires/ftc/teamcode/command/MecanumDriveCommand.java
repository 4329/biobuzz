package org.firstinspires.ftc.teamcode.command;

import static org.firstinspires.ftc.teamcode.util.RobotConfig.REGULAR_DRIVE_DIVISOR;
import static org.firstinspires.ftc.teamcode.util.RobotConfig.SLOW_DRIVE_DIVISOR;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystem.ImuSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.MecanumDriveSubsystem;

import java.util.function.Supplier;

public class MecanumDriveCommand extends CommandBase {
    private MecanumDriveSubsystem mecanumDriveSubsystem;
    private Supplier<Double> forwardDrive;
    private final ImuSubsystem imuSubsystem;
    private Supplier<Double> strafeDrive;
    private Supplier<Double> turnDrive;
    private Supplier<Boolean> speedBoost;
    private Supplier<Boolean> slowMode;
    private final Supplier<Boolean> roboSupplier;
    private final Supplier<Boolean> fieldSupplier;
    private boolean roboMode = true;
    private final Telemetry telemetry;

    public MecanumDriveCommand(MecanumDriveSubsystem mecanumDriveSubsystem, ImuSubsystem imuSubsystem, Supplier<Double> strafeDrive, Supplier<Double> forwardDrive, Supplier<Double> turnDrive, Supplier<Boolean> speedBoost, Supplier<Boolean> slowMode, Supplier<Boolean> roboSupplier, Supplier<Boolean> fieldSupplier, Telemetry telemetry) {
        this.mecanumDriveSubsystem = mecanumDriveSubsystem;
        this.imuSubsystem = imuSubsystem;
        this.strafeDrive = strafeDrive;
        this.forwardDrive = forwardDrive;
        this.turnDrive = turnDrive;
        this.speedBoost = speedBoost;
        this.slowMode = slowMode;
        this.roboSupplier = roboSupplier;
        this.fieldSupplier = fieldSupplier;
        this.telemetry = telemetry;
        addRequirements(mecanumDriveSubsystem);
    }

    @Override
    public void execute() {
        double strafe, forward, turn;
        if (roboSupplier.get()) {
            roboMode = true;
        }
        if (fieldSupplier.get()) {
            roboMode = false;
        }

        if (speedBoost.get()) {
            strafe = strafeDrive.get();
            forward = forwardDrive.get();
            turn = turnDrive.get();
        } else if (slowMode.get()) {
            strafe = strafeDrive.get() / SLOW_DRIVE_DIVISOR;
            forward = forwardDrive.get() / SLOW_DRIVE_DIVISOR;
            turn = turnDrive.get() / SLOW_DRIVE_DIVISOR;

        } else {
            strafe = strafeDrive.get() / REGULAR_DRIVE_DIVISOR;
            forward = forwardDrive.get() / REGULAR_DRIVE_DIVISOR;
            turn = turnDrive.get() / REGULAR_DRIVE_DIVISOR;
        }
        if (roboMode) {
            mecanumDriveSubsystem.drive(strafe, forward, turn);
        } else {
            mecanumDriveSubsystem.driveFieldOriented(strafe, forward, turn, imuSubsystem.getHeading());
        }


    }
}
