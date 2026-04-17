package org.firstinspires.ftc.teamcode.common.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.common.bot.Bot;
import org.firstinspires.ftc.teamcode.common.config.HardwareConfig;

public class Intake extends HardwareSystem {
    public enum State {
        STOP,
        IN,
        OUT,
    }

    private DcMotor motor;

    public Intake(Bot bot) {
        super(bot);
    }

    @Override
    public void init() {
        this.motor = this.bot.hardwareMap.get(DcMotor.class, "motor7");
    }

    public void setDirection(State direction) {
        switch (direction) {
            case STOP:
                this.motor.setPower(0);
                break;

            case IN:
                this.motor.setPower(HardwareConfig.INTAKE_ROTATION_SPEED);
                break;

            case OUT:
                this.motor.setPower(-HardwareConfig.INTAKE_ROTATION_SPEED);
                break;
        }
    }
}

