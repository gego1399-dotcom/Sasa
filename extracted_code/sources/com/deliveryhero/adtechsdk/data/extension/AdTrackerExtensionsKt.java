package com.deliveryhero.adtechsdk.data.extension;

import Kf.k;
import android.text.TextUtils;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.infrastructure.extension.StringExtensionsKt;
import java.net.URL;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\n\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "trackerType", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "settings", "", "creativeUuid", "LKf/k;", "tryCreateVerificationScriptResource", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/lang/String;)LKf/k;", "getTagParametersWithLocalParameters", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/lang/String;)Ljava/lang/String;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdTrackerExtensionsKt {
    public static final String getTagParametersWithLocalParameters(AdTracker adTracker, InternalAdTrackerType trackerType, AdtechSDKSettings settings, String creativeUuid) {
        Intrinsics.d(adTracker, "<this>");
        Intrinsics.d(trackerType, "trackerType");
        Intrinsics.d(settings, "settings");
        Intrinsics.d(creativeUuid, "creativeUuid");
        if (!Intrinsics.areEqual(adTracker.getTagVendor(), "deliveryhero.com-omid")) {
            return adTracker.getTagParams();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tracker_type", trackerType.name());
        linkedHashMap.put("creative_uuid", creativeUuid);
        if (settings.isDebuggerEnabled()) {
            linkedHashMap.put("debugger_address", settings.getDebuggerAddress());
        }
        String tagParams = adTracker.getTagParams();
        if (tagParams != null) {
            return StringExtensionsKt.tryToAddJsonProperties(tagParams, linkedHashMap);
        }
        return null;
    }

    public static final k tryCreateVerificationScriptResource(AdTracker adTracker, InternalAdTrackerType trackerType, AdtechSDKSettings settings, String creativeUuid) {
        String tagVendor;
        Intrinsics.d(adTracker, "<this>");
        Intrinsics.d(trackerType, "trackerType");
        Intrinsics.d(settings, "settings");
        Intrinsics.d(creativeUuid, "creativeUuid");
        try {
            String tagParametersWithLocalParameters = getTagParametersWithLocalParameters(adTracker, trackerType, settings, creativeUuid);
            if (tagParametersWithLocalParameters != null && tagParametersWithLocalParameters.length() != 0 && (tagVendor = adTracker.getTagVendor()) != null && tagVendor.length() != 0) {
                String tagVendor2 = adTracker.getTagVendor();
                URL url = new URL(adTracker.getTag());
                if (TextUtils.isEmpty(tagVendor2)) {
                    throw new IllegalArgumentException("VendorKey is null or empty");
                }
                if (TextUtils.isEmpty(tagParametersWithLocalParameters)) {
                    throw new IllegalArgumentException("VerificationParameters is null or empty");
                }
                return new k(tagVendor2, url, tagParametersWithLocalParameters);
            }
            return new k(null, new URL(adTracker.getTag()), null);
        } catch (Exception unused) {
            return null;
        }
    }
}
