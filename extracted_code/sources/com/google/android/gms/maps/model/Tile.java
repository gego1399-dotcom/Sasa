package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class Tile extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Tile> CREATOR = new C3546a(12);

    /* renamed from: a, reason: collision with root package name */
    public final int f30784a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30785b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f30786c;

    public Tile(int i10, int i11, byte[] bArr) {
        this.f30784a = i10;
        this.f30785b = i11;
        this.f30786c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30784a);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30785b);
        f.G0(parcel, 4, this.f30786c, false);
        f.W0(V0, parcel);
    }
}
