package com.braze.dispatch;

import A.B;
import B5.Y;
import C5.o;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.requests.n;
import com.braze.storage.b2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {
    public final void a(BrazeConfigurationProvider configurationProvider, b2 sdkAuthenticationCache, n brazeRequest, String deviceId) {
        Intrinsics.d(configurationProvider, "configurationProvider");
        Intrinsics.d(sdkAuthenticationCache, "sdkAuthenticationCache");
        Intrinsics.d(brazeRequest, "brazeRequest");
        Intrinsics.d(deviceId, "deviceId");
        com.braze.requests.b bVar = (com.braze.requests.b) brazeRequest;
        bVar.f24988e = deviceId;
        bVar.f24989f = configurationProvider.getBrazeApiKey().f24848a;
        bVar.f24990g = "40.1.1";
        bVar.f24987d = Long.valueOf(DateTimeUtils.nowInSeconds());
        if (!configurationProvider.isSdkAuthenticationEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new o(28), 6, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new Y(1, sdkAuthenticationCache), 6, (Object) null);
            bVar.f24992i = sdkAuthenticationCache.a();
        }
    }

    public static final String a(b2 b2Var) {
        return B.m("Adding SDK Auth token to request '", b2Var.a(), "'");
    }

    public static final String a() {
        return "SDK Auth is disabled, not adding signature to request";
    }
}
