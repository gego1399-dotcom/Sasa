package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class zzaf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaf> CREATOR = new C3546a(25);

    /* renamed from: a, reason: collision with root package name */
    public final long f30805a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30806b;

    /* renamed from: c, reason: collision with root package name */
    public final long f30807c;

    public zzaf(int i10, long j10, long j11) {
        this.f30805a = j10;
        this.f30806b = i10;
        this.f30807c = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 8);
        parcel.writeLong(this.f30805a);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30806b);
        f.U0(parcel, 3, 8);
        parcel.writeLong(this.f30807c);
        f.W0(V0, parcel);
    }
}
