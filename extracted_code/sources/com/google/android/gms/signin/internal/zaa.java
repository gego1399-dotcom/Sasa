package com.google.android.gms.signin.internal;

import Fb.k;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class zaa extends AbstractSafeParcelable implements k {
    public static final Parcelable.Creator<zaa> CREATOR = new x1(6);

    /* renamed from: a, reason: collision with root package name */
    public final int f30901a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30902b;

    /* renamed from: c, reason: collision with root package name */
    public final Intent f30903c;

    public zaa(int i10, int i11, Intent intent) {
        this.f30901a = i10;
        this.f30902b = i11;
        this.f30903c = intent;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f30902b == 0 ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f30901a);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30902b);
        f.O0(parcel, 3, this.f30903c, i10);
        f.W0(V0, parcel);
    }
}
