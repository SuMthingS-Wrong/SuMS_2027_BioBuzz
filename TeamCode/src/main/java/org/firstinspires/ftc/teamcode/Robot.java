package org.firstinspires.ftc.teamcode;

import androidx.annotation.NonNull;

import org.firstinspires.ftc.teamcode.mechanisms.Drivetrain;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class Robot implements NextRobot {
    Drivetrain drivetrain = new Drivetrain();
    @NonNull
    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(drivetrain);
    }
    public  Drivetrain getDrivetrain() {
        return drivetrain;
    }
}