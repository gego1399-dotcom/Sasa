package com.checkout.components.wallet.di;

import com.checkout.components.wallet.data.repository.GooglePayRepositoryImpl;
import rh.InterfaceC4723b;

/* loaded from: classes3.dex */
public final class GooglePayModule_ProvideGooglePayRepositoryImplFactory implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    private final GooglePayModule f26525a;

    public GooglePayModule_ProvideGooglePayRepositoryImplFactory(GooglePayModule googlePayModule) {
        this.f26525a = googlePayModule;
    }

    public static GooglePayModule_ProvideGooglePayRepositoryImplFactory create(GooglePayModule googlePayModule) {
        return new GooglePayModule_ProvideGooglePayRepositoryImplFactory(googlePayModule);
    }

    public static GooglePayRepositoryImpl provideGooglePayRepositoryImpl(GooglePayModule googlePayModule) {
        googlePayModule.getClass();
        return new GooglePayRepositoryImpl();
    }

    @Override // wj.InterfaceC5121a
    public final GooglePayRepositoryImpl get() {
        return provideGooglePayRepositoryImpl(this.f26525a);
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        return provideGooglePayRepositoryImpl(this.f26525a);
    }
}
