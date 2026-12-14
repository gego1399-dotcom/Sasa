package com.checkout.components.wallet.di;

import Ig.M;
import rh.InterfaceC4723b;

/* loaded from: classes3.dex */
public final class GooglePayModule_ProvideMoshiFactory implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    private final GooglePayModule f26526a;

    public GooglePayModule_ProvideMoshiFactory(GooglePayModule googlePayModule) {
        this.f26526a = googlePayModule;
    }

    public static GooglePayModule_ProvideMoshiFactory create(GooglePayModule googlePayModule) {
        return new GooglePayModule_ProvideMoshiFactory(googlePayModule);
    }

    public static M provideMoshi(GooglePayModule googlePayModule) {
        M provideMoshi = googlePayModule.provideMoshi();
        if (provideMoshi != null) {
            return provideMoshi;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // wj.InterfaceC5121a
    public final M get() {
        M provideMoshi = this.f26526a.provideMoshi();
        if (provideMoshi != null) {
            return provideMoshi;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        M provideMoshi = this.f26526a.provideMoshi();
        if (provideMoshi != null) {
            return provideMoshi;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
