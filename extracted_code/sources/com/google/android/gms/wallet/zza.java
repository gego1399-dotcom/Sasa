package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

@Deprecated
/* loaded from: classes3.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new x1(18);

    /* renamed from: a, reason: collision with root package name */
    public String f31075a;

    /* renamed from: b, reason: collision with root package name */
    public String f31076b;

    /* renamed from: c, reason: collision with root package name */
    public String f31077c;

    /* renamed from: d, reason: collision with root package name */
    public String f31078d;

    /* renamed from: e, reason: collision with root package name */
    public String f31079e;

    /* renamed from: f, reason: collision with root package name */
    public String f31080f;

    /* renamed from: g, reason: collision with root package name */
    public String f31081g;

    /* renamed from: h, reason: collision with root package name */
    public String f31082h;

    /* renamed from: i, reason: collision with root package name */
    public String f31083i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f31084j;

    /* renamed from: k, reason: collision with root package name */
    public String f31085k;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f31075a, false);
        f.P0(parcel, 3, this.f31076b, false);
        f.P0(parcel, 4, this.f31077c, false);
        f.P0(parcel, 5, this.f31078d, false);
        f.P0(parcel, 6, this.f31079e, false);
        f.P0(parcel, 7, this.f31080f, false);
        f.P0(parcel, 8, this.f31081g, false);
        f.P0(parcel, 9, this.f31082h, false);
        f.P0(parcel, 10, this.f31083i, false);
        boolean z5 = this.f31084j;
        f.U0(parcel, 11, 4);
        parcel.writeInt(z5 ? 1 : 0);
        f.P0(parcel, 12, this.f31085k, false);
        f.W0(V0, parcel);
    }
}
