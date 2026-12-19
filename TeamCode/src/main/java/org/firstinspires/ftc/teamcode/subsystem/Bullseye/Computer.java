package org.firstinspires.ftc.teamcode.subsystem.Bullseye;

public class Computer {
    double Distance;
    double Heading;
    double TurnPower;
    double ServoPos;
    private Functions functions;
    double Bullseye(){
        Distance = functions.DistanceCalc();

        Heading = functions.AngleCalc();

        TurnPower = functions.TurnPower(Heading);

        ServoPos = functions.Servo(Distance);


    }
}
