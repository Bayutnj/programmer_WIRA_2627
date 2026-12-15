package org.firstinspires.ftc.teamcode.Modules.Intake;


import org.firstinspires.ftc.teamcode.Modules.Hardware;

public class Intake {
    public Hardware hardware;
    private double maxPower;
    public Intake() {}
    public void init(Hardware hw, double maxpow) { this.hardware = hw; this.maxPower = maxpow; }
    
}
