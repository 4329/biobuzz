package org.firstinspires.ftc.teamcode.command;


import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.util.FrcPidController;

public class LineUpCommand extends CommandBase {
    private final LimelightSubsystem lls;
    private final MecanumDriveSubsystem driving;
    private FrcPidController dip;

    public LineUpCommand(LimelightSubsystem lls, MecanumDriveSubsystem driving) {
        this.lls = lls;
        this.driving = driving;
        addRequirements(lls, driving);
        dip = new FrcPidController(0.0025, 0, 0.00125);
    }

    @Override
    public void initialize() {
        dip.setSetpoint(0);
        dip.setTolerance(.4);
    }

    @Override
    public void execute() {
        if (lls.isTv()) {
            double tx = lls.getTx();
            double output = dip.calculate(tx);
            output = Range.clip(output, -.7, .7);
            driving.drive(0, 0, -output);
        } else {
            driving.stop();
        }
    }

    @Override
    public void end(boolean interrupted) {
        driving.stop();
    }

    @Override
    public boolean isFinished() {
        return dip.atSetpoint() || !lls.isTv();

    }
}
