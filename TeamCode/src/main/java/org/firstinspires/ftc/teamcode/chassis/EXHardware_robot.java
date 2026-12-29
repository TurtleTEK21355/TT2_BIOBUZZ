package org.firstinspires.ftc.teamcode.chassis;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class EXHardware_robot {
    public DcMotor frontLeftMotor = null;
    private DcMotor backLeftMotor = null;
    public DcMotor frontRightMotor = null;
    private DcMotor backRightMotor = null;
    private DcMotor intake = null;
    public DcMotorEx launcher = null;
    private CRServo leftIntakeServo = null;
    private CRServo rightIntakeServo = null;
    private CRServo aggrovatorLeft = null;
    private CRServo aggrovatorRight = null;
    private Servo ramp = null;
    private ElapsedTime runtime = new ElapsedTime();
    public int LAUNCHER_TARGET_VELOCITY =1100;
    public int LAUNCHER_MIN_VELOCITY = LAUNCHER_TARGET_VELOCITY - 25;
    private boolean lastDpadUp = false;
    private boolean lastDpadDown = false;
    private LinearOpMode opMode = null;
    IMU imu;
    RevHubOrientationOnRobot.LogoFacingDirection logoDirection = RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
    RevHubOrientationOnRobot.UsbFacingDirection  usbDirection  = RevHubOrientationOnRobot.UsbFacingDirection.UP;
    public EXHardware_robot(LinearOpMode opMode){
        this.opMode = opMode;
        HardwareMap hardwareMap = opMode.hardwareMap;
        {
            frontLeftMotor = hardwareMap.get(DcMotor.class, "left_front_drive");
            backLeftMotor = hardwareMap.get(DcMotor.class, "left_back_drive");
            frontRightMotor = hardwareMap.get(DcMotor.class, "right_front_drive");
            backRightMotor = hardwareMap.get(DcMotor.class, "right_back_drive");
            intake = hardwareMap.get(DcMotor.class, "intake");
            launcher = hardwareMap.get(DcMotorEx.class, "launcher");
            leftIntakeServo = hardwareMap.get(CRServo.class, "left_intake_servo");
            rightIntakeServo = hardwareMap.get(CRServo.class, "right_intake_servo");
            aggrovatorLeft = hardwareMap.get(CRServo.class, "windmillServo");
            aggrovatorRight = hardwareMap.get(CRServo.class, "windmillServotwo");
            imu = hardwareMap.get(IMU.class, "imu");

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

            RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoDirection, usbDirection);
            imu.initialize(new IMU.Parameters(orientationOnRobot));
        }
    }
    public void autoMoving(double drive, double strafe, double duration){
        if(duration <= 0){return;}
        runtime.reset();
        while (runtime.seconds()<duration && opMode.opModeIsActive()){
            driveTrain(-drive, strafe,0);
        }

    }

    public void autoMnI(double drive, double strafe, double intake, double duration){
        if(duration <= 0){return;}

        runtime.reset();

        while (runtime.seconds()<duration && opMode.opModeIsActive()){
            driveTrain(-drive, strafe,0);

            leftIntakeServo.setPower(-intake);
            rightIntakeServo.setPower(intake);
            this.intake.setPower(intake);
        }
        driveTrain(0, 0, 0);
    }

    public void autoTurning(double turnSpeed, double angle){

        if(turnSpeed <= 0){return;}

        if(angle <= -180){return;}

        if(angle >= 180){return;}
        imu.resetYaw();
        telemary();

        if(angle >= 0){
            while (getYaw()<angle && opMode.opModeIsActive()){
                driveTrain(0,0,-turnSpeed);
                telemary();
            }
        } else {
            while (getYaw()>angle && opMode.opModeIsActive()){
                driveTrain(0,0,turnSpeed);
                telemary();
            }
        }

        driveTrain(0, 0, 0);
        imu.resetYaw();
    }

    public void autoIntake (double intake, double duration){
        if(duration <= 0){return;}
        runtime.reset();
        while (runtime.seconds()<duration && opMode.opModeIsActive()) {

            leftIntakeServo.setPower(-intake);
            rightIntakeServo.setPower(intake);
            this.intake.setPower(intake);
        }
    }

    public void autoAgro (double agro, double duration){
        if(duration <= 0){return;}
        runtime.reset();
        while (runtime.seconds()<duration && opMode.opModeIsActive()) {
        aggrovatorLeft.setPower(-agro);
        aggrovatorRight.setPower(-agro);
        }
    }

    public void autoLauncher (boolean throttle ,boolean fire, int power, double duration){
        LAUNCHER_TARGET_VELOCITY = power;
        LAUNCHER_MIN_VELOCITY = LAUNCHER_TARGET_VELOCITY -50;
        if(duration <= 0){return;}
        runtime.reset();
        while (runtime.seconds()<duration) {
            if (throttle && fire) {
                launcher.setPower(LAUNCHER_TARGET_VELOCITY);
            } else if (throttle) {
                launcher.setPower(LAUNCHER_MIN_VELOCITY);
            } else {
                launcher.setPower(0);
            }
        }
    }

    public void autoLaunch (double duration ){
        if(duration <= 0){return;}
        runtime.reset();

        while (runtime.seconds()<duration) {

            launcher.setVelocity(1155);



            if(launcher.getVelocity() >= 1150){
                aggrovatorLeft.setPower(-1);
                aggrovatorRight.setPower(1);
                intake.setPower(1);
            }

        }
    }

    public double getYaw (){
        YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
        return orientation.getYaw(AngleUnit.DEGREES);
    }
    public void telemary (){
        opMode.telemetry.addData("Status", "Initialized");
        opMode.telemetry.addData("launcher ticks", launcher.getCurrentPosition());
        opMode.telemetry.addData("launcher velocity", launcher.getVelocity());
        opMode.telemetry.addData("objective velocity", LAUNCHER_TARGET_VELOCITY);
        opMode.telemetry.addData("launcher power", launcher.getPower());
        opMode.telemetry.addData("Motors", "left (%.2f), right (%.2f)", frontLeftMotor.getPower(), frontRightMotor.getPower());
        opMode.telemetry.addData("Status", "Run Time: " + runtime.toString());
        opMode.telemetry.addData("Hub orientation", "Logo=%s   USB=%s\n ", logoDirection, usbDirection);
        opMode.telemetry.addData("Yaw (Z)", "%.2f Deg. (Heading)", getYaw());
        opMode.telemetry.update();
    }

    /**
     * teleop code
     */

    public void driveTrain(double drive, double strafe, double turn) {
        frontLeftMotor.setPower(drive - strafe - turn);
        backLeftMotor.setPower(drive + strafe - turn);
        frontRightMotor.setPower(drive + strafe + turn);
        backRightMotor.setPower(drive - strafe + turn);
    }

    //Launcher_A is the standard Launcher we have been running
    public void launcherA (boolean fire, boolean back){
        if (fire) {
            launcher.setVelocity(LAUNCHER_TARGET_VELOCITY);
        } else if (back) {
            launcher.setPower(-0.3);
        }else {
            launcher.setPower(0.3);
        }
    }

    public void velocityUpDate(boolean up, boolean down){
        if (up && !lastDpadUp){
            LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY +50;
            LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY +50;
        }
        lastDpadUp = up;

        if (down && !lastDpadDown){
            LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY -50;
            LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY -50;
        }
        lastDpadDown = down;
    }

    public void velocityUpDate2 (boolean up, boolean down, boolean upX2, boolean downX2){


        if (up && !lastDpadUp){
            LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY +50;
            LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY +50;
        }
        lastDpadUp = up;

        if (down && !lastDpadDown){
            LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY -50;
            LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY -50;
        }
        lastDpadDown = down;

        if (upX2 && !lastDpadUp){
            LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY +100;
            LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY +100;
        }
        lastDpadUp = upX2;

        if (downX2 && !lastDpadDown){
            LAUNCHER_TARGET_VELOCITY = LAUNCHER_TARGET_VELOCITY -100;
            LAUNCHER_MIN_VELOCITY = LAUNCHER_MIN_VELOCITY -100;
        }
        lastDpadDown = downX2;
    }

    //LauncherB is a Launcher versin with the motor running at max all the time
    public void launcherB (boolean back){
        if (back) {
            launcher.setPower(-0.3);
        }else {
            launcher.setVelocity(LAUNCHER_TARGET_VELOCITY);
        }
    }
    public void setSpeed (boolean button, int speed){
        if (button) {
            LAUNCHER_TARGET_VELOCITY = speed;
        }
    }
    public void agro(boolean in, boolean out){
        if (in){
            aggrovatorLeft.setPower(-1);
            aggrovatorRight.setPower(1);
        } else if (out) {
            aggrovatorLeft.setPower(1);
            aggrovatorRight.setPower(-1);
        } else {
            aggrovatorLeft.setPower(0);
            aggrovatorRight.setPower(0);
        }
    }

    public void intake(double in, double out) {
        leftIntakeServo.setPower(-in + out);
        rightIntakeServo.setPower(in - out);
        intake.setPower(in - out);
    }

    public void setRamp(boolean in, boolean out){
        if (in){
            ramp.setPosition(.30);
        }
        if (out){
            ramp.setPosition(0);
        }
    }
}