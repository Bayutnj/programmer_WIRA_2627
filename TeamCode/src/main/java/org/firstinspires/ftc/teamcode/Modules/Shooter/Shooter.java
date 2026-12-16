package org.firstinspires.ftc.teamcode.Modules.Shooter;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Modules.Hardware;

public class Shooter {
    Hardware hw;
    private double target = 0.0;
    private boolean active = false;
    private double powerGain = 0.001; // TODO: tune this gain
    public Shooter() {}
    public void init(Hardware hw) {
        this.hw = hw;
        hw.shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(1, 0, 0, 1));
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
