package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Modules.Drivebase.DB;
import org.firstinspires.ftc.teamcode.Modules.Hardware;

public class Ambatambas {
    private HardwareMap map;
    private final Hardware ware;
    public final DB drive;

    public Ambatambas(HardwareMap map) {
        this.map = map;
        this.ware = new Hardware(map, null);
        this.drive = new DB();
    }

    public void init(Pose start) {
        drive.init(ware, start);
    }
}
