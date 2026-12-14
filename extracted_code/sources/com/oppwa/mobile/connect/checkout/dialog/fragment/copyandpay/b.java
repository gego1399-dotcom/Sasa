package com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay;

import Rj.InterfaceC0848d;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
class b implements i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f39152a;

    /* renamed from: b, reason: collision with root package name */
    private final Bundle f39153b;

    public b(Context context, Bundle bundle) {
        this.f39152a = context;
        this.f39153b = bundle;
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
        return new CopyAndPayViewModel(this.f39152a, this.f39153b);
    }
}
