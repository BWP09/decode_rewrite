package org.firstinspires.ftc.teamcode.common.controls;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.common.config.HardwareConfig;

public class SingleDriverControls extends ControlMapping {
    public SingleDriverControls(Gamepad gamepad1) {
        this.driveAxial = () -> gamepad1.left_stick_y;
        this.driveLateral = () -> gamepad1.left_stick_x;
        this.driveYaw = () -> gamepad1.right_stick_x;

        this.intakeIn = () -> gamepad1.dpadDownWasPressed();
        this.intakeOut = () -> gamepad1.dpadUpWasPressed();

        this.turretRotationPower = () -> (gamepad1.left_bumper ? HardwareConfig.TURRET_AIM_ROTATION_SPEED : 0) +
                (gamepad1.right_bumper ? -HardwareConfig.TURRET_AIM_ROTATION_SPEED : 0);

        this.turretShotPowerIncrease = () -> gamepad1.dpadRightWasPressed();
        this.turretShotPowerDecrease = () -> gamepad1.dpadLeftWasPressed();

        this.turretDistanceIncrease = () -> gamepad1.circleWasPressed();
        this.turretDistanceDecrease = () -> gamepad1.squareWasPressed();
    }
}
