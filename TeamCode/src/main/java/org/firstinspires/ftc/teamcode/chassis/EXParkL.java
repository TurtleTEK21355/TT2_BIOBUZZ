package org.firstinspires.ftc.teamcode.chassis;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="EXParkL", group="Linear OpMode")
public class EXParkL extends LinearOpMode{
    EXHardware_robot HR = null;
    int x = 0;
    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode(){
        HR = new EXHardware_robot(this);
        waitForStart();
        runtime.reset();
        {
                HR.autoMoving(.25, 0, 0, .5);
                HR.autoMoving(0, 0, 0, 0);
                HR.autoMoving(0, .25, 0, 1.5);
                HR.autoMoving(0, 0, 0, 0);
        }
    }
}