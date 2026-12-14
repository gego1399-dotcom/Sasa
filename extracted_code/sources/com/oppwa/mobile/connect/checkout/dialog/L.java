package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import com.oppwa.mobile.connect.provider.Transaction;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class L implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BlikPaymentInfoFragment f38995b;

    public /* synthetic */ L(BlikPaymentInfoFragment blikPaymentInfoFragment, int i10) {
        this.f38994a = i10;
        this.f38995b = blikPaymentInfoFragment;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Boolean b7;
        Boolean a2;
        Transaction c2;
        switch (this.f38994a) {
            case 0:
                b7 = this.f38995b.b((String) obj);
                return b7;
            case 1:
                a2 = this.f38995b.a((Boolean) obj);
                return a2;
            default:
                c2 = this.f38995b.c((Bundle) obj);
                return c2;
        }
    }
}
