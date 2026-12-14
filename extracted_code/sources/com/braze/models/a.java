package com.braze.models;

import B5.C0180f;
import com.braze.support.BrazeLogger;
import io.sentry.protocol.User;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a {
    public static final String b() {
        return "Received null inner banner object. Not parsing.";
    }

    public final Banner a(JSONObject jSONObject) {
        if (jSONObject == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new N5.a(0), 6, (Object) null);
            return null;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("banner");
            if (optJSONObject == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new N5.a(1), 6, (Object) null);
                return null;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("properties");
            if (optJSONObject2 == null) {
                optJSONObject2 = new JSONObject();
            }
            String string = optJSONObject.getString(User.JsonKeys.ID);
            Intrinsics.c(string, "getString(...)");
            String string2 = optJSONObject.getString("placement_id");
            Intrinsics.c(string2, "getString(...)");
            String string3 = optJSONObject.getString("html");
            Intrinsics.c(string3, "getString(...)");
            return new Banner(string, string2, string3, optJSONObject.getBoolean("is_control"), optJSONObject.getLong("expires_at"), optJSONObject.getBoolean("is_test_send"), optJSONObject2);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0180f(jSONObject, 4), 4, (Object) null);
            return null;
        }
    }

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize banner Json: " + jSONObject;
    }

    public static final String a() {
        return "Received null banner object. Not parsing.";
    }
}
