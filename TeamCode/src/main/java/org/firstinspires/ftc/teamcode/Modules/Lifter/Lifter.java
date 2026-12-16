package org.firstinspires.ftc.teamcode.Modules.Lifter;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Modules.Hardware;

@Configurable
public class Lifter {
    Hardware hw;

    // ============ CONFIG (editable live from Panels) ============
    public static double ENCODER_CPR = 28.0;          // Bare motor encoder ticks per rev (goBILDA / REV = 28)
    public static double MOTOR_RATIO = 0.0;           // TODO: Motor gearbox ratio (e.g. 19.2 for 312rpm goBILDA)
    public static double EXTERNAL_GEAR_RATIO = 0.0;   // TODO: External gear ratio (output : input), 1.0 if direct
    public static double SPOOL_DIAMETER_IN = 0.0;     // TODO: Spool / pulley diameter in inches

    public static double MIN_INCH = 0.0;              // TODO: Lowest allowed height
    public static double MAX_INCH = 0.0;              // TODO: Highest allowed height

    public static double kP = 0.0;                    // TODO: tune proportional gain (power per inch of error)
    public static double kF = 0.0;                    // TODO: tune gravity feedforward (power to hold the lift)
    public static double MAX_POWER = 1.0;
    public static double TOLERANCE_IN = 0.5;          // Inches considered "at target"
    // ============================================================

    private double targetInch = 0.0;
    private boolean active = false;

    public Lifter() {}

    public void init(Hardware hw) { this.hw = hw; }

    // Ticks per inch = (CPR * motor ratio * external ratio) / (spool circumference)
    // Computed live so changes made in Panels apply immediately.
    public double getTicksPerInch() {
        double circumference = Math.PI * SPOOL_DIAMETER_IN;
        if (circumference <= 0.0) return 0.0;
        return (ENCODER_CPR * MOTOR_RATIO * EXTERNAL_GEAR_RATIO) / circumference;
    }

    public boolean isConfigured() { return getTicksPerInch() > 0.0; }

    // ---------------- Conversions ----------------
    public double ticksToInch(double ticks) { return isConfigured() ? ticks / getTicksPerInch() : 0.0; }
    public double inchToTicks(double inch) { return inch * getTicksPerInch(); }

    // ---------------- Target ----------------
    public void setTarget(double inch) {
        this.targetInch = clamp(inch);
        this.active = true;
    }

    private double clamp(double inch) {
        if (MAX_INCH > MIN_INCH) return Math.max(MIN_INCH, Math.min(MAX_INCH, inch));
        return inch;
    }

    public double getTarget() { return targetInch; }
    public double getPosition() { return ticksToInch(hw.lifter.getCurrentPosition()); }
    public double getError() { return targetInch - getPosition(); }
    public boolean atTarget() { return Math.abs(getError()) <= TOLERANCE_IN; }

    public void toggleActive() { active = !active; if (!active) hw.lifter.setPower(0.0); }
    public void stop() { active = false; hw.lifter.setPower(0.0); }

    public void resetEncoder() {
        hw.lifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        hw.lifter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        targetInch = 0.0;
    }

    // Manual control (disables the position hold until setTarget is called again)
    public void manual(double power) {
        active = false;
        hw.lifter.setPower(hw.voltcomp.calculate(power * MAX_POWER));
    }

    // Call this every loop
    public void update() {
        if (!active || !isConfigured()) return;

        targetInch = clamp(targetInch); // re-apply limits in case they were changed in Panels
        double error = getError();
        double power = (kP * error) + kF;
        power = Math.max(-MAX_POWER, Math.min(MAX_POWER, power));
        power = hw.voltcomp.calculate(power);
        hw.lifter.setPower(power);

//        Example :
//        target(20 in) - current(15 in) = error(5 in)
//        power = kP(0.05) * 5 + kF(0.1) = 0.35
    }
}
