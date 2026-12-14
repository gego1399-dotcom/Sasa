package com.oppwa.mobile.connect.checkout.dialog;

import android.graphics.Bitmap;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class M implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39000a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BlikPaymentInfoFragment f39001b;

    public /* synthetic */ M(BlikPaymentInfoFragment blikPaymentInfoFragment, int i10) {
        this.f39000a = i10;
        this.f39001b = blikPaymentInfoFragment;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39000a) {
            case 0:
                this.f39001b.a((String) obj);
                break;
            case 1:
                this.f39001b.c((String) obj);
                break;
            default:
                this.f39001b.a((Bitmap) obj);
                break;
        }
    }
}
