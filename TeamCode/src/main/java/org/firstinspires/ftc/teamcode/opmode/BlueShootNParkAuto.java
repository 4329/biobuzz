package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.util.Alliance;

@Autonomous(name = "blueshootnpark", group = "blue"
)
public class BlueShootNParkAuto extends ShootNParkAuto {
    @Override
    public Alliance getAlliance() {
        return Alliance.BLUE;
    }
}
