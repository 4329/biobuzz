package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.util.Alliance;

@TeleOp(name = "Red Teleop", group = "red")
public class RedTeleop extends Teleop {
  @Override
  public Alliance getAlliance() {
    return Alliance.RED;

  }
}
