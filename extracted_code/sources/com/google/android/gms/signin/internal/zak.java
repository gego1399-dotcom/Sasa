package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zaaa;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new x1(9);

    /* renamed from: a, reason: collision with root package name */
    public final int f30908a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectionResult f30909b;

    /* renamed from: c, reason: collision with root package name */
    public final zaaa f30910c;

    public zak(int i10, ConnectionResult connectionResult, zaaa zaaaVar) {
        this.f30908a = i10;
        this.f30909b = connectionResult;
        this.f30910c = zaaaVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f30908a);
        f.O0(parcel, 2, this.f30909b, i10);
        f.O0(parcel, 3, this.f30910c, i10);
        f.W0(V0, parcel);
    }
}
