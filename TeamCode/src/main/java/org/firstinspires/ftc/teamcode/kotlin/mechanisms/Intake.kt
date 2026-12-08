package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import com.bylazar.configurables.annotations.Configurable
import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.robot.Mechanism
import dev.nextftc.units.RotationsPerSecond
import dev.nextftc.units.radians
import dev.nextftc.units.rotationsPerSecond

@Configurable
class Intake : Mechanism {
    companion object {
        @JvmField var kPIntake = 0.00
        @JvmField var kIIntake = 0.00
        @JvmField var kDIntake = 0.00
        @JvmField var kSIntake = 0.00
        @JvmField var kVIntake = 0.021
        @JvmField var kAIntake = 0.00
        @JvmField var targetRps = 0.00
        @JvmField var targetIntakeRps = 70.00
    }

    private val motor = NextMotor("intake", anglePerCount = (2.0 * Math.PI / (28.0)).radians)

    override fun periodic() {
        setIntakeConstants()
    }

    fun intake(power: () -> Double) = infinite {
        targetRps = (targetIntakeRps*power())
        motor.setVelocitySetpoint(targetRps.rotationsPerSecond)
        motor.update()
    }

    fun intake() = intake { 1.0 }

    fun stopMotor() = instant {
        targetRps = 0.00
        motor.setVelocitySetpoint(targetRps.rotationsPerSecond)
        motor.update()
    }

    fun getCurrentSpeed(): Double {
        return motor.encoderVelocity.into(RotationsPerSecond)
    }

    fun getTargetSpeed(): Double {
        return targetRps
    }

    fun setIntakeConstants() {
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