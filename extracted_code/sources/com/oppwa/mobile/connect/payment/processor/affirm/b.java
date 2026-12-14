package com.oppwa.mobile.connect.payment.processor.affirm;

import com.oppwa.mobile.connect.exception.PaymentException;
import java.util.function.Supplier;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39755a;

    public /* synthetic */ b(int i10) {
        this.f39755a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        IllegalStateException c2;
        PaymentException e10;
        IllegalStateException h6;
        IllegalStateException g8;
        PaymentException f6;
        PaymentException c4;
        PaymentException d7;
        switch (this.f39755a) {
            case 0:
                c2 = AffirmProcessorActivity.c();
                return c2;
            case 1:
                e10 = AffirmViewModel.e();
                return e10;
            case 2:
                h6 = AffirmViewModel.h();
                return h6;
            case 3:
                g8 = AffirmViewModel.g();
                return g8;
            case 4:
                f6 = AffirmViewModel.f();
                return f6;
            case 5:
                c4 = AffirmViewModel.c();
                return c4;
            default:
                d7 = AffirmViewModel.d();
                return d7;
        }
    }
}
