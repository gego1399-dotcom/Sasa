package com.deliveryhero.adtechsdk.infrastructure.logging;

import Rh.C;
import Wf.a;
import com.deliveryhero.adtechsdk.BuildConfig;
import com.deliveryhero.adtechsdk.infrastructure.extension.StringExtensionsKt;
import io.sentry.SentryEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b0\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/logging/OmidLoggerAdapter;", "LWf/a;", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "sdkLogger", "<init>", "(Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;)V", "", "Lkotlin/Pair;", "", "resolveLogMessageAndExtras", "(Ljava/lang/String;)Lkotlin/Pair;", "message", "", "d", "(Ljava/lang/String;)V", "i", "w", "Ljava/lang/Exception;", "Lkotlin/Exception;", SentryEvent.JsonKeys.EXCEPTION, "e", "(Ljava/lang/String;Ljava/lang/Exception;)V", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "baseExtras", "Ljava/util/Map;", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OmidLoggerAdapter implements a {
    private static final String EVENT_TYPE_KEY = "type";
    private static final String FALSE_POSITIVE_ERROR = "OMID Service Script is not running within a window.";
    private static final String OPERATION_NAME_KEY = "operation_name";
    private static final String SDK_VERSION_KEY = "sdk_version";
    private static final String TAG = "OMSDK: ";
    private final Map<String, String> baseExtras;
    private final AdtechSDKLogger sdkLogger;

    public OmidLoggerAdapter(AdtechSDKLogger sdkLogger) {
        Intrinsics.d(sdkLogger, "sdkLogger");
        this.sdkLogger = sdkLogger;
        this.baseExtras = z.m(new Pair("sdk_version", BuildConfig.SDK_VERSION));
    }

    private final Pair<String, Map<String, String>> resolveLogMessageAndExtras(String str) {
        Map<String, String> jsonStringMapOrNull = StringExtensionsKt.toJsonStringMapOrNull(str);
        if (jsonStringMapOrNull == null) {
            return new Pair<>(C.p(TAG, str), this.baseExtras);
        }
        String str2 = jsonStringMapOrNull.get(OPERATION_NAME_KEY);
        if (str2 == null && (str2 = jsonStringMapOrNull.get("type")) == null) {
            str2 = C.p(TAG, str);
        }
        return new Pair<>(str2, y.t(this.baseExtras, jsonStringMapOrNull));
    }

    @Override // Wf.a
    public void d(String message) {
        Intrinsics.d(message, "message");
        Pair<String, Map<String, String>> resolveLogMessageAndExtras = resolveLogMessageAndExtras(message);
        this.sdkLogger.debug((String) resolveLogMessageAndExtras.f50799a, (Map) resolveLogMessageAndExtras.f50800b);
    }

    @Override // Wf.a
    public void e(String message, Exception exception) {
        Intrinsics.d(message, "message");
        Pair<String, Map<String, String>> resolveLogMessageAndExtras = resolveLogMessageAndExtras(message);
        String str = (String) resolveLogMessageAndExtras.f50799a;
        Map<String, String> map = (Map) resolveLogMessageAndExtras.f50800b;
        if (Intrinsics.areEqual(message, FALSE_POSITIVE_ERROR)) {
            this.sdkLogger.debug(str, map);
            return;
        }
        AdtechSDKLogger adtechSDKLogger = this.sdkLogger;
        if (exception == null) {
            exception = new Exception(message);
        }
        adtechSDKLogger.error(str, exception, map);
    }

    @Override // Wf.a
    public void i(String message) {
        Intrinsics.d(message, "message");
        Pair<String, Map<String, String>> resolveLogMessageAndExtras = resolveLogMessageAndExtras(message);
        this.sdkLogger.info((String) resolveLogMessageAndExtras.f50799a, (Map) resolveLogMessageAndExtras.f50800b);
    }

    @Override // Wf.a
    public void w(String message) {
        Intrinsics.d(message, "message");
        i(message);
    }
}
