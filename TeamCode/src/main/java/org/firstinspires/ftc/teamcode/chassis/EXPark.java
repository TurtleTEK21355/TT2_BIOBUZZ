package org.firstinspires.ftc.teamcode.chassis;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="EXParkR", group="Linear OpMode")
public class EXPark extends LinearOpMode{
    EXHardware_robot HR = null;
    int x = 0;
    private ElapsedTime runtime = new ElapsedTime();
    public void runOpMode(){
        HR = new EXHardware_robot(hardwareMap);
        waitForStart();
        runtime.reset();
        while (opModeIsActive()){
            if (x==0){
                HR.moving(.25, 0, 0, .5);
                x++;
            } else if (x==1) {
                HR.moving(0, 0, 0, 0);
                x++;
            } else if (x==2) {
                HR.moving(0, -.25, 0, 4);
                x++;
            } else if (x==3){
                HR.moving(0, 0, 0, 0);
                x++;
            }







            else {
                HR.moving(0, 0, 0, 0);
                x++;
            }
        }
    }
}