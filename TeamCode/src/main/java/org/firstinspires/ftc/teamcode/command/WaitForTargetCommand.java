package org.firstinspires.ftc.teamcode.command;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.util.Timing;

import org.firstinspires.ftc.teamcode.subsystem.LimelightSubsystem;

import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class WaitForTargetCommand extends CommandBase {
    private final LimelightSubsystem lls;


    private final Consumer<Boolean> b00;

    private final Timing.Timer timerOfBob;

    public WaitForTargetCommand(LimelightSubsystem lls, Consumer<Boolean> b00
    ) {
        this.lls = lls;
        this.b00 = b00;
        timerOfBob = new Timing.Timer(25, TimeUnit.SECONDS);
    }

    @Override
    public void execute() {
        if (!timerOfBob.isTimerOn()) {
            timerOfBob.start();
        }
    }

    @Override
    public boolean isFinished() {
        return lls.isTv() || timerOfBob.done();

    }

    @Override
    public void end(boolean interrupted) {
        b00.accept(interrupted);
        timerOfBob.pause();
    }


}



