package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import A.B;
import Re.j;
import android.util.Log;
import io.sentry.SentryEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001a\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002\u001a\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"wrapResult", "", "", "result", "wrapError", SentryEvent.JsonKeys.EXCEPTION, "", "createConnectionError", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformApiError;", "channelName", "", "dh_adtech_sdk_flutter_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdPlayerPlatformApi_gKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AdPlayerPlatformApiError createConnectionError(String str) {
        return new AdPlayerPlatformApiError("channel-error", B.m("Unable to establish connection on channel: '", str, "'."), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> wrapError(Throwable th2) {
        if (th2 instanceof AdPlayerPlatformApiError) {
            AdPlayerPlatformApiError adPlayerPlatformApiError = (AdPlayerPlatformApiError) th2;
            return CollectionsKt.listOf(adPlayerPlatformApiError.getCode(), adPlayerPlatformApiError.getMessage(), adPlayerPlatformApiError.getDetails());
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> wrapResult(Object obj) {
        return o.h(obj);
    }
}
