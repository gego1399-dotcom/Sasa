package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import xc.C5196a;
import za.f;

/* loaded from: classes3.dex */
public final class LoyaltyPointsBalance extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LoyaltyPointsBalance> CREATOR = new C5196a(3);

    /* renamed from: a, reason: collision with root package name */
    public int f31058a;

    /* renamed from: b, reason: collision with root package name */
    public String f31059b;

    /* renamed from: c, reason: collision with root package name */
    public double f31060c;

    /* renamed from: d, reason: collision with root package name */
    public String f31061d;

    /* renamed from: e, reason: collision with root package name */
    public long f31062e;

    /* renamed from: f, reason: collision with root package name */
    public int f31063f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        int i11 = this.f31058a;
        f.U0(parcel, 2, 4);
        parcel.writeInt(i11);
        f.P0(parcel, 3, this.f31059b, false);
        double d7 = this.f31060c;
        f.U0(parcel, 4, 8);
        parcel.writeDouble(d7);
        f.P0(parcel, 5, this.f31061d, false);
        long j10 = this.f31062e;
        f.U0(parcel, 6, 8);
        parcel.writeLong(j10);
        int i12 = this.f31063f;
        f.U0(parcel, 7, 4);
        parcel.writeInt(i12);
        f.W0(V0, parcel);
    }
}
