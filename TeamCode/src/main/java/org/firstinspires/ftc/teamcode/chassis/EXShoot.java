package org.firstinspires.ftc.teamcode.chassis;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name="Basic: ShootShot", group="Linear OpMode")
public class EXShoot extends LinearOpMode{
    EXHardware_robot AS = null;
    int x = 0;
    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode(){
        AS = new EXHardware_robot(this);
        waitForStart();
        runtime.reset();

        AS.autoAgro(.5, 2);
        AS.autoLauncher(true, false, 135, 2);
        AS.autoLaunch(2);
        AS.autoMoving(0,0,0);
    }
}
