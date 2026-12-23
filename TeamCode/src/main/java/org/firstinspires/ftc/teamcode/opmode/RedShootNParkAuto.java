package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.util.Alliance;

@Autonomous(name = "RedShootNPark", group = "red")
public class RedShootNParkAuto extends ShootNParkAuto {
    @Override
    public Alliance getAlliance() {
        return Alliance.RED;
    }
}
