package org.firstinspires.ftc.teamcode.command;


import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.util.FrcPidController;

@Config
public class LineUpCommand extends CommandBase {
    public static double LINE_UP_P = 0.031;
    public static double LINE_UP_I = 0;
    public static double LINE_UP_D = 0.0001;
    private final LimelightSubsystem lls;
    private final MecanumDriveSubsystem driving;
    private FrcPidController dip;

    public LineUpCommand(LimelightSubsystem lls, MecanumDriveSubsystem driving) {
        this.lls = lls;
        this.driving = driving;
        addRequirements(lls, driving);
        dip = new FrcPidController(LINE_UP_P, LINE_UP_I, LINE_UP_D);
    }

    @Override
    public void initialize() {
        dip.setSetpoint(0);
        dip.setTolerance(.4);
    }

    @Override
    public void execute() {
        if (lls.isTv()) {
            dip.setPID(LINE_UP_P, LINE_UP_I, LINE_UP_D);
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
