package com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.lifecycle.G;
import androidx.lifecycle.J;

/* loaded from: classes4.dex */
class d extends G {

    /* renamed from: a, reason: collision with root package name */
    private final c f39164a;

    public d(Context context, Bundle bundle, J j10) {
        c cVar = new c(context, bundle, j10);
        this.f39164a = cVar;
        cVar.b();
    }

    @Override // androidx.lifecycle.G
    public void onActive() {
        super.onActive();
        postValue(this.f39164a);
    }

    @Override // androidx.lifecycle.G
    public void onInactive() {
        super.onInactive();
        if (this.f39164a.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f39164a.getParent()).removeView(this.f39164a);
        }
    }
}
