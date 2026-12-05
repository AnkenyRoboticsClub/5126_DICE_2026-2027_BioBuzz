package org.firstinspires.ftc.teamcode.subsystem;


import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;

public class PathfinderDrive {
    private final Follower follower;

    public PathfinderDrive(HardwareMap hardwareMap) {
        follower = Constants.create(hardwareMap);
    }

    public void drive(Gamepad gamepad1) {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
        follower.update();
    }
    // add: import com.pedropathing.math.Pose;

    public void resetHeading() {
        Pose p = follower.pose();
        follower.setPose(new Pose(p.x(), p.y(), 0));
    }

    public Follower getFollower() {
        return follower;
    }
}