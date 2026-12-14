package com.oppwa.mobile.connect.provider;

import Rj.InterfaceC0848d;
import android.content.Context;
import androidx.lifecycle.G;
import androidx.lifecycle.J;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
public class ThreeDSWebFragmentViewModel extends f0 {

    /* renamed from: a, reason: collision with root package name */
    private final J f39837a;

    /* renamed from: b, reason: collision with root package name */
    private final e f39838b;

    /* renamed from: c, reason: collision with root package name */
    private final e f39839c;

    /* loaded from: classes.dex */
    public static class Factory implements i0 {

        /* renamed from: a, reason: collision with root package name */
        private final Context f39840a;

        /* renamed from: b, reason: collision with root package name */
        private final String f39841b;

        /* renamed from: c, reason: collision with root package name */
        private final String f39842c;

        public Factory(Context context, String str, String str2) {
            this.f39840a = context;
            this.f39841b = str;
            this.f39842c = str2;
        }

        @Override // androidx.lifecycle.i0
        public /* bridge */ /* synthetic */ f0 create(InterfaceC0848d interfaceC0848d, AbstractC4845c abstractC4845c) {
            return super.create(interfaceC0848d, abstractC4845c);
        }

        @Override // androidx.lifecycle.i0
        public /* bridge */ /* synthetic */ f0 create(Class cls, AbstractC4845c abstractC4845c) {
            return super.create(cls, abstractC4845c);
        }

        @Override // androidx.lifecycle.i0
        public <T extends f0> T create(Class<T> cls) {
            return new ThreeDSWebFragmentViewModel(this.f39840a, this.f39841b, this.f39842c);
        }
    }

    public ThreeDSWebFragmentViewModel(Context context, String str, String str2) {
        J j10 = new J();
        this.f39837a = j10;
        this.f39838b = new e(context, str, null);
        this.f39839c = new e(context, str2, new AsyncPaymentWebViewClient(j10));
    }

    public e getMethodDataWebViewLiveData() {
        return this.f39838b;
    }

    public e getRedirectWebViewLiveData() {
        return this.f39839c;
    }

    public G getResultLiveData() {
        return this.f39837a;
    }
}
