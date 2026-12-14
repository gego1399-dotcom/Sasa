package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new m(24);

    /* renamed from: a, reason: collision with root package name */
    public final int f29170a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29171b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29172c;

    public zac(int i10, int i11, String str) {
        this.f29170a = i10;
        this.f29171b = str;
        this.f29172c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29170a);
        f.P0(parcel, 2, this.f29171b, false);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29172c);
        f.W0(V0, parcel);
    }

    public zac(String str, int i10) {
        this.f29170a = 1;
        this.f29171b = str;
        this.f29172c = i10;
    }
}
