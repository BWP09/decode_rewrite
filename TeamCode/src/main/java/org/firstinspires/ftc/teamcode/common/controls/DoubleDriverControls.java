package org.firstinspires.ftc.teamcode.common.controls;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.common.config.HardwareConfig;

public class DoubleDriverControls extends ControlMapping {
    public DoubleDriverControls(Gamepad gamepad1, Gamepad gamepad2) {
        this.driveAxial = () -> gamepad1.left_stick_y;
        this.driveLateral = () -> gamepad1.left_stick_x;
        this.driveYaw = () -> gamepad1.right_stick_x;

        this.intakeIn = () -> gamepad1.dpadDownWasPressed();
        this.intakeOut = () -> gamepad1.dpadUpWasPressed();

        this.turretRotationPower = () -> gamepad2.right_stick_x * HardwareConfig.TURRET_AIM_ROTATION_SPEED;

        this.turretShotPowerIncrease = () -> gamepad2.dpadRightWasPressed();
        this.turretShotPowerDecrease = () -> gamepad2.dpadLeftWasPressed();

        this.turretDistanceIncrease = () -> gamepad2.dpadUpWasPressed();
        this.turretDistanceDecrease = () -> gamepad2.dpadDownWasPressed();
    }
}
