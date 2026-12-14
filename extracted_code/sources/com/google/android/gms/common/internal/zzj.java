package com.google.android.gms.common.internal;

import Fb.r;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new r(4);

    /* renamed from: a, reason: collision with root package name */
    public Bundle f29114a;

    /* renamed from: b, reason: collision with root package name */
    public Feature[] f29115b;

    /* renamed from: c, reason: collision with root package name */
    public int f29116c;

    /* renamed from: d, reason: collision with root package name */
    public ConnectionTelemetryConfiguration f29117d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.F0(parcel, 1, this.f29114a, false);
        za.f.S0(parcel, 2, this.f29115b, i10);
        int i11 = this.f29116c;
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(i11);
        za.f.O0(parcel, 4, this.f29117d, i10);
        za.f.W0(V0, parcel);
    }
}
