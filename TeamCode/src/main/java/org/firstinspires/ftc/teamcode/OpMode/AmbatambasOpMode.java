package org.firstinspires.ftc.teamcode.OpMode;


import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Ambatambas;

import java.util.List;

public class AmbatambasOpMode extends OpMode {
    protected Ambatambas bot;
    protected List<LynxModule> allhubs;

    public void oninit() {}
    public void onstart() {}
    public void onupdate() {}

    @Override
    public void init() {
        allhubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allhubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }
        bot = new Ambatambas(hardwareMap);
        oninit();
    }

    @Override
    public void start() {
        bot.init(new Pose(0, 0, 0));
        onstart();
    }

    @Override
    public void loop() {
        for (LynxModule hub : allhubs) {
            hub.clearBulkCache();
        }

        onupdate();
    }
}
