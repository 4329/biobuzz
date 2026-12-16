package org.firstinspires.ftc.teamcode.command;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;

import java.util.function.Consumer;

public class WaitForTargetCommand extends CommandBase {
    private final LimelightSubsystem lls;


    private final Consumer<Boolean> b00;

    public WaitForTargetCommand(LimelightSubsystem lls, Consumer<Boolean> b00
    ) {
        this.lls = lls;
        this.b00 = b00;
    }


    @Override
    public boolean isFinished() {
        return lls.isTv();
    }

    @Override
    public void end(boolean interrupted) {
        b00.accept(interrupted);
    }


}



