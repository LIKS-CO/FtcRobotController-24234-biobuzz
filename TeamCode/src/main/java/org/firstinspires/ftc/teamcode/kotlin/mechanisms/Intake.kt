package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.robot.Mechanism
import dev.nextftc.units.radians
import dev.nextftc.units.rotationsPerSecond

class Intake: Mechanism {
    companion object {
        @JvmField var kPIntake = 0.00
        @JvmField var kIIntake = 0.00
        @JvmField var kDIntake = 0.00
        @JvmField var kVIntake = 0.00
        @JvmField var kAIntake = 0.00
        @JvmField var kSIntake = 0.00
        @JvmField var targetRPS = 0.00
        @JvmField var targetIntakeRPS = 0.00
    }
private val motor = NextMotor("in", anglePerCount = (2.0 * Math.PI / (28.0)).radians)

    override fun periodic() {
        setConstants()
    }

    fun intake() = infinite {
        targetRPS = targetIntakeRPS
        motor.setVelocitySetpoint(targetRPS.rotationsPerSecond)
        motor.update()
    }

    fun stop() = instant {
        targetRPS = 0.00
        motor.throttle = 0.00
        motor.update()
    }

    fun setConstants() {
        motor.velocityConstants.apply {
            kP = kPIntake
            kI = kIIntake
            kD = kDIntake
            kS = kSIntake
            kA = kAIntake
            kV = kVIntake
        }
    }
}