package org.firstinspires.ftc.teamcode;

import androidx.annotation.NonNull;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class Robot implements NextRobot {
    @NonNull
    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of();
    }
}
