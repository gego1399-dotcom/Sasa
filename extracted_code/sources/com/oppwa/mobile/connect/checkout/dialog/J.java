package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.ImagesRequest;

/* loaded from: classes4.dex */
public final /* synthetic */ class J implements androidx.lifecycle.K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseServiceActivity f38971b;

    public /* synthetic */ J(BaseServiceActivity baseServiceActivity, int i10) {
        this.f38970a = i10;
        this.f38971b = baseServiceActivity;
    }

    @Override // androidx.lifecycle.K
    public final void a(Object obj) {
        switch (this.f38970a) {
            case 0:
                this.f38971b.a((ImagesRequest) obj);
                break;
            case 1:
                this.f38971b.b((PaymentError) obj);
                break;
            case 2:
                this.f38971b.b((TransactionResult) obj);
                break;
            case 3:
                this.f38971b.a((TransactionResult) obj);
                break;
            case 4:
                this.f38971b.a((CheckoutInfo) obj);
                break;
            default:
                this.f38971b.a((BrandsValidation) obj);
                break;
        }
    }
}
