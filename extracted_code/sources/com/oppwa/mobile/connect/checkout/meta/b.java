package com.oppwa.mobile.connect.checkout.meta;

import java.util.HashMap;
import java.util.function.Supplier;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39364a;

    public /* synthetic */ b(int i10) {
        this.f39364a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        IllegalArgumentException a2;
        IllegalArgumentException b7;
        IllegalArgumentException c2;
        IllegalStateException a10;
        IllegalStateException b8;
        IllegalStateException c4;
        IllegalStateException d7;
        IllegalStateException e10;
        IllegalStateException f6;
        switch (this.f39364a) {
            case 0:
                a2 = AfterpayPacificConfig.a();
                return a2;
            case 1:
                b7 = AfterpayPacificConfig.b();
                return b7;
            case 2:
                c2 = AfterpayPacificConfig.c();
                return c2;
            case 3:
                a10 = CheckoutSettings.a();
                return a10;
            case 4:
                b8 = CheckoutSettings.b();
                return b8;
            case 5:
                c4 = CheckoutSettings.c();
                return c4;
            case 6:
                d7 = CheckoutSettings.d();
                return d7;
            case 7:
                return new HashMap();
            case 8:
                e10 = CheckoutSettings.e();
                return e10;
            default:
                f6 = CheckoutSettings.f();
                return f6;
        }
    }
}
