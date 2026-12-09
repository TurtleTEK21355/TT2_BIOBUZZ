package org.firstinspires.ftc.teamcode.chassis;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name="Basic: EXShoot", group="Linear OpMode")
public class EXShoot extends LinearOpMode{
    EXHardware_robot HRT = null;
    int x = 0;
    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode(){
        HRT = new EXHardware_robot(this);
        waitForStart();
        runtime.reset();
        {
                HRT.autoMoving(.25, 0, 0, .5);
                HRT.autoMoving(0, 0, 0, 0);
                HRT.autoMoving(0, -.25, 0, 4);
                HRT.autoMoving(0, 0, 0, 0);
        }
    }
}
