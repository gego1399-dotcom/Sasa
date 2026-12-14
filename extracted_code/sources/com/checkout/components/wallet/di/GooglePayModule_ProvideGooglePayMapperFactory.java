package com.checkout.components.wallet.di;

import Ig.M;
import com.checkout.components.wallet.common.GooglePayMapper;
import kotlin.jvm.internal.Intrinsics;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class GooglePayModule_ProvideGooglePayMapperFactory implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    private final GooglePayModule f26523a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC4725d f26524b;

    public GooglePayModule_ProvideGooglePayMapperFactory(GooglePayModule googlePayModule, InterfaceC4725d interfaceC4725d) {
        this.f26523a = googlePayModule;
        this.f26524b = interfaceC4725d;
    }

    public static GooglePayModule_ProvideGooglePayMapperFactory create(GooglePayModule googlePayModule, InterfaceC4725d interfaceC4725d) {
        return new GooglePayModule_ProvideGooglePayMapperFactory(googlePayModule, interfaceC4725d);
    }

    public static GooglePayMapper provideGooglePayMapper(GooglePayModule googlePayModule, M moshi) {
        googlePayModule.getClass();
        Intrinsics.d(moshi, "moshi");
        return new GooglePayMapper(moshi);
    }

    @Override // wj.InterfaceC5121a
    public final GooglePayMapper get() {
        return provideGooglePayMapper(this.f26523a, (M) this.f26524b.get());
    }
}
