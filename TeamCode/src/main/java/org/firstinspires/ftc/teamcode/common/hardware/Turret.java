package org.firstinspires.ftc.teamcode.common.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.common.bot.Bot;

public class Turret extends HardwareSystem {
    private DcMotor aimMotor;
    private DcMotor shootMotor;
    private Servo distanceServo;

    public Turret(Bot bot) {
        super(bot);
    }

    @Override
    public void init() {
        this.aimMotor = this.bot.hardwareMap.get(DcMotor.class, "motor");
        this.shootMotor = this.bot.hardwareMap.get(DcMotor.class, "motor");
        this.distanceServo = this.bot.hardwareMap.get(Servo.class, "distanceServo");
    }

    public void setAimRotationPower(double rotation) {
        this.aimMotor.setPower(rotation);
    }

    public void setShotPower(double power) {
        this.shootMotor.setPower(power);
    }

    public void setDistance(double position) {
        this.distanceServo.setPosition(position);
    }
}
