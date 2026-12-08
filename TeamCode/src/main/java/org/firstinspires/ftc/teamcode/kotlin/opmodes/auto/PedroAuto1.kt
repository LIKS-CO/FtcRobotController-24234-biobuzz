package org.firstinspires.ftc.teamcode.kotlin.opmodes.auto

import com.pedropathing.api.Paths.curve
import com.pedropathing.api.Paths.line
import com.pedropathing.api.PoseFactory
import com.pedropathing.ivy.Scheduler
import com.pedropathing.ivy.commands.Commands.waitMs
import com.pedropathing.ivy.groups.Groups.deadline
import com.pedropathing.ivy.groups.Groups.parallel
import com.pedropathing.ivy.groups.Groups.sequential
import com.pedropathing.ivy.pedro.PedroCommands.follow
import com.pedropathing.paths.Path
import dev.nextftc.robot.opmode.NextAutonomous
import dev.nextftc.robot.opmode.NextOpMode
import org.firstinspires.ftc.teamcode.kotlin.Robot
import org.firstinspires.ftc.teamcode.pedro.Constants

@NextAutonomous(name = "Pedro Auto 1", preselectTeleop = "Next Teleop")
class PedroAuto1(val robot: Robot) : NextOpMode(robot) {

    private val poseFactory = PoseFactory.degrees()

    private val start = poseFactory.of(56.0, 8.0, 90.0)
    private val path1 = poseFactory.of(6.9339, 95.5495, 0.0)
    private val path1Control1 = poseFactory.of(23.4082, 35.9624, 0.0)

    init {
        Scheduler.reset()
        robot.chasis.isAuto = true
        robot.chasis.follower = Constants.create(hardwareMap)
    }

    fun path1(): Path = curve(start, path1Control1, path1).linear(start, path1)

    override fun start() {
        robot.chasis.follower.setPose(start)
        robot.chasis.follower.update()

        // Shooter runs for 2s, then the intake joins for 3s while the shooter keeps running
        // then both are turned off.
        val mechanisms = sequential(
            deadline(waitMs(2000.0), robot.outtake.shoot()),
            deadline(waitMs(3000.0), robot.outtake.shoot(), robot.intake.intake()),
            parallel(robot.outtake.stopMotor(), robot.intake.stopMotor()),
        )

        // Follow the already-programmed path while the mechanisms run.
        parallel(
            follow(robot.chasis.follower, path1()),
            mechanisms,
        ).schedule()
    }
}