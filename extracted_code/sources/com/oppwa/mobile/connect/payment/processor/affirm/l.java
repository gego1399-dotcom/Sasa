package com.oppwa.mobile.connect.payment.processor.affirm;

import com.affirm.android.model.Shipping;
import com.oppwa.mobile.connect.payment.Customer;
import com.oppwa.mobile.connect.payment.ShippingAddress;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39762a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39763b;

    public /* synthetic */ l(int i10, Object obj) {
        this.f39762a = i10;
        this.f39763b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Shipping a2;
        String a10;
        String a11;
        switch (this.f39762a) {
            case 0:
                a2 = ((a) this.f39763b).a((ShippingAddress) obj);
                return a2;
            case 1:
                a10 = ((a) this.f39763b).a((Customer) obj);
                return a10;
            default:
                a11 = a.a((Customer) this.f39763b, (String) obj);
                return a11;
        }
    }
}
