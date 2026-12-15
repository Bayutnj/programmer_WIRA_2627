package org.firstinspires.ftc.teamcode;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Modules.Drivebase.DB;
import org.firstinspires.ftc.teamcode.Modules.Hardware;
import org.firstinspires.ftc.teamcode.Modules.Intake.Intake;

public class Ambatambas {
    private HardwareMap map;
    private final Hardware ware;
    public final DB drive;
    public final Intake ih;

    public Ambatambas(HardwareMap map) {
        this.map = map;
        this.ware = new Hardware(map);
        this.drive = new DB();
        this.ih = new Intake();
    }

    public void init(Pose start) {
        drive.init(ware, start);
        ih.init(ware, 1.0);
    }
}
