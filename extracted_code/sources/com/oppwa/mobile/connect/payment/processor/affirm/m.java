package com.oppwa.mobile.connect.payment.processor.affirm;

import com.affirm.android.model.Billing;
import com.affirm.android.model.Checkout;
import com.affirm.android.model.Item;
import com.affirm.android.model.Shipping;
import java.util.Map;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class m implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39764a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39765b;

    public /* synthetic */ m(int i10, Object obj) {
        this.f39764a = i10;
        this.f39765b = obj;
    }

    private final void a(Object obj) {
        ((Checkout.Builder) this.f39765b).setDiscounts((Map) obj);
    }

    private final void b(Object obj) {
        ((Item.Builder) this.f39765b).setQty((Integer) obj);
    }

    private final void c(Object obj) {
        a.a((Billing.Builder) this.f39765b, (String) obj);
    }

    private final void d(Object obj) {
        a.a((Shipping.Builder) this.f39765b, (String) obj);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39764a) {
            case 0:
                a(obj);
                break;
            case 1:
                b(obj);
                break;
            case 2:
                c(obj);
                break;
            default:
                d(obj);
                break;
        }
    }
}
