package com.checkout.components.wallet.common;

import Ig.M;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class GooglePayMapper_Factory implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC4725d f26472a;

    public GooglePayMapper_Factory(InterfaceC4725d interfaceC4725d) {
        this.f26472a = interfaceC4725d;
    }

    public static GooglePayMapper_Factory create(InterfaceC4725d interfaceC4725d) {
        return new GooglePayMapper_Factory(interfaceC4725d);
    }

    public static GooglePayMapper newInstance(M m) {
        return new GooglePayMapper(m);
    }

    @Override // wj.InterfaceC5121a
    public final GooglePayMapper get() {
        return new GooglePayMapper((M) this.f26472a.get());
    }
}
