package org.firstinspires.ftc.teamcode.common.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.common.bot.Bot;

public class Drive extends HardwareSystem {
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;

    public Drive(Bot bot) {
        super(bot);
    }

    @Override
    public void init() {
        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        frontLeftDrive = this.bot.hardwareMap.get(DcMotor.class, "motor0");
        backLeftDrive = this.bot.hardwareMap.get(DcMotor.class, "motor1");
        frontRightDrive = this.bot.hardwareMap.get(DcMotor.class, "motor2");
        backRightDrive = this.bot.hardwareMap.get(DcMotor.class, "motor3");

        // ########################################################################################
        // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
        // ########################################################################################
        // Most robots need the motors on one side to be reversed to drive forward.
        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
        this.frontLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        this.backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        this.frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        this.backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        this.frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        if (this.bot.isDebugMode()) {
            // Wait for the game to start (driver presses START)
            this.bot.telemetry.addData("Drive", "Initialized");
        }
    }

    public void setPower(double axial, double lateral, double yaw) {
        double max;

        // Combine the joystick requests for each axis-motion to determine each wheel's power.
        // Set up a variable for each drive wheel to save the power level for telemetry.
        double frontLeftPower  = axial + lateral + yaw;
        double frontRightPower = axial - lateral - yaw;
        double backLeftPower   = axial - lateral + yaw;
        double backRightPower  = axial + lateral - yaw;

        // Normalize the values so no wheel power exceeds 100%
        // This ensures that the robot maintains the desired motion.
        max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
        max = Math.max(max, Math.abs(backLeftPower));
        max = Math.max(max, Math.abs(backRightPower));

        if (max > 1.0) {
            frontLeftPower  /= max;
            frontRightPower /= max;
            backLeftPower   /= max;
            backRightPower  /= max;
        }

        // Send calculated power to wheels
        this.frontLeftDrive.setPower(frontLeftPower);
        this.frontRightDrive.setPower(frontRightPower);
        this.backLeftDrive.setPower(backLeftPower);
        this.backRightDrive.setPower(backRightPower);

        if (this.bot.isDebugMode()) {
            // Show the elapsed game time and wheel power.
            this.bot.telemetry.addData("Drive Front left/Right", "%4.2f, %4.2f", frontLeftPower, frontRightPower);
            this.bot.telemetry.addData("Drive Back  left/Right", "%4.2f, %4.2f", backLeftPower, backRightPower);
        }
    }
}
