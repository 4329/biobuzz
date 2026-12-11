package org.firstinspires.ftc.teamcode.subsystem;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

@Config
public class IntakeSubsystem extends SubsystemBase {
    private final DcMotorEx intakeTheRickrollMotor;
    private Servo ls;
    private Servo rs;
    public static double INTAKE_SPEED = 1;
    public static double OUTTAKE_SPEED = -1;
    public static double UP_POSITION = 0;
    public static double DOWN_POSITION = 0.99;

    public IntakeSubsystem(HardwareMap hm) {
        this.intakeTheRickrollMotor = hm.get(DcMotorEx.class, "intake");
        this.ls = hm.get(Servo.class, "ls");
        this.rs = hm.get(Servo.class, "rs");
    }

    public void intake() {
        intakeTheRickrollMotor.setPower(INTAKE_SPEED);
        ls.setPosition(DOWN_POSITION);
        rs.setPosition(DOWN_POSITION);
    }

    public void outtake() {
        intakeTheRickrollMotor.setPower(OUTTAKE_SPEED);
    }

    public void em_stop() {
        intakeTheRickrollMotor.setPower(0);
        ls.setPosition(UP_POSITION);
        rs.setPosition(UP_POSITION);
    }
}