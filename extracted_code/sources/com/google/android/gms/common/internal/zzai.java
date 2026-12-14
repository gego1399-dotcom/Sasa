package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;

@Deprecated
/* loaded from: classes3.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new m(13);

    /* renamed from: a, reason: collision with root package name */
    public final int f29113a;

    public zzai(int i10) {
        this.f29113a = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29113a);
        za.f.W0(V0, parcel);
    }
}
