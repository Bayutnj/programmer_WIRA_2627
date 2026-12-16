package org.firstinspires.ftc.teamcode.Modules.Intake;

import com.bylazar.configurables.annotations.Configurable;

import org.firstinspires.ftc.teamcode.Modules.Hardware;

@Configurable
public class Intake {
    private enum state { FORWARD, REVERSE, MOH }
    public Hardware hardware;
    public static double maxPower = 1.0; // editable live from Panels (init() sets the starting value)
    private state currentState = state.MOH;
    public Intake() {}
    public void init(Hardware hw, double maxpow) { this.hardware = hw; maxPower = maxpow; }

    public void setfwd() { currentState = state.FORWARD; hardware.intake.setPower(maxPower); }
    public void setrvs() { currentState = state.REVERSE; hardware.intake.setPower(-maxPower);}
    public void setmoh() { currentState = state.MOH; hardware.intake.setPower(0.0);}
}
