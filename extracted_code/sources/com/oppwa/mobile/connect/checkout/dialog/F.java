package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import com.oppwa.mobile.connect.checkout.meta.SamsungPayConfig;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.samsung.android.sdk.samsungpay.v2.payment.CardInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.CustomSheet;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class F implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38901a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38902b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38903c;

    public /* synthetic */ F(int i10, Object obj, Object obj2) {
        this.f38901a = i10;
        this.f38902b = obj;
        this.f38903c = obj2;
    }

    private final void a(Object obj) {
        ((SamsungPayConfig.CardInfoUpdateListener) obj).onCardInfoUpdated((CardInfo) this.f38902b, (CustomSheet) this.f38903c);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f38901a) {
            case 0:
                ((BaseActivity) this.f38902b).a((Bundle) this.f38903c, (String) obj);
                break;
            case 1:
                ((BaseActivity) this.f38902b).a((Bundle) this.f38903c, obj);
                break;
            case 2:
                ((BaseActivity) this.f38902b).a((Bundle) this.f38903c, (PaymentParams) obj);
                break;
            default:
                a(obj);
                break;
        }
    }
}
