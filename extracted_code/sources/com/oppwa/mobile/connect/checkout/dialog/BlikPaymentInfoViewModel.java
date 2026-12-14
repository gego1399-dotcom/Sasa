package com.oppwa.mobile.connect.checkout.dialog;

import Rj.InterfaceC0848d;
import android.content.Context;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
class BlikPaymentInfoViewModel extends androidx.lifecycle.f0 {

    /* renamed from: a, reason: collision with root package name */
    private WebViewInlineLiveData f38846a;

    /* loaded from: classes.dex */
    public static class Factory implements androidx.lifecycle.i0 {

        /* renamed from: a, reason: collision with root package name */
        private final Context f38847a;

        public Factory(Context context) {
            this.f38847a = context;
        }

        @Override // androidx.lifecycle.i0
        public /* bridge */ /* synthetic */ androidx.lifecycle.f0 create(InterfaceC0848d interfaceC0848d, AbstractC4845c abstractC4845c) {
            return super.create(interfaceC0848d, abstractC4845c);
        }

        @Override // androidx.lifecycle.i0
        public /* bridge */ /* synthetic */ androidx.lifecycle.f0 create(Class cls, AbstractC4845c abstractC4845c) {
            return super.create(cls, abstractC4845c);
        }

        @Override // androidx.lifecycle.i0
        public <T extends androidx.lifecycle.f0> T create(Class<T> cls) {
            return new BlikPaymentInfoViewModel(this.f38847a);
        }
    }

    public BlikPaymentInfoViewModel(Context context) {
        this.f38846a = new WebViewInlineLiveData(context);
    }

    public WebViewInlineLiveData a() {
        return this.f38846a;
    }

    public void a(String str) {
        this.f38846a.loadUrl(str);
    }
}
