package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class MaskedWallet extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new x1(25);

    /* renamed from: a, reason: collision with root package name */
    public String f30976a;

    /* renamed from: b, reason: collision with root package name */
    public String f30977b;

    /* renamed from: c, reason: collision with root package name */
    public String[] f30978c;

    /* renamed from: d, reason: collision with root package name */
    public String f30979d;

    /* renamed from: e, reason: collision with root package name */
    public zza f30980e;

    /* renamed from: f, reason: collision with root package name */
    public zza f30981f;

    /* renamed from: g, reason: collision with root package name */
    public LoyaltyWalletObject[] f30982g;

    /* renamed from: h, reason: collision with root package name */
    public OfferWalletObject[] f30983h;

    /* renamed from: i, reason: collision with root package name */
    public UserAddress f30984i;

    /* renamed from: j, reason: collision with root package name */
    public UserAddress f30985j;

    /* renamed from: k, reason: collision with root package name */
    public InstrumentInfo[] f30986k;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f30976a, false);
        f.P0(parcel, 3, this.f30977b, false);
        f.Q0(parcel, 4, this.f30978c, false);
        f.P0(parcel, 5, this.f30979d, false);
        f.O0(parcel, 6, this.f30980e, i10);
        f.O0(parcel, 7, this.f30981f, i10);
        f.S0(parcel, 8, this.f30982g, i10);
        f.S0(parcel, 9, this.f30983h, i10);
        f.O0(parcel, 10, this.f30984i, i10);
        f.O0(parcel, 11, this.f30985j, i10);
        f.S0(parcel, 12, this.f30986k, i10);
        f.W0(V0, parcel);
    }
}
