package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.exception.PaymentError;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class B implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38788a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f38789b;

    public /* synthetic */ B(BaseActivity baseActivity, int i10) {
        this.f38788a = i10;
        this.f38789b = baseActivity;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f38788a) {
            case 0:
                this.f38789b.a((PaymentError) obj);
                break;
            default:
                this.f38789b.a((PaymentMethod) obj);
                break;
        }
    }
}
