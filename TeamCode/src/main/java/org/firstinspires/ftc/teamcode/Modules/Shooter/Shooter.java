package org.firstinspires.ftc.teamcode.Modules.Shooter;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Modules.Hardware;

@Configurable
public class Shooter {
    Hardware hw;
    private double target = 0.0;
    private boolean active = false;
    public static double powerGain = 0.001; // TODO: tune this gain (editable live from Panels)
    public Shooter() {}
    public void init(Hardware hw) {
        this.hw = hw;
    }

    public void toggleActive() {
        active = !active;
    }

    public void setTarget(double target) { this.target = target; }
    public double getTarget() { return target; }
    public double getCurrentVelocity() { return hw.shooter.getVelocity(); }
    public double getError() { return target - hw.shooter.getVelocity(); }

    public void update() {
        if (active) {
            double currentVelocity = hw.shooter.getVelocity();
            double error = target - currentVelocity;
            double power = powerGain * error;
            power = hw.voltcomp.calculate(power);
            hw.shooter.setPower(power);

//            Calculation based on math for example :
//            error = target(1800) - currentVelocity(1500)
//            then the power is = kP(0.001) * error(300)
//            The final power result is 0.3 which is correct
        }
    }

}
