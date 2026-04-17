package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.common.controls.SingleDriverControls;

@TeleOp(name = "SingleDriverTeleop", group = "teleop")
public class SingleDriverTeleop extends TeleopBase {
    public SingleDriverTeleop() {
        this.controls = new SingleDriverControls(this.gamepad1);
    }
}
