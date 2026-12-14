package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class FullWallet extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new x1(21);

    /* renamed from: a, reason: collision with root package name */
    public String f30937a;

    /* renamed from: b, reason: collision with root package name */
    public String f30938b;

    /* renamed from: c, reason: collision with root package name */
    public zzaj f30939c;

    /* renamed from: d, reason: collision with root package name */
    public String f30940d;

    /* renamed from: e, reason: collision with root package name */
    public zza f30941e;

    /* renamed from: f, reason: collision with root package name */
    public zza f30942f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f30943g;

    /* renamed from: h, reason: collision with root package name */
    public UserAddress f30944h;

    /* renamed from: i, reason: collision with root package name */
    public UserAddress f30945i;

    /* renamed from: j, reason: collision with root package name */
    public InstrumentInfo[] f30946j;

    /* renamed from: k, reason: collision with root package name */
    public PaymentMethodToken f30947k;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f30937a, false);
        f.P0(parcel, 3, this.f30938b, false);
        f.O0(parcel, 4, this.f30939c, i10);
        f.P0(parcel, 5, this.f30940d, false);
        f.O0(parcel, 6, this.f30941e, i10);
        f.O0(parcel, 7, this.f30942f, i10);
        f.Q0(parcel, 8, this.f30943g, false);
        f.O0(parcel, 9, this.f30944h, i10);
        f.O0(parcel, 10, this.f30945i, i10);
        f.S0(parcel, 11, this.f30946j, i10);
        f.O0(parcel, 12, this.f30947k, i10);
        f.W0(V0, parcel);
    }
}
