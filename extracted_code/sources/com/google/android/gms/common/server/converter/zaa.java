package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new m(22);

    /* renamed from: a, reason: collision with root package name */
    public final int f29168a;

    /* renamed from: b, reason: collision with root package name */
    public final StringToIntConverter f29169b;

    public zaa(int i10, StringToIntConverter stringToIntConverter) {
        this.f29168a = i10;
        this.f29169b = stringToIntConverter;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29168a);
        f.O0(parcel, 2, this.f29169b, i10);
        f.W0(V0, parcel);
    }

    public zaa(StringToIntConverter stringToIntConverter) {
        this.f29168a = 1;
        this.f29169b = stringToIntConverter;
    }
}
