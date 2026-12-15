package org.firstinspires.ftc.teamcode.Utils;

public class Matematika {

//     MTK NI BOS

    public static double wrapRad(double angle) {
        while (angle >= 180.0) angle -= 360.0;
        while (angle < -180.0) angle += 360.0;
        return angle;
    }
}
