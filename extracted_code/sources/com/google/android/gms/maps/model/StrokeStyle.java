package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class StrokeStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StrokeStyle> CREATOR = new C3546a(10);

    /* renamed from: a, reason: collision with root package name */
    public final float f30777a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30778b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30779c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f30780d;

    /* renamed from: e, reason: collision with root package name */
    public final StampStyle f30781e;

    public StrokeStyle(float f6, int i10, int i11, boolean z5, StampStyle stampStyle) {
        this.f30777a = f6;
        this.f30778b = i10;
        this.f30779c = i11;
        this.f30780d = z5;
        this.f30781e = stampStyle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 2, 4);
        parcel.writeFloat(this.f30777a);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30778b);
        f.U0(parcel, 4, 4);
        parcel.writeInt(this.f30779c);
        f.U0(parcel, 5, 4);
        parcel.writeInt(this.f30780d ? 1 : 0);
        f.O0(parcel, 6, this.f30781e, i10);
        f.W0(V0, parcel);
    }
}
