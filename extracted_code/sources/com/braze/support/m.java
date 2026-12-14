package com.braze.support;

import B5.C0180f;
import com.braze.models.FeatureFlag;
import com.braze.support.BrazeLogger;
import io.sentry.protocol.User;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f25344a = new m();

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize feature flag Json: " + jSONObject;
    }

    public final FeatureFlag a(JSONObject featureFlagObject) {
        Intrinsics.d(featureFlagObject, "featureFlagObject");
        try {
            String string = featureFlagObject.getString(User.JsonKeys.ID);
            Intrinsics.c(string, "getString(...)");
            boolean z5 = featureFlagObject.getBoolean("enabled");
            JSONObject optJSONObject = featureFlagObject.optJSONObject("properties");
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            return new FeatureFlag(string, z5, optJSONObject, JsonUtils.getOptionalString(featureFlagObject, "fts"));
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0180f(featureFlagObject, 11), 4, (Object) null);
            return null;
        }
    }
}
