package org.firstinspires.ftc.teamcode.chassis;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
@TeleOp(name="Basic: EXSoloDrive", group="Linear OpMode")
public class EXDrive extends LinearOpMode {
    private DcMotor frontLeftMotor = null;
    private DcMotor backLeftMotor = null;
    private DcMotor frontRightMotor = null;
    private DcMotor backRightMotor = null;
    private DcMotor intake = null;
    private DcMotorEx launcher = null;
    private CRServo leftIntakeServo = null;
    private CRServo rightIntakeServo = null;
    private CRServo aggrovatorOne = null;
    private CRServo aggrovatorTwo = null;
    private Servo ramp = null;
    private ElapsedTime runtime = new ElapsedTime();
    public int LAUNCHER_TARGET_VELOCITY = 1350;
    public int LAUNCHER_MIN_VELOCITY = 1320;
    /*
    4 CRServos, 2 for intake, and 2 for aggravators
    6 DCMotors, 4 for drivetrain, 1 for intake, and 1 for flywheel
    */
    boolean lastDpadUp = false;
    boolean lastDpadDown = false;
    @Override
    public void runOpMode() {
        {
            frontLeftMotor = hardwareMap.get(DcMotor.class, "left_front_drive");
            backLeftMotor = hardwareMap.get(DcMotor.class, "left_back_drive");
            frontRightMotor = hardwareMap.get(DcMotor.class, "right_front_drive");
            backRightMotor = hardwareMap.get(DcMotor.class, "right_back_drive");
            intake = hardwareMap.get(DcMotor.class, "intake");
            launcher = hardwareMap.get(DcMotorEx.class, "launcher");
            leftIntakeServo = hardwareMap.get(CRServo.class, "left_intake_servo");
            rightIntakeServo = hardwareMap.get(CRServo.class, "right_intake_servo");
            aggrovatorOne = hardwareMap.get(CRServo.class, "windmillServo");
            aggrovatorTwo = hardwareMap.get(CRServo.class, "windmillServotwo");
            ramp = hardwareMap.get(Servo.class, "ramp_adjuster");
            frontLeftMotor.setDirection(DcMotor.Direction.FORWARD);
            backLeftMotor.setDirection(DcMotor.Direction.FORWARD);
            frontRightMotor.setDirection(DcMotor.Direction.REVERSE);
            backRightMotor.setDirection(DcMotor.Direction.REVERSE);
            intake.setDirection(DcMotor.Direction.FORWARD);
            launcher.setDirection(DcMotor.Direction.REVERSE);
            frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,
                    new PIDFCoefficients(40, 0, 0, 12.5));
            waitForStart();
            runtime.reset();
        }
        while (opModeIsActive()) {
            //drive code, everything to drive the robot
            {
                double drive = gamepad1.left_stick_y;
                double strafe = gamepad1.left_stick_x;
                double turn = gamepad1.right_stick_x;
                frontLeftMotor.setPower(drive - strafe - turn);
                backLeftMotor.setPower(drive + strafe - turn);
                frontRightMotor.setPower(drive + strafe + turn);
                backRightMotor.setPower(drive - strafe + turn);
            }
            //opprator code, everything to run operations
            {
                if (gamepad1.dpad_up &&! lastDpadUp){
                    LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY +50;
                    LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY +50;
                }
                lastDpadUp = gamepad1.dpad_up;

                if (gamepad1.dpad_down &&! lastDpadDown){
                    LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY -50;
                    LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY -50;
                }
                lastDpadDown = gamepad1.dpad_down;

                boolean fire = gamepad1.right_bumper;
                if (fire) {
                    launcher.setVelocity(LAUNCHER_TARGET_VELOCITY);
                } else if (gamepad1.a) {
                    launcher.setPower(-.3);
                }else {
                    launcher.setPower(.4);
                }

                if (gamepad1.left_bumper){
                    aggrovatorOne.setPower(-1);
                    aggrovatorTwo.setPower(-1);
                } else if (gamepad1.b) {
                    aggrovatorOne.setPower(1);
                    aggrovatorTwo.setPower(1);
                } else {
                    aggrovatorOne.setPower(0);
                    aggrovatorTwo.setPower(0);
                }
                double intake = gamepad1.right_trigger;
                double outake = gamepad1.left_trigger;
                leftIntakeServo.setPower(-intake + outake);
                rightIntakeServo.setPower(intake - outake);
                this.intake.setPower(intake - outake);

                if (gamepad1.dpad_right){
                    ramp.setPosition(.30);
                }
                if (gamepad1.dpad_left){
                    ramp.setPosition(0);
                }
            }
            //telemetries
            {
                telemetry.addData("Status", "Initialized");
                telemetry.addData("launcher ticks", launcher.getCurrentPosition());
                telemetry.addData("launcher velocity", launcher.getVelocity());
                telemetry.addData("launcher power", launcher.getPower());
                telemetry.addData("Motors", "left (%.2f), right (%.2f)", frontLeftMotor.getPower(), frontRightMotor.getPower());
                telemetry.addData("Triggers", "left (%.2f, right (%.2f)", gamepad1.left_trigger, gamepad1.right_trigger);
                telemetry.addData("Status", "Run Time: " + runtime.toString());
                telemetry.update();
            }
        }
    }
}