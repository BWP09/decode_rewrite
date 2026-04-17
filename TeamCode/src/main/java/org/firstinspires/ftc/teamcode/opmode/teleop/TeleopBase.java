package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.common.bot.Bot;
import org.firstinspires.ftc.teamcode.common.controls.ControlMapping;
import org.firstinspires.ftc.teamcode.common.hardware.Intake;

public class TeleopBase extends LinearOpMode {
    protected Bot bot;
    protected ControlMapping controls;

    @Override
    public void runOpMode() throws InterruptedException {
        this.bot = new Bot(this.hardwareMap, this.telemetry);
        this.bot.initSubSystems();

        this.waitForStart();

        while (this.opModeIsActive()) {
            double axial   = this.controls.getDriveAxial();
            double lateral = this.controls.getDriveLateral();
            double yaw     = this.controls.getDriveYaw();
            this.bot.drive.setPower(axial, lateral, yaw);

            Intake.State intakeState = this.controls.getIntakeDirection();
            this.bot.intake.setDirection(intakeState);

            double turretRotationPower = this.controls.getTurretRotationPower();
            this.bot.turret.setAimRotationPower(turretRotationPower);

            double turretShotPower = this.controls.getTurretShotPower();
            this.bot.turret.setShotPower(turretShotPower);

            double turretDistanceMode = this.controls.getTurretDistanceMode();
            this.bot.turret.setDistance(turretDistanceMode);

            this.sleep(10);
            this.idle();
        }
    }
}
