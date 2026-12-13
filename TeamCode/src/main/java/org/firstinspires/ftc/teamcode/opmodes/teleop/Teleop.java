package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.mechanisms.Drivetrain;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "Teleop")
public class Teleop extends NextOpMode {
    CommandGamepad gp1 = new CommandGamepad(gamepad1);
    Robot robot;
    Drivetrain drivetrain;
    Intake intake;

    public Teleop(Robot robot) {
        super(robot);
        this.robot = robot;
        drivetrain = robot.getDrivetrain();
        intake = robot.getIntake();
    }

    @Override
    public void start() {
        drivetrain.startDrive(gamepad1).schedule();
        gp1.circle().onTrue(intake.scoopBallsMotor(0.5f));
    }
}