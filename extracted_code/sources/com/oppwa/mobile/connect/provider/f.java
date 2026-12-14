package com.oppwa.mobile.connect.provider;

import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39856a;

    public /* synthetic */ f(int i10) {
        this.f39856a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Logger.LogLevel a2;
        switch (this.f39856a) {
            case 0:
                a2 = OppPaymentProvider.a((String) obj);
                return a2;
            case 1:
                return ((ThreeDSWorkflowListener) obj).onThreeDSConfigRequired();
            default:
                return Boolean.valueOf(((ThreeDSConfig) obj).isBrowserDataRequired());
        }
    }
}
