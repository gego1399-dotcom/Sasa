package com.google.android.gms.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class zzau extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzau> CREATOR = new x1(17);

    /* renamed from: a, reason: collision with root package name */
    public String f31090a;

    /* renamed from: b, reason: collision with root package name */
    public Bundle f31091b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f31090a, false);
        f.F0(parcel, 3, this.f31091b, false);
        f.W0(V0, parcel);
    }
}
