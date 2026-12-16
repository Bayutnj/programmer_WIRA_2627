package org.firstinspires.ftc.teamcode.Modules.Drivebase;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.Modules.Hardware;
import org.firstinspires.ftc.teamcode.Utils.Matematika;

@Configurable
public class DB {
    public static double TURN_GAIN = 0.04; // editable live from Panels

    public Hardware hardware;
    public boolean hTwActive = false;
    private double gX, gY, gR;
    private final Pose hivePose = new Pose(0,0 ,0);

    public DB() {}

    public void init(Hardware hw, Pose start) { this.hardware = hw; hardware.follower.setPose(start); }
    public void setGX(double x) { this.gX = x; }
    public void setGY(double y) { this.gY = y; }
    public void setGR(double r) { this.gR = r; }
    public void update() {
        double rot = hTwActive ? headingToward(hivePose) * TURN_GAIN : gR ;
        movement(gY, gX, rot);
        hardware.follower.update();
    }

    public void movement(double y, double x, double r) {
        DrivePowers dP = ManualDrive.fieldCentric(new DrivePowers(x, y, r), getHeading());
        ManualDrive.driveOrHold(hardware.follower, dP);
    }

    public double headingToward(Pose target) {
       double dx = target.x() - getX();
       double dy = target.y() - getY();
       return Matematika.wrapRad(Math.atan2(dy, dx) - getHeading());
    }

    public double getHeading() { return hardware.follower.pose().heading(); }
    public double getX() { return hardware.follower.pose().x(); }
    public double getY() { return hardware.follower.pose().y(); }
}
