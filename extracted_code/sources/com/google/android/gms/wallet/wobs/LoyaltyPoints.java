package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import xc.C5196a;
import za.f;

/* loaded from: classes3.dex */
public final class LoyaltyPoints extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LoyaltyPoints> CREATOR = new C5196a(4);

    /* renamed from: a, reason: collision with root package name */
    public String f31055a;

    /* renamed from: b, reason: collision with root package name */
    public LoyaltyPointsBalance f31056b;

    /* renamed from: c, reason: collision with root package name */
    public TimeInterval f31057c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f31055a, false);
        f.O0(parcel, 3, this.f31056b, i10);
        f.O0(parcel, 5, this.f31057c, i10);
        f.W0(V0, parcel);
    }
}
