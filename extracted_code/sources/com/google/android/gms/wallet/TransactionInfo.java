package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class TransactionInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TransactionInfo> CREATOR = new x1(16);

    /* renamed from: a, reason: collision with root package name */
    public int f31016a;

    /* renamed from: b, reason: collision with root package name */
    public String f31017b;

    /* renamed from: c, reason: collision with root package name */
    public String f31018c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        int i11 = this.f31016a;
        f.U0(parcel, 1, 4);
        parcel.writeInt(i11);
        f.P0(parcel, 2, this.f31017b, false);
        f.P0(parcel, 3, this.f31018c, false);
        f.W0(V0, parcel);
    }
}
