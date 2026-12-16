package org.firstinspires.ftc.teamcode.Modules;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.configurables.annotations.IgnoreConfigurable;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.PP.Constants;
import org.firstinspires.ftc.teamcode.Utils.VoltageCompensation;

@Configurable
public class Hardware {
    public Follower follower;
    public DcMotorEx shooter;
    public DcMotorEx lifter;
    public DcMotorEx intake;
    public CRServo transfer;
    public VoltageCompensation voltcomp;
    public static boolean useVoltageCompensate = true;
    @IgnoreConfigurable
    public static VoltageSensor voltageSensor;

    public Hardware(HardwareMap map) {
        follower = Constants.create(map);
        voltcomp = new VoltageCompensation();
        voltageSensor = map.voltageSensor.iterator().next();
        
        shooter = map.get(DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotorSimple.Direction.REVERSE); // TODO: Set The Direction
        shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER); // TODO: Set The PID from the Main Class

        intake = map.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.REVERSE); // TODO: Set The Direction
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        lifter = map.get(DcMotorEx.class, "lifter");
        lifter.setDirection(DcMotorSimple.Direction.REVERSE); // TODO: Set The Direction
        lifter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE); // TODO: Set The Behavior either FLOAT or BRAKE
        lifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        lifter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        transfer = map.get(CRServo.class, "transfer");
        transfer.setDirection(CRServo.Direction.REVERSE); // TODO: Set The Direction
    }
}
