package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;

/* loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new m(15);

    /* renamed from: a, reason: collision with root package name */
    public final RootTelemetryConfiguration f29023a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29024b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29025c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f29026d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29027e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f29028f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z5, boolean z6, int[] iArr, int i10, int[] iArr2) {
        this.f29023a = rootTelemetryConfiguration;
        this.f29024b = z5;
        this.f29025c = z6;
        this.f29026d = iArr;
        this.f29027e = i10;
        this.f29028f = iArr2;
    }

    public int getMaxMethodInvocationsLogged() {
        return this.f29027e;
    }

    public int[] getMethodInvocationMethodKeyAllowlist() {
        return this.f29026d;
    }

    public int[] getMethodInvocationMethodKeyDisallowlist() {
        return this.f29028f;
    }

    public boolean getMethodInvocationTelemetryEnabled() {
        return this.f29024b;
    }

    public boolean getMethodTimingTelemetryEnabled() {
        return this.f29025c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.O0(parcel, 1, this.f29023a, i10);
        boolean methodInvocationTelemetryEnabled = getMethodInvocationTelemetryEnabled();
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(methodInvocationTelemetryEnabled ? 1 : 0);
        boolean methodTimingTelemetryEnabled = getMethodTimingTelemetryEnabled();
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(methodTimingTelemetryEnabled ? 1 : 0);
        za.f.K0(parcel, 4, getMethodInvocationMethodKeyAllowlist(), false);
        int maxMethodInvocationsLogged = getMaxMethodInvocationsLogged();
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(maxMethodInvocationsLogged);
        za.f.K0(parcel, 6, getMethodInvocationMethodKeyDisallowlist(), false);
        za.f.W0(V0, parcel);
    }
}
