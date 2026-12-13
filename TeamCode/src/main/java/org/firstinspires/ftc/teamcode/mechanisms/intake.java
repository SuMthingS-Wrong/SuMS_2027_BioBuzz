package org.firstinspires.ftc.teamcode.mechanisms;

import dev.nextftc.hardware.actuators.NextMotor;

public class intake {
    NextMotor intakeMotor = new NextMotor("intakeMotor");

    public void scoopBallsMotor(float control){

        intakeMotor.setThrottle(control);

    }

}