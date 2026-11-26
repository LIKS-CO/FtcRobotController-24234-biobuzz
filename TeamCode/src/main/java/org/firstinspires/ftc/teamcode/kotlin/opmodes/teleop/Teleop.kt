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

        coDriver.a.whileTrue(robot.shooter.shoot())
        coDriver.a.whileFalse(robot.shooter.stop())
    }

    override fun periodic() {
        panelsTelemetry.addData("example", 2)
        val robotPose = robot.chasis.follower.pose()
        //Telemetry.log("Robot x = ${robotPose.x()}")
        //Telemetry.log("Robot Y: ${robotPose.y()}")
        //Telemetry.log("Robot Heading: ${Math.toDegrees(robotPose.heading())}")
        panelsTelemetry.addData("shooter target", robot.shooter.getTargetSpeed())
        panelsTelemetry.addData("shooter current", robot.shooter.getCurrentSpeed())
        panelsTelemetry.update()
    }
}