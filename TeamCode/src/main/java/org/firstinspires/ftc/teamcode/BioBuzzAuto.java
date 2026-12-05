package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.subsystem.Drive;
import org.firstinspires.ftc.teamcode.subsystem.Gate;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Launcher;

@Autonomous(name="Auto", group="BioBuzz")
public class BioBuzzAuto extends OpMode {


    // Robot Constants
    private static final String MOTOR_NAME_NECTAR_LAUNCH = "nectarLaunch";
    private static final String MOTOR_NAME_POLLEN_LAUNCH = "pollenLaunch";

    private static final String MOTOR_NAME_INTAKE = "motorIntake";

    private static final String GATE_NAME_NECTAR = "nectarGate";
    private static final String GATE_NAME_POLLEN = "pollenGate";

    private static final String MOTOR_NAME_FRONT_LEFT = "frontLeft";
    private static final String MOTOR_NAME_FRONT_RIGHT = "frontRight";
    private static final String MOTOR_NAME_BACK_LEFT = "backLeft";
    private static final String MOTOR_NAME_BACK_RIGHT = "backRight";

    private ElapsedTime runtime = new ElapsedTime();

    // Declare the robot's subsystems
    private Drive drive;
    private Gate gate;
    private Intake intake;
    private Launcher launcher;

    private boolean firstRun = true;

    /**
     * User-defined init method
     * <p>
     * This method will be called once, when the INIT button is pressed.
     */
    @Override
    public void init() {
        drive = new Drive(hardwareMap, MOTOR_NAME_FRONT_RIGHT, MOTOR_NAME_FRONT_LEFT, MOTOR_NAME_BACK_RIGHT, MOTOR_NAME_BACK_LEFT);
        gate = new Gate(hardwareMap, GATE_NAME_NECTAR, GATE_NAME_POLLEN);
        intake = new Intake(hardwareMap, MOTOR_NAME_INTAKE);
        launcher = new Launcher(hardwareMap, MOTOR_NAME_NECTAR_LAUNCH, MOTOR_NAME_POLLEN_LAUNCH);
    }

    private void delay(long millisecondsToDelay, String label)
    {


        ElapsedTime timer = new ElapsedTime();
        timer.reset();

        boolean waiting = true;
        while (waiting)
        {
            long waitTime = millisecondsToDelay - (long)timer.milliseconds();

            telemetry.addData("Delay for", label);
            telemetry.addData("Wait time", waitTime);
            telemetry.update();

            if (waitTime <= 0)
                waiting = false;
        }
    }

    private void delay(long millisecondsToDelay)
    {
        delay(millisecondsToDelay, "Default Delay");
    }

    private void autoLaunchNectar()
    {

        // Turn on nectar launch motor
        launcher.nectarLaunch();

        // Wait 1 second (for launch motor to get to full power)
        delay(1000);

        // Open nectar gate
        gate.openNectGate();

        // Wait 4 seconds (for all nectar to finish launching)
        delay(4000);

        // Close gate
        gate.closeNectGate();

        // Turn off nectar launch motor
        launcher.stopNectarLaunch();
    }

    private void autoLaunchPollen( )
    {
        // Turn on nectar launch motor
        launcher.nectarLaunch();

        // Wait 1 second (for launch motor to get to full power)
        delay(1000);

        // Open nectar gate
        gate.openPolyGate();

        // Wait 4 seconds (for all nectar to finish launching)
        delay(4000);

        // Close gate
        gate.closePolyGate();

        // Turn off nectar launch motor
        launcher.stopPollenLaunch();


    }

    /*
     * Code to run REPEATEDLY after the driver hits INIT, but before they hit START
     */
    @Override
    public void init_loop() {
    }

    /*
     * Code to run ONCE when the driver hits START
     */
    @Override
    public void start() {
        runtime.reset();
    }

    private void launchControl()
    {
        // Nectar Gate
        if (gamepad2.right_bumper)
            gate.toggleNectarGate();

        if (gamepad2.left_bumper)
            gate.togglePollenGate();

        // You have to hold the trigger to launch nectar
        if (gamepad2.right_trigger > 0.5)
            launcher.nectarLaunch();
        else
            launcher.stopNectarLaunch();

        // You have to hold the trigger to launch pollen
        if (gamepad2.left_trigger > 0.5)
            launcher.pollenLaunch();
        else
            launcher.stopPollenLaunch();

        if (gamepad2.y)
            launcher.increaseNectarLaunchPower();
        if (gamepad2.b)
            launcher.decreaseNectarLaunchPower();

        if (gamepad2.x)
            launcher.increasePollenLaunchPower();
        if (gamepad2.a)
            launcher.decreasePollenLaunchPower();

        double nectarLaunchPower = launcher.getTargetRpmNectar();
        double pollenLaunchPower = launcher.getTargetRpmPollen();
        double NectarlaunchRpm = launcher.getActualNectarRpm();
        double PollenLaunchRpm = launcher.getActualPollenRpm();


        telemetry.addData("Nectar Target RPM", nectarLaunchPower);
        telemetry.addData("Pollen Target RPM", pollenLaunchPower);
        telemetry.addData("Actual Nectar Rpm", NectarlaunchRpm);
        telemetry.addData("Actual Pollen Rpm", PollenLaunchRpm);


        telemetry.addData("Nectar Launch Power", nectarLaunchPower);
        telemetry.addData("Pollen Launch Power", pollenLaunchPower);


    }

    private void intakeControl()
    {
        if (gamepad1.a)
            intake.startIntake();
        else
            intake.stopIntake();
    }

    /*
     * Code to run REPEATEDLY after the driver hits START but before they hit STOP
     */
    @Override
    public void loop() {

        if (!firstRun) {
            drive.drive(0, 0.5, 0);

            return;
        }


        //delay 5 secs
        //open gate
        //leave it open until whole program is stopped

        launcher.pollenLaunch(0.65);

        delay(1500, "Waiting to open gate");
        gate.openPolyGate();
        delay(5000, "Waiting to stop launch");
        launcher.stopPollenLaunch();
        gate.closePolyGate();
        telemetry.update();



        ElapsedTime timer = new ElapsedTime();
        timer.reset();

        long millisecondsToDelay = 750;
        boolean waiting = true;
        while (waiting)
        {
            long waitTime = millisecondsToDelay - (long)timer.milliseconds();


            telemetry.addData("Wait time", waitTime);
            telemetry.update();

            drive.drive(-0.3, 0, 0);

            if (waitTime <= 0)
                waiting = false;
        }

        drive.drive(0, 0, 0);

        firstRun = false;
    }

    /*
     * Code to run ONCE after the driver hits STOP
     */
    @Override
    public void stop() {
        gate.closePolyGate();
    }
}


