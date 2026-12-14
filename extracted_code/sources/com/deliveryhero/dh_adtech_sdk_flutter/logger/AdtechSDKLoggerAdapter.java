package com.deliveryhero.dh_adtech_sdk_flutter.logger;

import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKLoggerApi;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dl.G;
import dl.J;
import dl.W;
import il.o;
import java.util.Map;
import kl.C4061e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/logger/AdtechSDKLoggerAdapter;", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "Ldl/G;", "coroutineScope", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKLoggerApi;", "adTechSDKLoggerApi", "<init>", "(Ldl/G;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKLoggerApi;)V", "", "message", "", "extras", "", "debug", "(Ljava/lang/String;Ljava/util/Map;)V", "", UiComponentContainer.RESULT_ERROR, "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "info", "Ldl/G;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKLoggerApi;", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdtechSDKLoggerAdapter implements AdtechSDKLogger {
    private final AdtechSDKLoggerApi adTechSDKLoggerApi;
    private final G coroutineScope;

    public AdtechSDKLoggerAdapter(G coroutineScope, AdtechSDKLoggerApi adTechSDKLoggerApi) {
        Intrinsics.d(coroutineScope, "coroutineScope");
        Intrinsics.d(adTechSDKLoggerApi, "adTechSDKLoggerApi");
        this.coroutineScope = coroutineScope;
        this.adTechSDKLoggerApi = adTechSDKLoggerApi;
    }

    @Override // com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger
    public void debug(String message, Map<String, String> extras) {
        Intrinsics.d(message, "message");
        Intrinsics.d(extras, "extras");
        G g8 = this.coroutineScope;
        C4061e c4061e = W.f42970a;
        J.x(g8, o.f47249a, null, new AdtechSDKLoggerAdapter$debug$1(this, message, extras, null), 2);
    }

    @Override // com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger
    public void error(String message, Throwable error, Map<String, String> extras) {
        Intrinsics.d(message, "message");
        Intrinsics.d(error, "error");
        Intrinsics.d(extras, "extras");
        G g8 = this.coroutineScope;
        C4061e c4061e = W.f42970a;
        J.x(g8, o.f47249a, null, new AdtechSDKLoggerAdapter$error$1(this, message, error, extras, null), 2);
    }

    @Override // com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger
    public void info(String message, Map<String, String> extras) {
        Intrinsics.d(message, "message");
        Intrinsics.d(extras, "extras");
        G g8 = this.coroutineScope;
        C4061e c4061e = W.f42970a;
        J.x(g8, o.f47249a, null, new AdtechSDKLoggerAdapter$info$1(this, message, extras, null), 2);
    }
}
