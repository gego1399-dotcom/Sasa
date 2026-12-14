package com.deliveryhero.dh_adtech_sdk_flutter;

import android.content.Context;
import com.deliveryhero.adtechsdk.AdtechSDK;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u0004\u0018\u00010\u0005¨\u0006\r"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/SDKFactory;", "", "<init>", "()V", "create", "Lcom/deliveryhero/adtechsdk/AdtechSDK;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "context", "Landroid/content/Context;", "shared", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SDKFactory {
    public final AdtechSDK create(AdtechSDKSettings settings, AdtechSDKLogger logger, Context context) {
        Intrinsics.d(settings, "settings");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(context, "context");
        return AdtechSDK.INSTANCE.init(context, settings, logger);
    }

    public final AdtechSDK shared() {
        return AdtechSDK.INSTANCE.getShared();
    }
}
