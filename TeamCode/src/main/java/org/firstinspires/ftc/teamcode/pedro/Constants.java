package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static Follower create(HardwareMap h) {
        // return new Follower(Drivetrain, Localizer, Foresight);
        return null;
    }

    public static OTOSConfig localizerConfig = new OTOSConfig(c -> {
        c.name.set("otos");
        c.linearScalar.set(1.0214969470723598);
        c.angularScalar.set(0.9756083037462123);
        c.offset.set(new Pose(0.2745362985656608, 0.14763515472175495));
        c.linearUnit.set(DistanceUnit.INCH);
    });
}