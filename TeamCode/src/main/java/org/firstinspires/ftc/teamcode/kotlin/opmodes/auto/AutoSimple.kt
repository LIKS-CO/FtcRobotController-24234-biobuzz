package org.firstinspires.ftc.teamcode.kotlin.opmodes.auto

import com.pedropathing.api.Paths.curve
import com.pedropathing.api.PoseFactory
import com.pedropathing.ivy.Scheduler
import com.pedropathing.ivy.groups.Groups.sequential
import com.pedropathing.ivy.pedro.PedroCommands.follow
import com.pedropathing.paths.Path
import dev.nextftc.robot.opmode.NextAutonomous
import dev.nextftc.robot.opmode.NextOpMode
import org.firstinspires.ftc.teamcode.kotlin.Robot
import org.firstinspires.ftc.teamcode.pedro.Constants

@NextAutonomous(name = "Auto Simple", preselectTeleop = "Next Teleop")
class AutoSimple(val robot: Robot) : NextOpMode(robot) {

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

        sequential(
            follow(robot.chasis.follower, path1()),
        ).schedule()
    }
}
