package org.firstinspires.ftc.teamcode.subsystem.Bullseye;
import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.subsystem.PathfinderDrive;
public class Functions {
    int MaxValue;
    double LargestValue;
    double Servo;
    private final Follower follower;
    public Functions(){
        follower = PathfinderDrive.follower;
    }
    public double DistanceCalc(){
        double rx = follower.pose().x();
        double ry = follower.pose().y();

        double tx = Constants.TargetX;
        double ty = Constants.TargetY;

        double Distance = Math.hypot(tx - rx, ty - ry);
        return Distance;
    }

    public double AngleCalc(){
        double rx = follower.pose().x();
        double ry = follower.pose().y();
        double h = follower.pose().heading();

        double tx = Constants.TargetX;
        double ty = Constants.TargetY;

        double angle = Math.atan2(ty - ry, tx - rx);
        double TargetHeading = angle - Math.toRadians(Constants.LaunchOffsetHeading);
        double rError = TargetHeading - h;

        return Math.atan2(Math.sin(rError), Math.cos(rError));
    }

    public double TurnPower(double ErrorRad){
        double power = Tuning.Sign * Tuning.Gain * ErrorRad;
        return Math.max(-Tuning.MaxTurnPower, Math.min(Tuning.MaxTurnPower, power));
    }

    public double Servo(double distance){
        for (int i = 0; i < Tuning.Distances.length; i++){
            double Value = Tuning.Distances[i] - distance;
            if (Math.abs(Value) < LargestValue){
                MaxValue = i;
                LargestValue = Tuning.Distances[i];
            }
        }
        Servo = Tuning.RampServo[MaxValue];
        return Servo;
    }
}

