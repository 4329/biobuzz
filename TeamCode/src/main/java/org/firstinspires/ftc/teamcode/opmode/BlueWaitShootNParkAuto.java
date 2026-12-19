package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.util.Alliance;

@Autonomous(name = "Blue waitnshootNparkAuto", group = "blue")
public class BlueWaitShootNParkAuto extends WaitnShootThenParkAuto {
    @Override
    public Alliance getAlliance() {
        return Alliance.BLUE;
    }
}
