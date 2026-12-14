package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import com.oppwa.mobile.connect.checkout.dialog.CardBrandSelectionLayout;
import com.oppwa.mobile.connect.core.nfc.model.CardDetails;
import i.InterfaceC3614a;

/* loaded from: classes4.dex */
public final /* synthetic */ class T implements androidx.fragment.app.p0, CardBrandSelectionLayout.Listener, InterfaceC3614a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardPaymentInfoFragment f39054a;

    public /* synthetic */ T(CardPaymentInfoFragment cardPaymentInfoFragment) {
        this.f39054a = cardPaymentInfoFragment;
    }

    @Override // i.InterfaceC3614a
    public void a(Object obj) {
        this.f39054a.a((CardDetails) obj);
    }

    @Override // androidx.fragment.app.p0
    public void g(Bundle bundle, String str) {
        this.f39054a.a(str, bundle);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.CardBrandSelectionLayout.Listener
    public void onCardBrandSelected(String str) {
        this.f39054a.c(str);
    }
}
