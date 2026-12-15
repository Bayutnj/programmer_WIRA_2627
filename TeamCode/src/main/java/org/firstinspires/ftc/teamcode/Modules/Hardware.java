package org.firstinspires.ftc.teamcode.Modules;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.PP.Constants;

public class Hardware {
    public Follower follower;
    public DcMotorEx shooter;
    public DcMotorEx intake;
    public CRServo transfer;

    public Hardware(HardwareMap map, Follower follower) {
        this.follower = follower;

        shooter = map.get(DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotorSimple.Direction.REVERSE); // TODO: Set The Direction
        shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER); // TODO: Add PIDF If need

        intake = map.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.REVERSE); // TODO: Set The Direction
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        transfer = map.get(CRServo.class, "transfer");
        transfer.setDirection(CRServo.Direction.REVERSE); // TODO: Set The Direction
    }
}
