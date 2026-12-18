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
    public static double UP_POSITION_R = 0.02;
    public static double DOWN_POSITION_R = 0.25;
    public static double UP_POSITION_L = 0.05;
    public static double DOWN_POSITION_L = 0.32;

    public IntakeSubsystem(HardwareMap hm) {
        this.intakeTheRickrollMotor = hm.get(DcMotorEx.class, "intake");
        this.ls = hm.get(Servo.class, "ls");
        this.rs = hm.get(Servo.class, "rs");
        this.rs.setDirection(Servo.Direction.REVERSE);
        upMiniSaws();
    }

    public void intake() {
        intakeTheRickrollMotor.setPower(INTAKE_SPEED);
    }

    public void outtake() {
        intakeTheRickrollMotor.setPower(OUTTAKE_SPEED);

    }

    public void em_stop() {
        intakeTheRickrollMotor.setPower(0);

    }

    public void downMiniSaws() {
        ls.setPosition(DOWN_POSITION_L);
        rs.setPosition(DOWN_POSITION_R);
    }

    public void upMiniSaws() {
        ls.setPosition(UP_POSITION_L);
        rs.setPosition(UP_POSITION_R);
    }
}