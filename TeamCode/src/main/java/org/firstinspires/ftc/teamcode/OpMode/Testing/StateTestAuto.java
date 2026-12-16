package org.firstinspires.ftc.teamcode.OpMode.Testing;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.PP.Constants;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class StateTestAuto extends LinearOpMode {

    private Follower follower;

    // Fake intake state: no motor is driven, it only shows on telemetry
    private boolean intakeStarted = false;
    private double intakeStartTime = 0.0;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(53.611, 8.134, 90);
    private final Pose path1 = poseFactory.of(11.3605, 46.7166, 180);
    private final Pose path1Control1 = poseFactory.of(40.9164, 52.1088, 0);
    private final Pose point2Start = poseFactory.of(11.3605, 46.7166, 180);
    private final Pose point2 = poseFactory.of(56.7028, 129.2248, 270);
    private final Pose point3Start = poseFactory.of(56.7028, 129.2248, 270);
    private final Pose point3 = poseFactory.of(46.4692, 132.5186, 90);
    private final Pose point3Control1 = poseFactory.of(62.8398, 95.7397, 0);
    private final Pose point3Control2 = poseFactory.of(39.1744, 110.2362, 0);
    private final Pose point4 = poseFactory.of(10.5368, 117.2992, 90);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                instant(this::startIntake),   // after path1 is done -> "start" intake
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4())
        );
    }

    // Only flips the flag, so we can test the timing without running the motor
    private void startIntake() {
        intakeStarted = true;
        intakeStartTime = getRuntime();
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            telemetry.addData("Intake", intakeStarted ? "STARTED" : "not started");
            if (intakeStarted) {
                telemetry.addData("Intake started at (s)", intakeStartTime);
            }

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3Control2, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }
}
