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
        HRT = new EXHardware_robot(hardwareMap);
        waitForStart();
        runtime.reset();
        while (opModeIsActive()){
            if (x==0){
                HRT.moving(.25, 0, 0, .5);
                x++;
            } else if (x==1) {
                HRT.moving(0, 0, 0, 0);
                x++;
            } else if (x==2) {
                HRT.moving(0, -.25, 0, 4);
                x++;
            } else if (x==3){
                HRT.moving(0, 0, 0, 0);
                x++;
            }







            else {
                HRT.moving(0, 0, 0, 0);
                x++;
            }
        }
    }
}
