package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h5.C3546a;
import lc.C4151b;
import za.f;

/* loaded from: classes3.dex */
public final class GroundOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new C3546a(17);

    /* renamed from: a, reason: collision with root package name */
    public C4151b f30711a;

    /* renamed from: b, reason: collision with root package name */
    public LatLng f30712b;

    /* renamed from: c, reason: collision with root package name */
    public float f30713c;

    /* renamed from: d, reason: collision with root package name */
    public float f30714d;

    /* renamed from: e, reason: collision with root package name */
    public LatLngBounds f30715e;

    /* renamed from: f, reason: collision with root package name */
    public float f30716f;

    /* renamed from: g, reason: collision with root package name */
    public float f30717g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f30718h = true;

    /* renamed from: i, reason: collision with root package name */
    public float f30719i = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: j, reason: collision with root package name */
    public float f30720j = 0.5f;

    /* renamed from: k, reason: collision with root package name */
    public float f30721k = 0.5f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f30722l = false;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.J0(parcel, 2, this.f30711a.f51365a.asBinder());
        f.O0(parcel, 3, this.f30712b, i10);
        float f6 = this.f30713c;
        f.U0(parcel, 4, 4);
        parcel.writeFloat(f6);
        float f10 = this.f30714d;
        f.U0(parcel, 5, 4);
        parcel.writeFloat(f10);
        f.O0(parcel, 6, this.f30715e, i10);
        float f11 = this.f30716f;
        f.U0(parcel, 7, 4);
        parcel.writeFloat(f11);
        float f12 = this.f30717g;
        f.U0(parcel, 8, 4);
        parcel.writeFloat(f12);
        boolean z5 = this.f30718h;
        f.U0(parcel, 9, 4);
        parcel.writeInt(z5 ? 1 : 0);
        float f13 = this.f30719i;
        f.U0(parcel, 10, 4);
        parcel.writeFloat(f13);
        float f14 = this.f30720j;
        f.U0(parcel, 11, 4);
        parcel.writeFloat(f14);
        float f15 = this.f30721k;
        f.U0(parcel, 12, 4);
        parcel.writeFloat(f15);
        boolean z6 = this.f30722l;
        f.U0(parcel, 13, 4);
        parcel.writeInt(z6 ? 1 : 0);
        f.W0(V0, parcel);
    }
}
