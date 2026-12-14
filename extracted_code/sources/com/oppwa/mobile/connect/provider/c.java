package com.oppwa.mobile.connect.provider;

import android.content.Context;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.utils.Logger;

/* loaded from: classes4.dex */
abstract class c implements IPaymentProvider {

    /* renamed from: a, reason: collision with root package name */
    protected Connect.ProviderMode f39853a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f39854b;

    public c(Context context, Connect.ProviderMode providerMode) {
        this.f39854b = context;
        this.f39853a = providerMode;
        Logger.setProviderMode(providerMode);
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public Context getContext() {
        return this.f39854b;
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public Connect.ProviderMode getProviderMode() {
        return this.f39853a;
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void setProviderMode(Connect.ProviderMode providerMode) {
        this.f39853a = providerMode;
        Logger.setProviderMode(providerMode);
    }
}
