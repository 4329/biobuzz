package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.util.Alliance;
@Autonomous(name = "redwaitshootnparkauto", group = "red ")
public class redwaitshootnparkauto extends WaitnShootThenParkAuto{
    @Override
    public Alliance getAlliance() {
        return Alliance.RED;
    }
}
