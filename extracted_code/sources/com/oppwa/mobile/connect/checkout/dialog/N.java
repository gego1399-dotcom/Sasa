package com.oppwa.mobile.connect.checkout.dialog;

import java.util.Map;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class N implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39008a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f39009b;

    public /* synthetic */ N(String str, int i10) {
        this.f39008a = i10;
        this.f39009b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39008a) {
            case 0:
                ((BlikPaymentInfoViewModel) obj).a(this.f39009b);
                break;
            default:
                ((Map) obj).remove(this.f39009b);
                break;
        }
    }
}
