package org.firstinspires.ftc.teamcode.auton;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@Autonomous(name = "AutonRR", group = "Auton")
public class AutonRR extends LinearOpMode {

    // Inches. Measure how far your old auton actually drove.
    static final double DRIVE_DISTANCE = 24;

    @Override
    public void runOpMode() {
        Pose2d startPose = new Pose2d(0, 0, 0);
        MecanumDrive drive = new MecanumDrive(hardwareMap, startPose);

        Action path = drive.actionBuilder(startPose)
                .lineToX(DRIVE_DISTANCE)
                .build();

        telemetry.addLine("Ready - press START");
        telemetry.update();

        waitForStart();
        if (isStopRequested()) return;

        Actions.runBlocking(path);
    }
}