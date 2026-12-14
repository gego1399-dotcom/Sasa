package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class InstrumentInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<InstrumentInfo> CREATOR = new x1(22);

    /* renamed from: a, reason: collision with root package name */
    public String f30948a;

    /* renamed from: b, reason: collision with root package name */
    public String f30949b;

    /* renamed from: c, reason: collision with root package name */
    public int f30950c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f30948a, false);
        f.P0(parcel, 3, this.f30949b, false);
        int i11 = this.f30950c;
        int i12 = (i11 == 1 || i11 == 2 || i11 == 3) ? i11 : 0;
        f.U0(parcel, 4, 4);
        parcel.writeInt(i12);
        f.W0(V0, parcel);
    }
}
