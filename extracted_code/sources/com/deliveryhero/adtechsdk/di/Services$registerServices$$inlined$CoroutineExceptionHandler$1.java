package com.deliveryhero.adtechsdk.di;

import Aj.k;
import Rh.C;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import dl.C3027D;
import dl.InterfaceC3028E;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.collections.t;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/deliveryhero/adtechsdk/di/Services$registerServices$$inlined$CoroutineExceptionHandler$1", "LAj/a;", "Ldl/E;", "LAj/k;", "context", "", SentryEvent.JsonKeys.EXCEPTION, "", "handleException", "(LAj/k;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Services$registerServices$$inlined$CoroutineExceptionHandler$1 extends Aj.a implements InterfaceC3028E {
    final /* synthetic */ AdtechSDKLogger $logger$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Services$registerServices$$inlined$CoroutineExceptionHandler$1(C3027D c3027d, AdtechSDKLogger adtechSDKLogger) {
        super(c3027d);
        this.$logger$inlined = adtechSDKLogger;
    }

    @Override // dl.InterfaceC3028E
    public void handleException(k context, Throwable exception) {
        this.$logger$inlined.error(C.p("AdtechSDK Error: ", exception.getMessage()), exception, t.f50853a);
    }
}
