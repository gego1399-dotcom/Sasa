package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class zzoh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzoh> CREATOR = new C3546a(28);

    /* renamed from: a, reason: collision with root package name */
    public final String f30826a;

    /* renamed from: b, reason: collision with root package name */
    public final long f30827b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30828c;

    public zzoh(int i10, long j10, String str) {
        this.f30826a = str;
        this.f30827b = j10;
        this.f30828c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f30826a, false);
        f.U0(parcel, 2, 8);
        parcel.writeLong(this.f30827b);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30828c);
        f.W0(V0, parcel);
    }
}
