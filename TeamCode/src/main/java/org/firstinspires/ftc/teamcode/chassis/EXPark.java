package org.firstinspires.ftc.teamcode.chassis;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="ParkR", group="Linear OpMode")
public class EXPark extends LinearOpMode{
    EXHardware_robot AR = null;
    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode(){
        AR = new EXHardware_robot(this);
        waitForStart();
        runtime.reset();
        {
            AR.autoMoving(.25, 0, .5);
            AR.autoMoving(0, 0,  0);
            AR.autoMoving(0, -.25, 4);
            AR.autoMoving(0, 0, 0);
        }
    }
}