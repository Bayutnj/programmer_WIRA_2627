package org.firstinspires.ftc.teamcode.OpMode.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.OpMode.AmbatambasOpMode;

@TeleOp
public class BLUE extends AmbatambasOpMode {

    @Override
    public void oninit() {
        super.oninit();
    }

    @Override
    public void onstart() {
//        Default settings
        bot.drive.setGY(0);
        bot.drive.setGX(0);
        bot.drive.setGR(0);
        bot.ih.setmoh();
    }
    @Override
    public void onupdate() {
        bot.drive.setGY(-gamepad1.left_stick_y);
        bot.drive.setGX(gamepad1.left_stick_x * 0.8);
        bot.drive.setGR(gamepad1.right_stick_x);
        bot.drive.update();
        if (gamepad1.left_trigger > 0.1) { bot.ih.setfwd(); } else if (gamepad1.left_bumper) { bot.ih.setrvs(); } else { bot.ih.setmoh(); }

    }
}
