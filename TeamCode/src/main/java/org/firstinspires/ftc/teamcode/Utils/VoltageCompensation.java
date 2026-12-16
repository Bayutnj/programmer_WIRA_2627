package org.firstinspires.ftc.teamcode.Utils;

import com.bylazar.configurables.annotations.Configurable;

import org.firstinspires.ftc.teamcode.Modules.Hardware;

@Configurable
public class VoltageCompensation {
    public static double nominalVolt = 13.0; // editable live from Panels

    public double calculate(double p) {
        if (Hardware.useVoltageCompensate && Hardware.voltageSensor != null) {
            double currentVolt = Hardware.voltageSensor.getVoltage();
            double factor = nominalVolt / currentVolt;
            return Math.max(-1.0, Math.min(1.0, p * factor));
        }
        return p;
    }

    public double getVoltage() {
        if (Hardware.voltageSensor != null) {
            return Hardware.voltageSensor.getVoltage();
        }
        return nominalVolt;
    }
}
