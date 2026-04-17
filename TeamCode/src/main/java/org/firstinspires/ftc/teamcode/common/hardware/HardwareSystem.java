package org.firstinspires.ftc.teamcode.common.hardware;

import org.firstinspires.ftc.teamcode.common.bot.Bot;

public abstract class HardwareSystem {
    protected final Bot bot;
    public boolean disabled = false;

    protected HardwareSystem(Bot bot) {
        this.bot = bot;
    }

    public void disable() {
        this.disabled = true;
    }

    public abstract void init();
}
