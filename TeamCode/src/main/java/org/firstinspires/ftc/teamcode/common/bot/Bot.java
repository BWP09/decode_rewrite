package org.firstinspires.ftc.teamcode.common.bot;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.common.hardware.Drive;
import org.firstinspires.ftc.teamcode.common.hardware.HardwareSystem;
import org.firstinspires.ftc.teamcode.common.hardware.Intake;
import org.firstinspires.ftc.teamcode.common.hardware.Turret;

import java.util.ArrayList;
import java.util.List;

public class Bot {
    public final HardwareMap hardwareMap;
    public final Telemetry telemetry; // replace with panels<->ftc combined telem

    public final Drive drive;
    public final Intake intake;
    public final Turret turret;
    public List<HardwareSystem> subSystems;

    public Bot(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hardwareMap = hardwareMap;
        this.telemetry = telemetry;

        this.subSystems = new ArrayList<>();

        this.drive = new Drive(this);
        this.intake = new Intake(this);
        this.turret = new Turret(this);

        this.subSystems.add(this.drive);
        this.subSystems.add(this.intake);
        this.subSystems.add(this.turret);
    }

    public void initSubSystems() {
        for (HardwareSystem subSystem : this.subSystems) {
            if (subSystem.disabled) { continue; }

            subSystem.init();
        }
    }

    public boolean isDebugMode() {
        return true;
    }
}
