package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.robot.Mechanism

class Intake: Mechanism {
    val motor = NextMotor("intake")

    fun girar() = infinite {
        motor.throttle = 0.5
    }

    fun  parar() = instant {
        motor.throttle = 0.0
    }
}