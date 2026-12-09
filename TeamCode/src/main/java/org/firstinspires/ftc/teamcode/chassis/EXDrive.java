package org.firstinspires.ftc.teamcode.chassis;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
@TeleOp(name="Basic: EXSoloDrive", group="Linear OpMode")
public class EXDrive extends LinearOpMode {
    private ElapsedTime runtime = new ElapsedTime();
    EXHardware_robot X7 = null;
    @Override
    public void runOpMode() {
        waitForStart();
        runtime.reset();
        while (opModeIsActive()) {
            //drive code, everything to drive the robot
            X7.driveTrain(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

            //opprator code, everything to run operations
            X7.velocityUpDate(gamepad1.dpad_up, gamepad1.dpad_down);
            X7.launcherA(gamepad1.right_bumper,gamepad1.a);
            X7.agro(gamepad1.left_bumper, gamepad1.b);
            X7.intake(gamepad1.right_trigger, gamepad1.left_trigger);

            //telemetries
            {
                telemetry.addData("Status", "Initialized");
                telemetry.addData("launcher ticks", X7.launcher.getCurrentPosition());
                telemetry.addData("launcher velocity", X7.launcher.getVelocity());
                telemetry.addData("launcher power", X7.launcher.getPower());
                telemetry.addData("Motors", "left (%.2f), right (%.2f)", X7.frontLeftMotor.getPower(), X7.frontRightMotor.getPower());
                telemetry.addData("Triggers", "left (%.2f, right (%.2f)", gamepad1.left_trigger, gamepad1.right_trigger);
                telemetry.addData("Status", "Run Time: " + runtime.toString());
                telemetry.update();
            }
        }
    }
}