package com.oppwa.mobile.connect.checkout.dialog.fragment.card;

import android.os.Bundle;
import androidx.fragment.app.I;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39136a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f39137b;

    public /* synthetic */ a(Bundle bundle, int i10) {
        this.f39136a = i10;
        this.f39137b = bundle;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39136a) {
            case 0:
                CardPaymentDetailsFragment.a(this.f39137b, (I) obj);
                break;
            default:
                this.f39137b.putBoolean(PaymentDetailsUiComponentContainer.RESULT_TOKENIZED, true);
                break;
        }
    }
}
