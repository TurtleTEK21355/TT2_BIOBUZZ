package org.firstinspires.ftc.teamcode.chassis;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class EXHardware_robot {
    public DcMotor frontLeftMotor = null;
    private DcMotor backLeftMotor = null;
    private DcMotor frontRightMotor = null;
    private DcMotor backRightMotor = null;
    private DcMotor motorOne = null;
    private DcMotorEx motorTwo = null;
    private CRServo crServoOne = null;
    private CRServo crServoTwo = null;
    private CRServo crServoThree = null;
    private CRServo crServoFour = null;
    private ElapsedTime runtime = new ElapsedTime();
    public int LAUNCHER_TARGET_VELOCITY =1350;
    /*1250; //2678 RPM*/
    public int LAUNCHER_MIN_VELOCITY = LAUNCHER_TARGET_VELOCITY - 1320; //2571 RPM
    public EXHardware_robot(HardwareMap hardwareMap){
        {
            frontLeftMotor = hardwareMap.get(DcMotor.class, "left_front_drive");
            backLeftMotor = hardwareMap.get(DcMotor.class, "left_back_drive");
            frontRightMotor = hardwareMap.get(DcMotor.class, "right_front_drive");
            backRightMotor = hardwareMap.get(DcMotor.class, "right_back_drive");
            motorOne = hardwareMap.get(DcMotor.class, "intake");
            motorTwo = hardwareMap.get(DcMotorEx.class, "launcher");
            crServoOne = hardwareMap.get(CRServo.class, "left_intake_servo");
            crServoTwo = hardwareMap.get(CRServo.class, "right_intake_servo");
            crServoThree = hardwareMap.get(CRServo.class, "windmillServo");
            crServoFour = hardwareMap.get(CRServo.class, "windmillServotwo");
            frontLeftMotor.setDirection(DcMotor.Direction.FORWARD);
            backLeftMotor.setDirection(DcMotor.Direction.FORWARD);
            frontRightMotor.setDirection(DcMotor.Direction.REVERSE);
            backRightMotor.setDirection(DcMotor.Direction.REVERSE);
            motorOne.setDirection(DcMotor.Direction.FORWARD);
            motorTwo.setDirection(DcMotor.Direction.REVERSE);
            frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
    }
    public void moving (double drive, double strafe, double turn, double duration){
        double basic_duration = duration;
        if(duration <= 0){basic_duration =.05;}
        runtime.reset();
        while (runtime.seconds()<basic_duration) {


            frontLeftMotor.setPower(-drive - strafe - turn);
            backLeftMotor.setPower(-drive + strafe - turn);
            frontRightMotor.setPower(-drive + strafe + turn);
            backRightMotor.setPower(-drive - strafe + turn);
        }
    }
    public void a (){}

    public void b (double intake){
        crServoOne.setPower(-intake);
        crServoTwo.setPower(intake);
        motorOne.setPower(intake);
    }
    public void c (double agro){
        crServoThree.setPower(-agro);
        crServoFour.setPower(-agro);
    }
    public void launcher (boolean throttle ,boolean fire, int power, double duration){
        LAUNCHER_TARGET_VELOCITY = power;
        LAUNCHER_MIN_VELOCITY = LAUNCHER_TARGET_VELOCITY -50;
        double basic_duration = duration;
        if(duration <= 0){basic_duration =.05;}
        runtime.reset();
        while (runtime.seconds()<basic_duration) {
            if (throttle && fire) {
                motorTwo.setPower(LAUNCHER_TARGET_VELOCITY);
            } else if (throttle) {
                motorTwo.setPower(LAUNCHER_MIN_VELOCITY);
            } else {
                motorTwo.setPower(0);
            }
        }
    }
    public void e (){}
}