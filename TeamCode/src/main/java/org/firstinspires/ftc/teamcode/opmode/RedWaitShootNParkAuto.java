package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.util.Alliance;

@Autonomous(name = "Red Wait ShootNParkAuto", group = "red")
public class RedWaitShootNParkAuto extends WaitnShootThenParkAuto {
  @Override
  public Alliance getAlliance() {
    return Alliance.RED;
  }
}
