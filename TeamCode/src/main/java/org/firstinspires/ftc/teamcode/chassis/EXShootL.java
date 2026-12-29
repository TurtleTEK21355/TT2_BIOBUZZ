package org.firstinspires.ftc.teamcode.chassis;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name="AutoShootL", group="Linear OpMode")
public class EXShootL extends LinearOpMode{
    EXHardware_robot AS = null;
    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode(){
        AS = new EXHardware_robot(this);
        waitForStart();
        runtime.reset();
        sleep(15000);
        AS.autoLaunch(10);
        AS.autoMoving(-.25, 0, .5);
        AS.autoMoving(0, -.5,  2.5);
        AS.autoMoving(0,.25,.25);

    }
}
