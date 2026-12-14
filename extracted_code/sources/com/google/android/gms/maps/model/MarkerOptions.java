package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h5.C3546a;
import lc.C4151b;
import za.f;

/* loaded from: classes3.dex */
public class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new C3546a(21);

    /* renamed from: a, reason: collision with root package name */
    public LatLng f30728a;

    /* renamed from: b, reason: collision with root package name */
    public String f30729b;

    /* renamed from: c, reason: collision with root package name */
    public String f30730c;

    /* renamed from: d, reason: collision with root package name */
    public C4151b f30731d;

    /* renamed from: g, reason: collision with root package name */
    public boolean f30734g;
    public float n;

    /* renamed from: p, reason: collision with root package name */
    public View f30741p;

    /* renamed from: q, reason: collision with root package name */
    public int f30742q;

    /* renamed from: r, reason: collision with root package name */
    public String f30743r;

    /* renamed from: e, reason: collision with root package name */
    public float f30732e = 0.5f;

    /* renamed from: f, reason: collision with root package name */
    public float f30733f = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f30735h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f30736i = false;

    /* renamed from: j, reason: collision with root package name */
    public float f30737j = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: k, reason: collision with root package name */
    public float f30738k = 0.5f;

    /* renamed from: l, reason: collision with root package name */
    public float f30739l = BitmapDescriptorFactory.HUE_RED;
    public float m = 1.0f;

    /* renamed from: o, reason: collision with root package name */
    public int f30740o = 0;

    public void K0(C4151b c4151b) {
        this.f30731d = c4151b;
    }

    public void L0(float f6, float f10) {
        this.f30738k = f6;
        this.f30739l = f10;
    }

    public void M0(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f30728a = latLng;
    }

    public void O0(float f6) {
        this.f30737j = f6;
    }

    public void P0(String str) {
        this.f30730c = str;
    }

    public void R(float f6, float f10) {
        this.f30732e = f6;
        this.f30733f = f10;
    }

    public void R0(String str) {
        this.f30729b = str;
    }

    public void S0(boolean z5) {
        this.f30735h = z5;
    }

    public void V0(float f6) {
        this.n = f6;
    }

    public void c0(boolean z5) {
        this.f30734g = z5;
    }

    public void f(float f6) {
        this.m = f6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 2, this.f30728a, i10);
        f.P0(parcel, 3, this.f30729b, false);
        f.P0(parcel, 4, this.f30730c, false);
        C4151b c4151b = this.f30731d;
        f.J0(parcel, 5, c4151b == null ? null : c4151b.f51365a.asBinder());
        float f6 = this.f30732e;
        f.U0(parcel, 6, 4);
        parcel.writeFloat(f6);
        float f10 = this.f30733f;
        f.U0(parcel, 7, 4);
        parcel.writeFloat(f10);
        boolean z5 = this.f30734g;
        f.U0(parcel, 8, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f30735h;
        f.U0(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z10 = this.f30736i;
        f.U0(parcel, 10, 4);
        parcel.writeInt(z10 ? 1 : 0);
        float f11 = this.f30737j;
        f.U0(parcel, 11, 4);
        parcel.writeFloat(f11);
        float f12 = this.f30738k;
        f.U0(parcel, 12, 4);
        parcel.writeFloat(f12);
        float f13 = this.f30739l;
        f.U0(parcel, 13, 4);
        parcel.writeFloat(f13);
        float f14 = this.m;
        f.U0(parcel, 14, 4);
        parcel.writeFloat(f14);
        float f15 = this.n;
        f.U0(parcel, 15, 4);
        parcel.writeFloat(f15);
        int i11 = this.f30740o;
        f.U0(parcel, 17, 4);
        parcel.writeInt(i11);
        f.J0(parcel, 18, ObjectWrapper.wrap(this.f30741p).asBinder());
        int i12 = this.f30742q;
        f.U0(parcel, 19, 4);
        parcel.writeInt(i12);
        f.P0(parcel, 20, this.f30743r, false);
        f.W0(V0, parcel);
    }

    public void x0(boolean z5) {
        this.f30736i = z5;
    }
}
