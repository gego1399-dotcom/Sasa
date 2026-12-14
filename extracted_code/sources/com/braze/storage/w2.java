package com.braze.storage;

import B5.C0180f;
import B5.C0182h;
import B5.P;
import B5.Y;
import Rh.C;
import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import com.shakebugs.shake.chat.ChatNotification;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w2 extends b {

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.managers.q0 f25302b;

    /* renamed from: c, reason: collision with root package name */
    public final e2 f25303c;

    /* renamed from: d, reason: collision with root package name */
    public final u0 f25304d;

    /* renamed from: e, reason: collision with root package name */
    public final SharedPreferences f25305e;

    /* renamed from: f, reason: collision with root package name */
    public final SharedPreferences f25306f;

    /* renamed from: g, reason: collision with root package name */
    public String f25307g;

    public w2(Context context, com.braze.managers.q0 pushRegistrationDataProvider, e2 sdkEnablementProvider, u0 delayedInitializationProvider, String str, String str2) {
        Intrinsics.d(context, "context");
        Intrinsics.d(pushRegistrationDataProvider, "pushRegistrationDataProvider");
        Intrinsics.d(sdkEnablementProvider, "sdkEnablementProvider");
        Intrinsics.d(delayedInitializationProvider, "delayedInitializationProvider");
        this.f25302b = pushRegistrationDataProvider;
        this.f25303c = sdkEnablementProvider;
        this.f25304d = delayedInitializationProvider;
        this.f25307g = str;
        String cacheFileSuffix = StringUtils.getCacheFileSuffix(context, str, str2);
        this.f25305e = context.getSharedPreferences("com.appboy.storage.user_cache.v3" + cacheFileSuffix, 0);
        this.f25306f = context.getSharedPreferences("com.braze.storage.user_cache.push_token_store" + cacheFileSuffix, 0);
    }

    public static final String d() {
        return "Could not create custom attributes json object from preferences";
    }

    public static final String e() {
        return "No push token available to add to attributes object.";
    }

    public static final String f() {
        return "Couldn't add push token to outbound json";
    }

    public static final String i() {
        return "Failed to add merged custom attributes back to user object.";
    }

    public static final String k() {
        return "Push token cache cleared via sendPushTokenOnNextExport.";
    }

    @Override // com.braze.storage.b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(com.braze.models.outgoing.l outboundObject, boolean z5) {
        w2 w2Var;
        Intrinsics.d(outboundObject, "outboundObject");
        JSONObject jSONObject = outboundObject.f24881a;
        if (z5) {
            if (jSONObject.has("push_token")) {
                this.f25306f.edit().putString("push_token", jSONObject.optString("push_token")).apply();
                return;
            }
            return;
        }
        JSONObject h6 = h();
        JSONObject plus = JsonUtils.plus(jSONObject, h6);
        plus.remove("push_token");
        JSONObject optJSONObject = h6.optJSONObject("custom");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("custom");
        try {
        } catch (JSONException e10) {
            w2Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) w2Var, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.l(17), 4, (Object) null);
        }
        if (optJSONObject != null && optJSONObject2 != null) {
            plus.put("custom", JsonUtils.plus(optJSONObject2, optJSONObject));
        } else {
            if (optJSONObject == null) {
                if (optJSONObject2 != null) {
                    plus.put("custom", optJSONObject2);
                }
                w2Var = this;
                w2Var.f25305e.edit().putString("user_cache_attributes_object", plus.toString()).apply();
            }
            plus.put("custom", optJSONObject);
        }
        w2Var = this;
        w2Var.f25305e.edit().putString("user_cache_attributes_object", plus.toString()).apply();
    }

    public final void b(JSONObject jSONObject) {
        JSONObject h6 = h();
        try {
            if (jSONObject == null) {
                h6.put("ab_install_attribution", JSONObject.NULL);
            } else {
                JSONObject optJSONObject = h6.optJSONObject("ab_install_attribution");
                if (optJSONObject != null) {
                    h6.put("ab_install_attribution", JsonUtils.plus(optJSONObject, jSONObject));
                } else {
                    h6.put("ab_install_attribution", jSONObject);
                }
            }
            c(h6);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0180f(jSONObject, 10), 4, (Object) null);
        }
    }

    public final JSONObject g() {
        JSONObject h6 = h();
        if (h6.has("custom")) {
            try {
                JSONObject jSONObject = h6.getJSONObject("custom");
                Intrinsics.c(jSONObject, "getJSONObject(...)");
                return jSONObject;
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.l(16), 4, (Object) null);
            }
        }
        return new JSONObject();
    }

    public final JSONObject h() {
        String string = this.f25305e.getString("user_cache_attributes_object", null);
        if (string == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0182h(string, 23), 4, (Object) null);
            return new JSONObject();
        }
    }

    public final synchronized void j() {
        try {
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.l(15), 6, (Object) null);
                this.f25306f.edit().clear().apply();
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // com.braze.storage.b
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.l c() {
        StringUtils.ifNonEmpty(this.f25307g, new C5.i(5, this));
        JSONObject h6 = h();
        a(h6);
        this.f25305e.edit().clear().apply();
        return new com.braze.models.outgoing.l(h6);
    }

    public static final String d(String str, Object obj) {
        return "Failed to write to user object json from prefs with key: [" + str + "] value: [" + obj + "]";
    }

    public final boolean c(JSONObject jSONObject) {
        if (!this.f25303c.a() && !this.f25304d.c()) {
            this.f25305e.edit().putString("user_cache_attributes_object", jSONObject.toString()).apply();
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Y(18, this), 6, (Object) null);
        return false;
    }

    public static final String b(String str, Object obj) {
        return "Could not write to custom attributes json object with key: [" + str + "] value: [" + obj + "]";
    }

    public final boolean c(String key, Object obj) {
        Object obj2;
        Intrinsics.d(key, "key");
        JSONObject h6 = h();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new P(5, key, obj), 4, (Object) null);
                return false;
            }
        } else {
            obj2 = obj;
        }
        h6.put(key, obj2);
        return c(h6);
    }

    public static final String a(String str) {
        return C.p("Failed to load user object json from prefs with json string: ", str);
    }

    public final void a(JSONObject outboundJson) {
        Intrinsics.d(outboundJson, "outboundJson");
        try {
            String b7 = ((com.braze.managers.z0) this.f25302b).b();
            if (b7 == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.l(13), 7, (Object) null);
            } else {
                if (Intrinsics.areEqual(b7, this.f25306f.getString("push_token", null))) {
                    return;
                }
                outboundJson.put("push_token", b7);
            }
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.l(14), 4, (Object) null);
        }
    }

    public static final Unit a(w2 w2Var, String it) {
        Intrinsics.d(it, "it");
        w2Var.c(ChatNotification.USER, it);
        return Unit.INSTANCE;
    }

    public static final String a(w2 w2Var) {
        return "SDK delayed initialization mode: " + w2Var.f25304d.c() + " and GDPR disabled mode: " + w2Var.f25303c.a() + ". Not writing to user cache.";
    }

    public static final String a(String str, JSONObject jSONObject) {
        return "Failed to write to user object json from prefs with key: [" + str + "] value: [" + jSONObject + "] ";
    }

    public final boolean a(String key, Object obj) {
        Object obj2;
        Intrinsics.d(key, "key");
        JSONObject g8 = g();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new P(6, key, obj), 4, (Object) null);
                return false;
            }
        } else {
            obj2 = obj;
        }
        g8.put(key, obj2);
        return c("custom", g8);
    }
}
