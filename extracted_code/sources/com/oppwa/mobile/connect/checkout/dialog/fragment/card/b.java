package com.oppwa.mobile.connect.checkout.dialog.fragment.card;

import android.os.Bundle;
import androidx.fragment.app.p0;
import com.oppwa.mobile.connect.checkout.dialog.CardBrandSelectionLayout;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements p0, CardBrandSelectionLayout.Listener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardPaymentDetailsFragment f39138a;

    public /* synthetic */ b(CardPaymentDetailsFragment cardPaymentDetailsFragment) {
        this.f39138a = cardPaymentDetailsFragment;
    }

    @Override // androidx.fragment.app.p0
    public void g(Bundle bundle, String str) {
        this.f39138a.a(str, bundle);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.CardBrandSelectionLayout.Listener
    public void onCardBrandSelected(String str) {
        this.f39138a.b(str);
    }
}
