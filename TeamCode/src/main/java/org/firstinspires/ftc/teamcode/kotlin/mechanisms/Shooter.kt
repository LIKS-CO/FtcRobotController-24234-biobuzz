package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.robot.Mechanism
import dev.nextftc.units.RotationsPerSecond
import dev.nextftc.units.radians
import dev.nextftc.units.rotationsPerSecond

class Shooter : Mechanism {
    companion object {
        @JvmField
        var kPShooter = 0.00
        @JvmField
        var kIShooter = 0.00
        @JvmField
        var kDShooter = 0.00
        @JvmField
        var kVShooter = 0.00
        @JvmField
        var kAShooter = 0.00
        @JvmField
        var kSShooter = 0.00
        @JvmField
        var targetRPS = 0.00
        @JvmField
        var targetShootRPS = 0.00
    }

    private val motor = NextMotor("out", anglePerCount = (2.0 * Math.PI / (28.0)).radians)

    override fun periodic() {
        setConstants()
    }

    fun shoot() = infinite {
        targetRPS = targetShootRPS
        motor.setVelocitySetpoint(targetRPS.rotationsPerSecond)
        motor.update()
    }

    fun stop() = instant {
        targetRPS = 0.00
        motor.throttle = 0.00
        motor.update()
    }

    fun getCurrentSpeed(): Double {
        return motor.encoderVelocity.into(RotationsPerSecond)
    }

    fun getTargetSpeed(): Double {
        return targetRPS
    }

    fun setConstants() {
        motor.velocityConstants.apply {
            kP = kPShooter
            kI = kIShooter
            kD = kDShooter
            kS = kSShooter
            kA = kAShooter
            kV = kVShooter
        }
    }
}