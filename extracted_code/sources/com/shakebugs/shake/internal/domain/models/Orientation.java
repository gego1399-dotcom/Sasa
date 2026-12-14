package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes4.dex */
public class Orientation extends TimeOccurred {

    @a
    @c(AppMeasurementSdk.ConditionalUserProperty.VALUE)
    private int orientation;

    public Orientation(int i10, String str) {
        this.orientation = i10;
        this.timeOccurred = str;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public void setOrientation(int i10) {
        this.orientation = i10;
    }
}
