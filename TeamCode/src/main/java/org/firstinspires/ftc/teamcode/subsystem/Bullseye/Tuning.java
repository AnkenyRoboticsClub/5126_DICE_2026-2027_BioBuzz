/*
░██████████                      ░██
    ░██
    ░██    ░██    ░██ ░████████  ░██░████████   ░████████
    ░██    ░██    ░██ ░██    ░██ ░██░██    ░██ ░██    ░██
    ░██    ░██    ░██ ░██    ░██ ░██░██    ░██ ░██    ░██
    ░██    ░██   ░███ ░██    ░██ ░██░██    ░██ ░██   ░███
    ░██     ░█████░██ ░██    ░██ ░██░██    ░██  ░█████░██
                                                      ░██
                                                ░███████

 */

package org.firstinspires.ftc.teamcode.subsystem.Bullseye;

public class Tuning {
    public static final double Gain = 0.5; // Use this to get the exact turn speed.
    public static final double MaxTurnPower = 0.6; // Sets a speed limit on how fast the robot can turn.
    public static final int Sign = 1; // Change if robot is turning the wrong way. For the other way, -1.
    public static final double AimTolerance = 0.0; // The acceptable amount that the robot can be off in its heading realative to the hive.

    // PLACEHOLDERS:
    public static final double[] Distances = {0.0, 1.0}; // Add values of how far the ball goes.
    public static final double[] RampServo = {0.0, 1.0}; // Stores the coresponding values of the ramp angle based off of the distance the ball went.
}
