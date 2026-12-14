package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import ec.q;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new C3546a(13);

    /* renamed from: a, reason: collision with root package name */
    public q f30787a;

    /* renamed from: c, reason: collision with root package name */
    public float f30789c;

    /* renamed from: b, reason: collision with root package name */
    public boolean f30788b = true;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30790d = true;

    /* renamed from: e, reason: collision with root package name */
    public float f30791e = BitmapDescriptorFactory.HUE_RED;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        q qVar = this.f30787a;
        f.J0(parcel, 2, qVar == null ? null : qVar.asBinder());
        boolean z5 = this.f30788b;
        f.U0(parcel, 3, 4);
        parcel.writeInt(z5 ? 1 : 0);
        float f6 = this.f30789c;
        f.U0(parcel, 4, 4);
        parcel.writeFloat(f6);
        boolean z6 = this.f30790d;
        f.U0(parcel, 5, 4);
        parcel.writeInt(z6 ? 1 : 0);
        float f10 = this.f30791e;
        f.U0(parcel, 6, 4);
        parcel.writeFloat(f10);
        f.W0(V0, parcel);
    }
}
