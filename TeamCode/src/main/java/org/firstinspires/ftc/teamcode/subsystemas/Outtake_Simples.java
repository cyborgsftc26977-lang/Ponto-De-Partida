package org.firstinspires.ftc.teamcode.subsystemas;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Outtake_Simples {

    private DcMotor ShooterA;
    private DcMotor ShooterB;

    public Outtake_Simples(HardwareMap hardwareMap) {

        ShooterA = hardwareMap.get(DcMotor.class, "ShooterA");
        ShooterB = hardwareMap.get(DcMotor.class, "ShooterB");

        ShooterA.setDirection(DcMotorSimple.Direction.FORWARD);
        ShooterB.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    int Potencia = 1;

    public void lancar(){
        ShooterA.setPower(Potencia);
        ShooterB.setPower(Potencia);
    }

    public void voltar(){
        float freio = Potencia/2;

        ShooterA.setPower(-freio);
        ShooterB.setPower(-freio);
    }

    public void parar() throws InterruptedException {
        voltar();
        sleep(200);
        ShooterA.setPower(0);
        ShooterB.setPower(0);
    }

}
