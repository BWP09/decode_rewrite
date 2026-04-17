package org.firstinspires.ftc.teamcode.common.controls;

import androidx.annotation.NonNull;

import org.firstinspires.ftc.teamcode.common.config.ControlConfig;
import org.firstinspires.ftc.teamcode.common.hardware.Intake;

public abstract class ControlMapping {
    // TRY: make protected field for each subsystem's controls, ex: protected Gamepad intakeGamepad = this.gamepad1;
    // define these and use theme in this class, then just change them in single vs double driver

    protected ControlAction<Float> driveAxial;
    protected ControlAction<Float> driveLateral;
    protected ControlAction<Float> driveYaw;
    protected ControlAction<Boolean> intakeIn;
    protected ControlAction<Boolean> intakeOut;
    protected ControlAction<Double> turretRotationPower;
    protected ControlAction<Boolean> turretShotPowerIncrease;
    protected ControlAction<Boolean> turretShotPowerDecrease;
    protected ControlAction<Boolean> turretDistanceIncrease;
    protected ControlAction<Boolean> turretDistanceDecrease;

//    protected ControlMapping() {}

    private double applyControlCurve(double value) {
        if (ControlConfig.USE_CONTROL_CURVE) {
            return Math.signum(value) * Math.abs(Math.pow(value, ControlConfig.CONTROL_CURVE_EXPONENT));
        }

        return value;
    }

    private double applyDeadZone(double value) {
        return Math.abs(value) > ControlConfig.STICK_DEAD_ZONE ? value : 0;
    }

    protected double applyStickMutations(double value) {
        return this.applyControlCurve(this.applyDeadZone(value));
    }

    public double getDriveAxial() {
        return this.applyStickMutations(-this.driveAxial.value());
    }

    public double getDriveLateral() {
        return this.applyStickMutations(this.driveLateral.value());
    }

    public double getDriveYaw() {
        return this.applyStickMutations(this.driveYaw.value());
    }

    protected Intake.State intakeState = Intake.State.STOP;
    public Intake.State getIntakeDirection() {
        if (this.intakeIn.value()) {
            if (intakeState == Intake.State.IN) {
                intakeState = Intake.State.STOP;
            }
            else {
                intakeState = Intake.State.IN;
            }
        }
        if (this.intakeOut.value()) {
            if (intakeState == Intake.State.OUT) {
                intakeState = Intake.State.STOP;
            }
            else {
                intakeState = Intake.State.OUT;
            }
        }

        return intakeState;
    }

    public double getTurretRotationPower() {
        return turretRotationPower.value();
    }

    protected double turretShotPowerState = 0.0;
    public double getTurretShotPower() {
         if (turretShotPowerIncrease.value()) {
             if (this.turretShotPowerState + ControlConfig.TURRET_SHOT_POWER_INCREMENT < 1.0) {
                 this.turretShotPowerState += ControlConfig.TURRET_SHOT_POWER_INCREMENT;
             }
         }
        if (turretShotPowerDecrease.value()) {
            if (this.turretShotPowerState - ControlConfig.TURRET_SHOT_POWER_INCREMENT > 0.0) {
                this.turretShotPowerState -= ControlConfig.TURRET_SHOT_POWER_INCREMENT;
            }
        }

        return turretShotPowerState;
    }

    protected double turretDistanceState = 0.0;
    public double getTurretDistanceMode() {
        if (turretDistanceIncrease.value()) {
            if (this.turretDistanceState + ControlConfig.TURRET_DISTANCE_INCREMENT < 1.0) {
                this.turretDistanceState += ControlConfig.TURRET_DISTANCE_INCREMENT;
            }
        }
        if (turretDistanceDecrease.value()) {
            if (this.turretDistanceState - ControlConfig.TURRET_DISTANCE_INCREMENT > 0.0) {
                this.turretDistanceState -= ControlConfig.TURRET_DISTANCE_INCREMENT;
            }
        }

        return turretDistanceState;
    }
}
