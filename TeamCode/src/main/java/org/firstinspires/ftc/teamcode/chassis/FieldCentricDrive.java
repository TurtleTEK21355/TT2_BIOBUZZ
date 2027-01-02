package org.firstinspires.ftc.teamcode.chassis;


import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.opMode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

@TeleOp(name = "Field Centric Drive", group="Linear OpMode")
public class FieldCentricDrive extends LinearOpMode {

    EXHardware_robot FCD = null;

    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode() {

        FCD = new EXHardware_robot(this);

        waitForStart();
        runtime.reset();
        while (opModeIsActive()) {

            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

//            if (gamepad1.a = true) {
            if (gamepad1.a) {
                FCD.imu.resetYaw();
            }

            YawPitchRollAngles orientation = FCD.imu.getRobotYawPitchRollAngles();
            double botHeading = orientation.getYaw(AngleUnit.RADIANS);
            double botHeadingDeg = orientation.getYaw(AngleUnit.DEGREES);

            double rotX = x * Math.cos(-botHeading) + y * Math.sin(-botHeading);
            double rotY = x * Math.sin(-botHeading) - y * Math.cos(-botHeading);

            double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);

            FCD.frontRightMotor.setPower((rotY + rotX + rx) / denominator);
            FCD.backRightMotor.setPower((rotY - rotX + rx) / denominator);
            FCD.frontLeftMotor.setPower((rotY - rotX - rx) / denominator);
            FCD.backLeftMotor.setPower((rotY + rotX - rx) / denominator);
            telemetry.addData("inputx", x);
            telemetry.addData("inputy", y);
            telemetry.addData("inputrx", rx);
            telemetry.addData("input rotx", rotX);
            telemetry.addData("input roty", rotY);
            telemetry.addData("botheading", botHeading);
            telemetry.addData("bot Heading Degrees", botHeadingDeg);
            telemetry.addData("Yaw return", FCD.getYaw());
            telemetry.update();


        }
    }
}