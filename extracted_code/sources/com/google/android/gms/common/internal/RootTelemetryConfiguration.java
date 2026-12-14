package com.google.android.gms.common.internal;

import Fb.r;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new r(3);

    /* renamed from: a, reason: collision with root package name */
    public final int f29074a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29075b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29076c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29077d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29078e;

    public RootTelemetryConfiguration(int i10, int i11, int i12, boolean z5, boolean z6) {
        this.f29074a = i10;
        this.f29075b = z5;
        this.f29076c = z6;
        this.f29077d = i11;
        this.f29078e = i12;
    }

    public int getBatchPeriodMillis() {
        return this.f29077d;
    }

    public int getMaxMethodInvocationsInBatch() {
        return this.f29078e;
    }

    public boolean getMethodInvocationTelemetryEnabled() {
        return this.f29075b;
    }

    public boolean getMethodTimingTelemetryEnabled() {
        return this.f29076c;
    }

    public int getVersion() {
        return this.f29074a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        int version = getVersion();
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(version);
        boolean methodInvocationTelemetryEnabled = getMethodInvocationTelemetryEnabled();
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(methodInvocationTelemetryEnabled ? 1 : 0);
        boolean methodTimingTelemetryEnabled = getMethodTimingTelemetryEnabled();
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(methodTimingTelemetryEnabled ? 1 : 0);
        int batchPeriodMillis = getBatchPeriodMillis();
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(batchPeriodMillis);
        int maxMethodInvocationsInBatch = getMaxMethodInvocationsInBatch();
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(maxMethodInvocationsInBatch);
        za.f.W0(V0, parcel);
    }
}
