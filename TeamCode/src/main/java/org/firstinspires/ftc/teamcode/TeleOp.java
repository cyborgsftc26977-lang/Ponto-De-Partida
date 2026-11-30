package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsitemas.Intake;
import org.firstinspires.ftc.teamcode.subsitemas.Outtake_Simples;
import org.firstinspires.ftc.teamcode.subsitemas.movimentação_Mecanum_Orientação_à_Arena;
import org.firstinspires.ftc.teamcode.TeleOp;


@com.qualcomm.robotcore.eventloop.opmode.TeleOp
public class TeleOp extends LinearOpMode {

    private Intake intake;
    private movimentação_Mecanum_Orientação_à_Arena movimentacao;
    private Outtake_Simples outtake;
    private boolean upAnterior = false;
    private boolean downAnterior = false;


    @Override
    public void runOpMode() throws InterruptedException {

        movimentacao = new movimentação_Mecanum_Orientação_à_Arena(hardwareMap);
        intake = new Intake(hardwareMap);
        outtake = new Outtake_Simples(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {

            // =========================
            // MOVIMENTAÇÃO FIELD CENTRIC
            // =========================

            double x = gamepad1.left_stick_x;
            double y = gamepad1.left_stick_y;
            double rotacao = gamepad1.right_stick_x;

            movimentacao.movimentar(x, y, rotacao);

            // Zera o heading do IMU
            if (gamepad1.options) {
                movimentacao.zerarHeading();
            }

            // =========================
            // INTAKE
            // =========================

            if (gamepad1.left_bumper) {
                intake.coletar();
            }
            else if (gamepad1.right_bumper) {
                intake.voltar();
            }
            else {
                intake.parar();
            }

            // =========================
            // TRAVA DO SHOOTER
            // =========================

            // D-pad UP: ergue a trava
            if (gamepad1.dpad_up) {

                intake.travaCima();
            }

            // D-pad DOWN: abaixa a trava
            if (gamepad1.dpad_down) {
                intake.travaBaixo();
            }

            // =========================
            // OUTTAKE
            // =========================

            if (gamepad1.right_trigger > 0.5) {
                outtake.atirar();
            }

            if (gamepad1.left_trigger > 0.5) {
                outtake.parar();
            }


            // =========================
            // TELEMETRIA
            // =========================

            //telemetry.addData("Heading", movimentacao.getHeading());
            //telemetry.update();
        }
    }
}