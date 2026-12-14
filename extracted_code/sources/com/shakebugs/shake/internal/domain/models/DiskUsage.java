package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes4.dex */
public class DiskUsage extends TimeOccurred {

    @a
    @c(AppMeasurementSdk.ConditionalUserProperty.VALUE)
    private long diskUsage;

    public DiskUsage(long j10, String str) {
        this.diskUsage = j10;
        this.timeOccurred = str;
    }

    public long getDiskUsage() {
        return this.diskUsage;
    }

    public void setDiskUsage(long j10) {
        this.diskUsage = j10;
    }
}
