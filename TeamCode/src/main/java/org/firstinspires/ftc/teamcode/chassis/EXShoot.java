package org.firstinspires.ftc.teamcode.chassis;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name="AutoShoot", group="Linear OpMode")
public class EXShoot extends LinearOpMode{
    EXHardware_robot AS = null;
    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode(){
        AS = new EXHardware_robot(this);
        waitForStart();
        runtime.reset();

        AS.autoMnI(.5,0,1,2);
        AS.autoMoving(.5,0,2);
        AS.autoTurning(.3, 90);
        AS.autoLaunch(12);
        AS.autoMoving(0,0,2);
        AS.autoMoving(0,0,2);
        AS.autoTurning(.3,-90);
        AS.autoMoving(0,0,0);

    }
}