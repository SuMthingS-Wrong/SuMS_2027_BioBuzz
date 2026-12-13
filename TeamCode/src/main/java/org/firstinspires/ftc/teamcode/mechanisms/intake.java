package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

public class Intake implements Mechanism {
    NextMotor intakeMotor = new NextMotor("intakeMotor");

    public Command scoopBallsMotor(float control) {
        return instant(() -> intakeMotor.setThrottle(control));
    }

}