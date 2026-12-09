package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.Alliance;

public class LimelightSubsystem extends SubsystemBase {
    private final HardwareMap hm;
    private final Telemetry tele;
    private final Alliance ally;
    private Limelight3A limelight;
    private double tx;
    private boolean tv;

    public LimelightSubsystem(HardwareMap hm, Telemetry tele, Alliance ally) {
        this.hm = hm;
        this.tele = tele;
        this.ally = ally;
        limelight = hm.get(Limelight3A.class, "limelight");
        tele.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(ally.pipeline);
        limelight.start();
    }

    @Override
    public void periodic() {
        LLResult result = limelight.getLatestResult();
        if (result.isValid()) {
            tx = result.getTx();
            tv = true;
            tele.addData("tx", tx);
            tele.addData("tv", tv);

        } else {
            tv = false;
            tele.addData("tx", tx);
            tele.addData("tv", tv);
        }
    }

    public double getTx() {
        return tx;
    }

    public boolean isTv() {
        return tv;
    }
}

