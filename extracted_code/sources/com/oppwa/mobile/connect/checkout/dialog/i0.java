package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.checkout.dialog.C2712w;
import com.oppwa.mobile.connect.checkout.dialog.GroupedCardsAdapter;
import com.oppwa.mobile.connect.checkout.dialog.a0;
import com.oppwa.mobile.connect.payment.token.Token;

/* loaded from: classes4.dex */
public final /* synthetic */ class i0 implements C2712w.a, GroupedCardsAdapter.b, a0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39185a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PaymentMethodSelectionFragment f39186b;

    public /* synthetic */ i0(PaymentMethodSelectionFragment paymentMethodSelectionFragment, int i10) {
        this.f39185a = i10;
        this.f39186b = paymentMethodSelectionFragment;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.a0.b
    public void a(Token token) {
        this.f39186b.a(token);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.C2712w.a, com.oppwa.mobile.connect.checkout.dialog.GroupedCardsAdapter.b
    public void a(String str) {
        switch (this.f39185a) {
            case 0:
                this.f39186b.a(str);
                break;
            default:
                this.f39186b.b(str);
                break;
        }
    }
}
