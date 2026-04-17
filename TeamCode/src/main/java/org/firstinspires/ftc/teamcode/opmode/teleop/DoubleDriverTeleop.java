package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.common.controls.DoubleDriverControls;

@TeleOp(name = "DoubleDriverTeleop", group = "teleop")
public class DoubleDriverTeleop extends TeleopBase {
    public DoubleDriverTeleop() {
        this.controls = new DoubleDriverControls(this.gamepad1, this.gamepad2);
    }
}
