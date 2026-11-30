package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.Servo;

public class NectarFlicker {

    private Servo necKick;
    public NectarFlicker(Servo necFlick){
        this.necKick = necFlick;
    }
    public void kickerSet(){
        necKick.setPosition(0.44);
    }

    public void kick(){
        necKick.setPosition(0.44);
    }
}
