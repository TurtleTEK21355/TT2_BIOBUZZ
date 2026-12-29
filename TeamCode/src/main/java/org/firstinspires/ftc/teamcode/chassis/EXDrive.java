package org.firstinspires.ftc.teamcode.chassis;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
@TeleOp(name="Basic: SoloDrive", group="Linear OpMode")
public class EXDrive extends LinearOpMode {
    private ElapsedTime runtime = new ElapsedTime();
    EXHardware_robot X7 = null;
    @Override
    public void runOpMode() {
        X7 = new EXHardware_robot(this);
        waitForStart();
        runtime.reset();
        while (opModeIsActive()) {
            //drive code, everything to drive the robot
            X7.driveTrain(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

            //opprator code, everything to run operations
            X7.velocityUpDate(gamepad1.dpad_up, gamepad1.dpad_down);
            X7.launcherB(gamepad1.right_bumper);
            X7.agro(gamepad1.left_bumper, gamepad1.b);
            X7.intake(gamepad1.right_trigger, gamepad1.left_trigger);
            X7.setSpeed(gamepad1.y, 1160);
            X7.setSpeed(gamepad1.x, 1175);
            X7.setSpeed(gamepad1.a, 1225);
            X7.telemary();
        }
    }
}