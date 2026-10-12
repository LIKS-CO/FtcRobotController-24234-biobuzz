package org.firstinspires.ftc.teamcode.kotlin

import dev.nextftc.robot.NextRobot
import org.firstinspires.ftc.teamcode.kotlin.mechanisms.Intake

class Robot: NextRobot {
    val intake = Intake()
    override val mechanisms = setOf(intake)
}