package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes4.dex */
public class AppMemoryUsage extends TimeOccurred {

    @a
    @c(AppMeasurementSdk.ConditionalUserProperty.VALUE)
    private double memory;

    public AppMemoryUsage(double d7, String str) {
        this.memory = d7;
        this.timeOccurred = str;
    }

    public double getMemory() {
        return this.memory;
    }

    public void setMemory(double d7) {
        this.memory = d7;
    }
}
