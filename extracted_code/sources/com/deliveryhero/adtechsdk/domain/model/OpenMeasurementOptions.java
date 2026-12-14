package com.deliveryhero.adtechsdk.domain.model;

import A.AbstractC0032a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementOptions;", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "createSessionWhenMainLooperIsIdle", "", "<init>", "(Z)V", "getCreateSessionWhenMainLooperIsIdle", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OpenMeasurementOptions implements AdOptions {
    private final boolean createSessionWhenMainLooperIsIdle;

    public OpenMeasurementOptions() {
        this(false, 1, null);
    }

    public static /* synthetic */ OpenMeasurementOptions copy$default(OpenMeasurementOptions openMeasurementOptions, boolean z5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = openMeasurementOptions.createSessionWhenMainLooperIsIdle;
        }
        return openMeasurementOptions.copy(z5);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCreateSessionWhenMainLooperIsIdle() {
        return this.createSessionWhenMainLooperIsIdle;
    }

    public final OpenMeasurementOptions copy(boolean createSessionWhenMainLooperIsIdle) {
        return new OpenMeasurementOptions(createSessionWhenMainLooperIsIdle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OpenMeasurementOptions) && this.createSessionWhenMainLooperIsIdle == ((OpenMeasurementOptions) other).createSessionWhenMainLooperIsIdle;
    }

    public final boolean getCreateSessionWhenMainLooperIsIdle() {
        return this.createSessionWhenMainLooperIsIdle;
    }

    public int hashCode() {
        return Boolean.hashCode(this.createSessionWhenMainLooperIsIdle);
    }

    public String toString() {
        return AbstractC0032a.f("OpenMeasurementOptions(createSessionWhenMainLooperIsIdle=", ")", this.createSessionWhenMainLooperIsIdle);
    }

    public OpenMeasurementOptions(boolean z5) {
        this.createSessionWhenMainLooperIsIdle = z5;
    }

    public /* synthetic */ OpenMeasurementOptions(boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z5);
    }
}
