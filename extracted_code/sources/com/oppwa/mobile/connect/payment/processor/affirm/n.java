package com.oppwa.mobile.connect.payment.processor.affirm;

import com.affirm.android.model.Checkout;
import com.affirm.android.model.Shipping;
import com.oppwa.mobile.connect.payment.Customer;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class n implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39766a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f39767b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39768c;

    public /* synthetic */ n(a aVar, Object obj, int i10) {
        this.f39766a = i10;
        this.f39767b = aVar;
        this.f39768c = obj;
    }

    private final void a(Object obj) {
        this.f39767b.a((Shipping.Builder) this.f39768c, (Customer) obj);
    }

    private final void b(Object obj) {
        this.f39767b.a((Checkout.Builder) this.f39768c, (List) obj);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39766a) {
            case 0:
                a(obj);
                break;
            default:
                b(obj);
                break;
        }
    }
}
