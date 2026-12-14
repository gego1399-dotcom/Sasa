package com.google.android.gms.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.identity.intents.model.UserAddress;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class PaymentData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentData> CREATOR = new x1(10);

    /* renamed from: a, reason: collision with root package name */
    public String f30991a;

    /* renamed from: b, reason: collision with root package name */
    public CardInfo f30992b;

    /* renamed from: c, reason: collision with root package name */
    public UserAddress f30993c;

    /* renamed from: d, reason: collision with root package name */
    public PaymentMethodToken f30994d;

    /* renamed from: e, reason: collision with root package name */
    public String f30995e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f30996f;

    /* renamed from: g, reason: collision with root package name */
    public String f30997g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f30998h;

    public static PaymentData f(Intent intent) {
        return (PaymentData) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.android.gms.wallet.PaymentData", CREATOR);
    }

    public final String R() {
        return this.f30997g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f30991a, false);
        f.O0(parcel, 2, this.f30992b, i10);
        f.O0(parcel, 3, this.f30993c, i10);
        f.O0(parcel, 4, this.f30994d, i10);
        f.P0(parcel, 5, this.f30995e, false);
        f.F0(parcel, 6, this.f30996f, false);
        f.P0(parcel, 7, this.f30997g, false);
        f.F0(parcel, 8, this.f30998h, false);
        f.W0(V0, parcel);
    }
}
