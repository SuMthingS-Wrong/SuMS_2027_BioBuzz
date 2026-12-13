package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.Gamepad;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.drive.DriveCommands;

public class Drivetrain implements Mechanism {
    private final NextMotor frontLeft = new NextMotor("frontLeft");
    private final NextMotor frontRight  = new NextMotor("frontRight");
    private final NextMotor backLeft = new NextMotor("backLeft");
    private final NextMotor backRight  = new NextMotor("backRight");

    public Command startDrive(Gamepad gamepad) {
        return DriveCommands.mecanumDrive(
                frontLeft,
                frontRight,
                backLeft,
                backRight,
                gamepad
        );
    }
}