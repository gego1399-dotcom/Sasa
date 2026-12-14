package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h5.C3546a;
import java.util.ArrayList;
import za.f;

/* loaded from: classes3.dex */
public final class CircleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CircleOptions> CREATOR = new C3546a(16);

    /* renamed from: a, reason: collision with root package name */
    public LatLng f30698a = null;

    /* renamed from: b, reason: collision with root package name */
    public double f30699b = 0.0d;

    /* renamed from: c, reason: collision with root package name */
    public float f30700c = 10.0f;

    /* renamed from: d, reason: collision with root package name */
    public int f30701d = -16777216;

    /* renamed from: e, reason: collision with root package name */
    public int f30702e = 0;

    /* renamed from: f, reason: collision with root package name */
    public float f30703f = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: g, reason: collision with root package name */
    public boolean f30704g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f30705h = false;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f30706i = null;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 2, this.f30698a, i10);
        double d7 = this.f30699b;
        f.U0(parcel, 3, 8);
        parcel.writeDouble(d7);
        float f6 = this.f30700c;
        f.U0(parcel, 4, 4);
        parcel.writeFloat(f6);
        int i11 = this.f30701d;
        f.U0(parcel, 5, 4);
        parcel.writeInt(i11);
        int i12 = this.f30702e;
        f.U0(parcel, 6, 4);
        parcel.writeInt(i12);
        float f10 = this.f30703f;
        f.U0(parcel, 7, 4);
        parcel.writeFloat(f10);
        boolean z5 = this.f30704g;
        f.U0(parcel, 8, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f30705h;
        f.U0(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        f.T0(parcel, 10, this.f30706i);
        f.W0(V0, parcel);
    }
}
