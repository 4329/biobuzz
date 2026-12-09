package org.firstinspires.ftc.teamcode.command;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;

public class WaitForTargetCommand extends CommandBase {
    private final LimelightSubsystem lls;

    public WaitForTargetCommand(LimelightSubsystem lls) {
        this.lls = lls;
    }

    @Override
    public boolean isFinished() {
        return lls.isTv();
    }
}
