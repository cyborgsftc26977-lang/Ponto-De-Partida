/*aqui fica a programação para realizar o intake usando mecanismo rotativos sempre usar um clone do repositorio*/



package org.firstinspires.ftc.teamcode.subsystemas;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Intake {



    private DcMotor motorIntake;

    private Servo travaDoShooter;

    public Intake(HardwareMap hardwareMap) {

        travaDoShooter = hardwareMap.get(Servo.class,"travaDoShooter"); /* <- mecanismo de trava para evitar lançamnetos antes da hora certa*/

        motorIntake = hardwareMap.get(DcMotor.class, "intake");
        motorIntake.setDirection(DcMotor.Direction.FORWARD); /* <- direção dos motores*/
        motorIntake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }


/*aqui ficarà as funçôes*/
    public void coletar() {
        motorIntake.setPower(1.0);
    }

    public void voltar() {
        motorIntake.setPower(-1.0);
    }


    public void parar() {
        motorIntake.setPower(0);
    }

    public void travaBaixo(){travaDoShooter.setPosition(1);}



    public void travaCima(){travaDoShooter.setPosition(0);}

}