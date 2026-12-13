package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.mechanisms.Drivetrain;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "Teleop")
public class Teleop extends NextOpMode {
    Robot robot;
    Drivetrain drivetrain;
    public Teleop(Robot robot) {
        super(robot);
        this.robot = robot;
        drivetrain = robot.getDrivetrain();
    }

    @Override
    public void start() {
        drivetrain.startDrive(gamepad1).schedule();
    }
}