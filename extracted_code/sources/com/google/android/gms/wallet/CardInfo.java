package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class CardInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CardInfo> CREATOR = new x1(19);

    /* renamed from: a, reason: collision with root package name */
    public String f30928a;

    /* renamed from: b, reason: collision with root package name */
    public String f30929b;

    /* renamed from: c, reason: collision with root package name */
    public String f30930c;

    /* renamed from: d, reason: collision with root package name */
    public int f30931d;

    /* renamed from: e, reason: collision with root package name */
    public UserAddress f30932e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f30928a, false);
        f.P0(parcel, 2, this.f30929b, false);
        f.P0(parcel, 3, this.f30930c, false);
        int i11 = this.f30931d;
        f.U0(parcel, 4, 4);
        parcel.writeInt(i11);
        f.O0(parcel, 5, this.f30932e, i10);
        f.W0(V0, parcel);
    }
}
