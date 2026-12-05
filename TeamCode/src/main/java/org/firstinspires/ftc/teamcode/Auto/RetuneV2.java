/*package org.firstinspires.ftc.teamcode.Auto;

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
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "Retunev2")
public class RetuneV2 extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose hiveStart = poseFactory.of(59, 8.75, 270);
    private final Pose leaveWall = poseFactory.of(59, 15, 270);
    private final Pose diagon = poseFactory.of(115, 38, 270);
    private final Pose takeitBack = poseFactory.of(115, 115, 270);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, leaveWall()),
                follow(follower, diagon()),
                follow(follower, takeitBack())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(hiveStart);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path leaveWall() {
        return Paths.line(hiveStart, leaveWall).constant(leaveWall);
    }

    public Path diagon() {
        return Paths.line(leaveWall, diagon).constant(diagon);
    }

    public Path takeitBack() {
        return Paths.line(diagon, takeitBack).constant(takeitBack);
    }
}*/
