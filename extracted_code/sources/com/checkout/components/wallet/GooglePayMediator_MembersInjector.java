package com.checkout.components.wallet;

import com.checkout.components.wallet.common.GooglePayMapper;
import com.checkout.components.wallet.data.repository.GooglePayRepositoryImpl;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class GooglePayMediator_MembersInjector implements qh.a {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC4725d f26454a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC4725d f26455b;

    public GooglePayMediator_MembersInjector(InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2) {
        this.f26454a = interfaceC4725d;
        this.f26455b = interfaceC4725d2;
    }

    public static qh.a create(InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2) {
        return new GooglePayMediator_MembersInjector(interfaceC4725d, interfaceC4725d2);
    }

    public static void injectMapper(GooglePayMediator googlePayMediator, GooglePayMapper googlePayMapper) {
        googlePayMediator.mapper = googlePayMapper;
    }

    public static void injectRepository(GooglePayMediator googlePayMediator, GooglePayRepositoryImpl googlePayRepositoryImpl) {
        googlePayMediator.repository = googlePayRepositoryImpl;
    }

    public final void injectMembers(GooglePayMediator googlePayMediator) {
        googlePayMediator.repository = (GooglePayRepositoryImpl) this.f26454a.get();
        googlePayMediator.mapper = (GooglePayMapper) this.f26455b.get();
    }
}
