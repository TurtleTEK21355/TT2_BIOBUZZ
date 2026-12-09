package org.firstinspires.ftc.teamcode.chassis;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class EXHardware_robot {
    public DcMotor frontLeftMotor = null;
    private DcMotor backLeftMotor = null;
    public DcMotor frontRightMotor = null;
    private DcMotor backRightMotor = null;
    private DcMotor intake = null;
    public DcMotorEx launcher = null;
    private CRServo leftIntakeServo = null;
    private CRServo rightIntakeServo = null;
    private CRServo aggrovatorOne = null;
    private CRServo aggrovatorTwo = null;
    private Servo ramp = null;
    private ElapsedTime runtime = new ElapsedTime();
    public int LAUNCHER_TARGET_VELOCITY =1350;
    /*1250; //2678 RPM*/
    public int LAUNCHER_MIN_VELOCITY = LAUNCHER_TARGET_VELOCITY - 1320; //2571 RPM
    private boolean lastDpadUp = false;
    private boolean lastDpadDown = false;
    private LinearOpMode opMode = null;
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
            aggrovatorOne = hardwareMap.get(CRServo.class, "windmillServo");
            aggrovatorTwo = hardwareMap.get(CRServo.class, "windmillServotwo");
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
        }
    }
    public void autoMoving(double drive, double strafe, double turn, double duration){
        double basic_duration = duration;
        if(duration <= 0){basic_duration =.05;}
        runtime.reset();
        while (runtime.seconds()<basic_duration && opMode.opModeIsActive()){
            driveTrain(-drive, strafe, turn);
        }
    }

    public void autoIntake (double intake){
        leftIntakeServo.setPower(-intake);
        rightIntakeServo.setPower(intake);
        this.intake.setPower(intake);
    }

    public void autoAgro (double agro){
        aggrovatorOne.setPower(-agro);
        aggrovatorTwo.setPower(-agro);
    }

    public void autoLauncher (boolean throttle ,boolean fire, int power, double duration){
        LAUNCHER_TARGET_VELOCITY = power;
        LAUNCHER_MIN_VELOCITY = LAUNCHER_TARGET_VELOCITY -50;
        double basic_duration = duration;
        if(duration <= 0){basic_duration =.05;}
        runtime.reset();
        while (runtime.seconds()<basic_duration) {
            if (throttle && fire) {
                launcher.setPower(LAUNCHER_TARGET_VELOCITY);
            } else if (throttle) {
                launcher.setPower(LAUNCHER_MIN_VELOCITY);
            } else {
                launcher.setPower(0);
            }
        }
    }

    /**
     * teleop code
     */

    public void driveTrain(double drive, double strafe, double turn)
    {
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
            launcher.setPower(0.4);
        }
    }

    public void velocityUpDate (boolean up, boolean down){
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

    //Launcher_B is a Launcher versin with the motor running at max all the time
    public void launcherB (){


    }

    //Aggregators
    public void agro(boolean in, boolean out){
        if (in){
            aggrovatorOne.setPower(-1);
            aggrovatorTwo.setPower(-1);
        } else if (out) {
            aggrovatorOne.setPower(1);
            aggrovatorTwo.setPower(1);
        } else {
            aggrovatorOne.setPower(0);
            aggrovatorTwo.setPower(0);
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