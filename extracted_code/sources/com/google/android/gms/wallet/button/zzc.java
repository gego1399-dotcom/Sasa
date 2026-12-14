package com.google.android.gms.wallet.button;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new x1(29);

    /* renamed from: a, reason: collision with root package name */
    public String f31024a;

    /* renamed from: b, reason: collision with root package name */
    public int f31025b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31026c;

    /* renamed from: d, reason: collision with root package name */
    public String f31027d;

    /* renamed from: e, reason: collision with root package name */
    public String f31028e;

    /* renamed from: f, reason: collision with root package name */
    public String f31029f;

    /* renamed from: g, reason: collision with root package name */
    public String f31030g;

    /* renamed from: h, reason: collision with root package name */
    public String f31031h;

    /* renamed from: i, reason: collision with root package name */
    public String f31032i;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f31024a, false);
        int i11 = this.f31025b;
        f.U0(parcel, 2, 4);
        parcel.writeInt(i11);
        boolean z5 = this.f31026c;
        f.U0(parcel, 3, 4);
        parcel.writeInt(z5 ? 1 : 0);
        f.P0(parcel, 4, this.f31027d, false);
        f.P0(parcel, 5, this.f31028e, false);
        f.P0(parcel, 6, this.f31029f, false);
        f.P0(parcel, 7, this.f31030g, false);
        f.P0(parcel, 8, this.f31031h, false);
        f.P0(parcel, 9, this.f31032i, false);
        f.W0(V0, parcel);
    }
}
