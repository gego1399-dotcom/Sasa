package com.google.android.gms.maps;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new C3546a(8);

    /* renamed from: a, reason: collision with root package name */
    public Boolean f30673a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f30674b;

    /* renamed from: d, reason: collision with root package name */
    public CameraPosition f30676d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f30677e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f30678f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f30679g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f30680h;

    /* renamed from: i, reason: collision with root package name */
    public Boolean f30681i;

    /* renamed from: j, reason: collision with root package name */
    public Boolean f30682j;

    /* renamed from: k, reason: collision with root package name */
    public Boolean f30683k;

    /* renamed from: l, reason: collision with root package name */
    public Boolean f30684l;
    public Boolean m;

    /* renamed from: q, reason: collision with root package name */
    public Boolean f30687q;

    /* renamed from: t, reason: collision with root package name */
    public int f30690t;

    /* renamed from: c, reason: collision with root package name */
    public int f30675c = -1;
    public Float n = null;

    /* renamed from: o, reason: collision with root package name */
    public Float f30685o = null;

    /* renamed from: p, reason: collision with root package name */
    public LatLngBounds f30686p = null;

    /* renamed from: r, reason: collision with root package name */
    public Integer f30688r = null;

    /* renamed from: s, reason: collision with root package name */
    public String f30689s = null;

    static {
        Color.argb(255, 236, 233, 225);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("MapType", Integer.valueOf(this.f30675c)).add("LiteMode", this.f30683k).add("Camera", this.f30676d).add("CompassEnabled", this.f30678f).add("ZoomControlsEnabled", this.f30677e).add("ScrollGesturesEnabled", this.f30679g).add("ZoomGesturesEnabled", this.f30680h).add("TiltGesturesEnabled", this.f30681i).add("RotateGesturesEnabled", this.f30682j).add("ScrollGesturesEnabledDuringRotateOrZoom", this.f30687q).add("MapToolbarEnabled", this.f30684l).add("AmbientEnabled", this.m).add("MinZoomPreference", this.n).add("MaxZoomPreference", this.f30685o).add("BackgroundColor", this.f30688r).add("LatLngBoundsForCameraTarget", this.f30686p).add("ZOrderOnTop", this.f30673a).add("UseViewLifecycleInFragment", this.f30674b).add("mapColorScheme", Integer.valueOf(this.f30690t)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        byte I10 = AbstractC2205j0.I(this.f30673a);
        f.U0(parcel, 2, 4);
        parcel.writeInt(I10);
        byte I11 = AbstractC2205j0.I(this.f30674b);
        f.U0(parcel, 3, 4);
        parcel.writeInt(I11);
        int i11 = this.f30675c;
        f.U0(parcel, 4, 4);
        parcel.writeInt(i11);
        f.O0(parcel, 5, this.f30676d, i10);
        byte I12 = AbstractC2205j0.I(this.f30677e);
        f.U0(parcel, 6, 4);
        parcel.writeInt(I12);
        byte I13 = AbstractC2205j0.I(this.f30678f);
        f.U0(parcel, 7, 4);
        parcel.writeInt(I13);
        byte I14 = AbstractC2205j0.I(this.f30679g);
        f.U0(parcel, 8, 4);
        parcel.writeInt(I14);
        byte I15 = AbstractC2205j0.I(this.f30680h);
        f.U0(parcel, 9, 4);
        parcel.writeInt(I15);
        byte I16 = AbstractC2205j0.I(this.f30681i);
        f.U0(parcel, 10, 4);
        parcel.writeInt(I16);
        byte I17 = AbstractC2205j0.I(this.f30682j);
        f.U0(parcel, 11, 4);
        parcel.writeInt(I17);
        byte I18 = AbstractC2205j0.I(this.f30683k);
        f.U0(parcel, 12, 4);
        parcel.writeInt(I18);
        byte I19 = AbstractC2205j0.I(this.f30684l);
        f.U0(parcel, 14, 4);
        parcel.writeInt(I19);
        byte I20 = AbstractC2205j0.I(this.m);
        f.U0(parcel, 15, 4);
        parcel.writeInt(I20);
        f.I0(parcel, 16, this.n);
        f.I0(parcel, 17, this.f30685o);
        f.O0(parcel, 18, this.f30686p, i10);
        byte I21 = AbstractC2205j0.I(this.f30687q);
        f.U0(parcel, 19, 4);
        parcel.writeInt(I21);
        Integer num = this.f30688r;
        if (num != null) {
            f.U0(parcel, 20, 4);
            parcel.writeInt(num.intValue());
        }
        f.P0(parcel, 21, this.f30689s, false);
        int i12 = this.f30690t;
        f.U0(parcel, 23, 4);
        parcel.writeInt(i12);
        f.W0(V0, parcel);
    }
}
