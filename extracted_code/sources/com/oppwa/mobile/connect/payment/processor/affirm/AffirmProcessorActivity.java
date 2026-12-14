package com.oppwa.mobile.connect.payment.processor.affirm;

import Em.X;
import Rj.InterfaceC0848d;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.K;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import com.affirm.android.Affirm;
import com.affirm.android.model.Checkout;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.processor.BaseProcessorActivity;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
public class AffirmProcessorActivity extends BaseProcessorActivity {
    public static final String ERROR_EXTRA_KEY = "com.oppwa.mobile.connect.payment.processor.affirm.error";
    public static final int RESULT_CODE_ERROR = 1003;
    public static final String TRANSACTION_EXTRA_KEY = "com.oppwa.mobile.connect.payment.processor.affirm.transaction";

    /* renamed from: a, reason: collision with root package name */
    AffirmViewModel f39742a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException c() {
        return new IllegalStateException("Affirm view model is null.");
    }

    private AffirmViewModel d() {
        return (AffirmViewModel) Optional.ofNullable(this.f39742a).orElseThrow(new b(0));
    }

    public void a(Transaction transaction) {
        a(-1, transaction);
    }

    public boolean b() {
        if (LibraryHelper.isAffirmAvailable) {
            return true;
        }
        a(PaymentError.getAffirmError("Affirm dependency is required to use Affirm."));
        return false;
    }

    @Override // androidx.fragment.app.N, e.n, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        d().handleAffirmCheckoutResult(i10, i11, intent);
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (b()) {
            m0 store = getViewModelStore();
            i0 factory = getDefaultViewModelProviderFactory();
            AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
            Intrinsics.d(store, "store");
            Intrinsics.d(factory, "factory");
            Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
            X x10 = new X(store, factory, defaultCreationExtras);
            InterfaceC0848d D10 = A2.k.D(AffirmViewModel.class);
            String u = D10.u();
            if (u == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f39742a = (AffirmViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        }
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        d().getAffirmCheckoutLiveData().observe(this, new K() { // from class: com.oppwa.mobile.connect.payment.processor.affirm.c
            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                AffirmProcessorActivity.this.a((Checkout) obj);
            }
        });
        final int i10 = 0;
        d().getPaymentErrorLiveData().observe(this, new K(this) { // from class: com.oppwa.mobile.connect.payment.processor.affirm.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AffirmProcessorActivity f39758b;

            {
                this.f39758b = this;
            }

            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                switch (i10) {
                    case 0:
                        this.f39758b.a((PaymentError) obj);
                        break;
                    default:
                        this.f39758b.a((Transaction) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        d().getTransactionResultLiveData().observe(this, new K(this) { // from class: com.oppwa.mobile.connect.payment.processor.affirm.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AffirmProcessorActivity f39758b;

            {
                this.f39758b = this;
            }

            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                switch (i11) {
                    case 0:
                        this.f39758b.a((PaymentError) obj);
                        break;
                    default:
                        this.f39758b.a((Transaction) obj);
                        break;
                }
            }
        });
        try {
            d().init(this);
        } catch (PaymentException e10) {
            Logger.error(e10);
            a(e10.getError());
        }
    }

    public void a(PaymentError paymentError) {
        a(1003, a(), paymentError);
    }

    public void a(Checkout checkout) {
        if (d().isAffirmCheckoutStarted()) {
            return;
        }
        try {
            Affirm.startCheckout(this, checkout, d().isVcnEnabled());
            d().setAffirmCheckoutStarted(true);
        } catch (PaymentException e10) {
            Logger.error(e10);
            a(e10.getError());
        }
    }

    @Override // com.oppwa.mobile.connect.payment.processor.BaseProcessorActivity
    public Intent a(Transaction transaction, PaymentError paymentError) {
        Intent intent = new Intent();
        intent.putExtra(TRANSACTION_EXTRA_KEY, transaction);
        intent.putExtra(ERROR_EXTRA_KEY, paymentError);
        return intent;
    }

    private Transaction a() {
        return (Transaction) Optional.ofNullable(this.f39742a).map(new h(3)).orElse(null);
    }
}
