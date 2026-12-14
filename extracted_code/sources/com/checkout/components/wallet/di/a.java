package com.checkout.components.wallet.di;

import com.checkout.components.wallet.GooglePayMediator;
import com.checkout.components.wallet.common.GooglePayMapper;
import com.checkout.components.wallet.data.repository.GooglePayRepositoryImpl;
import rh.C4722a;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class a implements GooglePayComponent {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4725d f26527a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f26528b;

    public a(GooglePayModule googlePayModule) {
        this.f26527a = C4722a.a(new GooglePayModule_ProvideGooglePayRepositoryImplFactory(googlePayModule));
        this.f26528b = C4722a.a(new GooglePayModule_ProvideGooglePayMapperFactory(googlePayModule, C4722a.a(new GooglePayModule_ProvideMoshiFactory(googlePayModule))));
    }

    @Override // com.checkout.components.wallet.di.GooglePayComponent
    public final GooglePayMapper getGooglePayMapper() {
        return (GooglePayMapper) this.f26528b.get();
    }

    @Override // com.checkout.components.wallet.di.GooglePayComponent
    public final GooglePayRepositoryImpl getGooglePayRepositoryImpl() {
        return (GooglePayRepositoryImpl) this.f26527a.get();
    }

    @Override // com.checkout.components.wallet.di.GooglePayComponent
    public final void inject(GooglePayMediator googlePayMediator) {
        googlePayMediator.repository = (GooglePayRepositoryImpl) this.f26527a.get();
        googlePayMediator.mapper = (GooglePayMapper) this.f26528b.get();
    }
}
