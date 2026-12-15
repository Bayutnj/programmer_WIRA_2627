package org.firstinspires.ftc.teamcode.Modules.Intake;


import org.firstinspires.ftc.teamcode.Modules.Hardware;

public class Intake {
    private enum state { FORWARD, REVERSE, MOH }
    public Hardware hardware;
    private double maxPower;
    private state currentState = state.MOH;
    public Intake() {}
    public void init(Hardware hw, double maxpow) { this.hardware = hw; this.maxPower = maxpow; }

    public void setfwd() { currentState = state.FORWARD; hardware.intake.setPower(maxPower); }
    public void setrvs() { currentState = state.REVERSE; hardware.intake.setPower(-maxPower);}
    public void setmoh() { currentState = state.MOH; hardware.intake.setPower(0.0);}
}
