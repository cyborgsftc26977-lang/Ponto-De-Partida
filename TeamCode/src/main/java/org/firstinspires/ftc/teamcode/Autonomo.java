package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsitemas.Intake;
import org.firstinspires.ftc.teamcode.subsitemas.Outtake_Simples;
import org.firstinspires.ftc.teamcode.subsitemas.movimentação_Mecanum_Orientação_à_Arena;

@Autonomous
public class Autonomo extends LinearOpMode {

    private Intake intake;
    private movimentação_Mecanum_Orientação_à_Arena movimentacao;
    private Outtake_Simples outtake;

    @Override
    public void runOpMode() throws InterruptedException {


        movimentacao = new movimentação_Mecanum_Orientação_à_Arena(hardwareMap);
        intake = new Intake(hardwareMap);
        outtake = new Outtake_Simples(hardwareMap);

    }
}
