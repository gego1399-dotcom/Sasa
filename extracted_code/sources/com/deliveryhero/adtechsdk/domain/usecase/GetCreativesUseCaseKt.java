package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"$\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"OPERATION_NAME", "", "traceAttributes", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "getTraceAttributes", "(Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;)Ljava/util/Map;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GetCreativesUseCaseKt {
    private static final String OPERATION_NAME = "Get Creatives";

    public static final Map<String, String> getTraceAttributes(AdtechSDKSettings adtechSDKSettings) {
        Intrinsics.d(adtechSDKSettings, "<this>");
        return y.q(new Pair("locale", adtechSDKSettings.getLocale()), new Pair("device_id", adtechSDKSettings.getDeviceId()), new Pair("global_entity_id", adtechSDKSettings.getGlobalEntityId()), new Pair("app_version_code", adtechSDKSettings.getAppVersionCode()));
    }
}
