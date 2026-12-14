package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import xc.C5196a;
import za.f;

/* loaded from: classes3.dex */
public final class TimeInterval extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TimeInterval> CREATOR = new C5196a(6);

    /* renamed from: a, reason: collision with root package name */
    public long f31066a;

    /* renamed from: b, reason: collision with root package name */
    public long f31067b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        long j10 = this.f31066a;
        f.U0(parcel, 2, 8);
        parcel.writeLong(j10);
        long j11 = this.f31067b;
        f.U0(parcel, 3, 8);
        parcel.writeLong(j11);
        f.W0(V0, parcel);
    }
}
