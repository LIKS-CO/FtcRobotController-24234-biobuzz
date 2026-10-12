package org.firstinspires.ftc.teamcode.kotlin.opmodes

import dev.nextftc.robot.opmode.NextOpMode
import dev.nextftc.robot.opmode.NextTeleop
import dev.nextftc.robot.triggers.CommandGamepad
import org.firstinspires.ftc.teamcode.kotlin.Robot

@NextTeleop(name = "Pruba Intake")
class PruebaIntake(val robot: Robot): NextOpMode(robot) {
    val control = CommandGamepad(gamepad1)
    override fun start() {
       control.a.onTrue(robot.intake.girar())
    }

    override fun end() {
       robot.intake.parar().schedule()
    }
}