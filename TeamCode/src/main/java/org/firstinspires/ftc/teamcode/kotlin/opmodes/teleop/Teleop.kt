package org.firstinspires.ftc.teamcode.kotlin.opmodes.teleop

import com.bylazar.telemetry.PanelsTelemetry
import com.pedropathing.math.Pose
import dev.nextftc.robot.opmode.NextOpMode
import dev.nextftc.robot.opmode.NextTeleop
import dev.nextftc.robot.triggers.CommandGamepad
import org.firstinspires.ftc.teamcode.kotlin.Robot
import org.firstinspires.ftc.teamcode.pedro.Constants

@NextTeleop(name = "teleop")
class Teleop(val robot: Robot): NextOpMode(robot) {

    val driver = CommandGamepad(gamepad1)
    val coDriver = CommandGamepad(gamepad2)
    val panelsTelemetry = PanelsTelemetry.telemetry

    init {
        robot.chasis.gamepad = gamepad1
        robot.chasis.isAuto = false
        robot.chasis.follower = Constants.create(hardwareMap)
    }

    override fun start() {
        //Telemetry.log("Start")
        robot.chasis.follower.setPose(Pose(0.0, 0.0, 0.0))

        robot.chasis.isAuto = false

        driver.a.whileTrue(robot.chasis.holdPose(Pose(0.0, 0.0, 0.0)))
        driver.b.whileTrue(robot.chasis.holdPose(Pose(12.0, 12.0, Math.toRadians(90.0))))

        coDriver.a.whileTrue(robot.outtake.shoot())
        coDriver.a.whileFalse(robot.outtake.stopMotor())
        coDriver.b.whileTrue(robot.intake.intake(coDriver.leftStickY.value))
        coDriver.b.whileFalse(robot.intake.stopMotor())
    }

    override fun periodic() {
        panelsTelemetry.addData("example", 2)
        val robotPose = robot.chasis.follower.pose()
        panelsTelemetry.addData("shooter target", robot.outtake.getTargetSpeed())
        panelsTelemetry.addData("shooter current", robot.outtake.getCurrentSpeed())
        panelsTelemetry.addData("intake target", robot.intake.getTargetSpeed())
        panelsTelemetry.addData("intake current", robot.intake.getCurrentSpeed())
        panelsTelemetry.update()
    }
}