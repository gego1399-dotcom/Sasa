package com.google.android.gms.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class PaymentDataRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentDataRequest> CREATOR = new x1(11);

    /* renamed from: a, reason: collision with root package name */
    public boolean f30999a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f31000b;

    /* renamed from: c, reason: collision with root package name */
    public CardRequirements f31001c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f31002d;

    /* renamed from: e, reason: collision with root package name */
    public ShippingAddressRequirements f31003e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f31004f;

    /* renamed from: g, reason: collision with root package name */
    public PaymentMethodTokenizationParameters f31005g;

    /* renamed from: h, reason: collision with root package name */
    public TransactionInfo f31006h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f31007i = true;

    /* renamed from: j, reason: collision with root package name */
    public String f31008j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f31009k;

    /* renamed from: l, reason: collision with root package name */
    public Bundle f31010l;

    private PaymentDataRequest() {
    }

    public static PaymentDataRequest f(String str) {
        PaymentDataRequest paymentDataRequest = new PaymentDataRequest();
        String str2 = (String) Preconditions.checkNotNull(str, "paymentDataRequestJson cannot be null!");
        paymentDataRequest.f31008j = str2;
        if (str2 == null && paymentDataRequest.f31009k == null) {
            Preconditions.checkNotNull(paymentDataRequest.f31004f, "Allowed payment methods must be set! You can set it through addAllowedPaymentMethod() or addAllowedPaymentMethods() in the PaymentDataRequest Builder.");
            Preconditions.checkNotNull(paymentDataRequest.f31001c, "Card requirements must be set!");
            if (paymentDataRequest.f31005g != null) {
                Preconditions.checkNotNull(paymentDataRequest.f31006h, "Transaction info must be set if paymentMethodTokenizationParameters is set!");
            }
        }
        return paymentDataRequest;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        boolean z5 = this.f30999a;
        f.U0(parcel, 1, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f31000b;
        f.U0(parcel, 2, 4);
        parcel.writeInt(z6 ? 1 : 0);
        f.O0(parcel, 3, this.f31001c, i10);
        boolean z10 = this.f31002d;
        f.U0(parcel, 4, 4);
        parcel.writeInt(z10 ? 1 : 0);
        f.O0(parcel, 5, this.f31003e, i10);
        f.L0(parcel, 6, this.f31004f);
        f.O0(parcel, 7, this.f31005g, i10);
        f.O0(parcel, 8, this.f31006h, i10);
        boolean z11 = this.f31007i;
        f.U0(parcel, 9, 4);
        parcel.writeInt(z11 ? 1 : 0);
        f.P0(parcel, 10, this.f31008j, false);
        f.F0(parcel, 11, this.f31010l, false);
        f.G0(parcel, 12, this.f31009k, false);
        f.W0(V0, parcel);
    }
}
