package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;

/* loaded from: classes4.dex */
public class BatteryUsage extends TimeOccurred {

    @a
    @c("battery_level")
    private float batteryLevel;

    @a
    @c("battery_status")
    private int batteryStatus;

    public BatteryUsage(int i10, float f6, String str) {
        this.batteryStatus = i10;
        this.batteryLevel = f6;
        this.timeOccurred = str;
    }

    public float getBatteryLevel() {
        return this.batteryLevel;
    }

    public int getBatteryStatus() {
        return this.batteryStatus;
    }

    public void setBatteryLevel(float f6) {
        this.batteryLevel = f6;
    }

    public void setBatteryStatus(int i10) {
        this.batteryStatus = i10;
    }
}
