package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.storage.w0;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w0 extends b {

    /* renamed from: f, reason: collision with root package name */
    public static final v0 f25297f = new v0();

    /* renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f25298b;

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f25299c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f25300d;

    /* renamed from: e, reason: collision with root package name */
    public com.braze.models.outgoing.h f25301e;

    public w0(Context context, String str, String str2) {
        Intrinsics.d(context, "context");
        this.f25298b = new BrazeConfigurationProvider(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.device_cache.v3" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
        this.f25299c = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.braze.storage.device_cache.metadata" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        Intrinsics.c(sharedPreferences2, "getSharedPreferences(...)");
        this.f25300d = sharedPreferences2;
    }

    public static final String a(boolean z5, boolean z6) {
        return "Exporting the full device due to either: shouldShouldFullDeviceOnNextExport: " + z5 + ", shouldReportPushPermissionsAsGranted: " + z6;
    }

    public static final String d() {
        return "Caught exception confirming and unlocking device cache.";
    }

    public static final String f() {
        return "Sending full device on next export but keeping cache intact.";
    }

    public static final String h() {
        return "Caught exception confirming and unlocking JSON objects.";
    }

    public static final String i() {
        return "Failed to generate diff between the cached and live device. Returning the live device.";
    }

    public static final String j() {
        return "Remote Notification Enabled changed to true. Updating user subscription.";
    }

    public final void e() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.n(9), 6, (Object) null);
        this.f25300d.edit().putBoolean("sfone", true).apply();
    }

    @Override // com.braze.storage.b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.h c() {
        JSONObject a2;
        String str = "{}";
        JSONObject jSONObject = new JSONObject();
        com.braze.models.outgoing.h hVar = this.f25301e;
        JSONObject jsonKey = hVar != null ? hVar.getJsonKey() : new JSONObject();
        try {
            String string = this.f25299c.getString("cached_device", "{}");
            if (string != null) {
                str = string;
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.l(10), 4, (Object) null);
        }
        v0 v0Var = f25297f;
        SharedPreferences sharedPreferences = this.f25300d;
        int i10 = Build.VERSION.SDK_INT;
        final boolean a10 = v0Var.a(jSONObject, jsonKey, sharedPreferences.getInt("ldov", i10), i10);
        final boolean z5 = this.f25300d.getBoolean("sfone", false);
        if (z5 || a10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: b6.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return w0.a(z5, a10);
                }
            }, 7, (Object) null);
            a2 = v0Var.a(new JSONObject(), jsonKey);
        } else {
            a2 = v0Var.a(jSONObject, jsonKey);
        }
        if (a2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.l(11), 7, (Object) null);
            return this.f25301e;
        }
        BrazeConfigurationProvider configurationProvider = this.f25298b;
        Intrinsics.d(configurationProvider, "configurationProvider");
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str8 = null;
        Boolean bool3 = null;
        for (DeviceKey deviceKey : DeviceKey.getEntries()) {
            String key = deviceKey.getKey();
            switch (com.braze.models.outgoing.f.f24860a[deviceKey.ordinal()]) {
                case 1:
                    str7 = JsonUtils.getOptionalString(a2, key);
                    break;
                case 2:
                    str3 = JsonUtils.getOptionalString(a2, key);
                    break;
                case 3:
                    str2 = JsonUtils.getOptionalString(a2, key);
                    break;
                case 4:
                    str6 = JsonUtils.getOptionalString(a2, key);
                    break;
                case 5:
                    String optionalString = JsonUtils.getOptionalString(a2, key);
                    if (optionalString != null && !StringsKt.G1(optionalString)) {
                        str4 = optionalString;
                        break;
                    }
                    break;
                case 6:
                    str5 = JsonUtils.getOptionalString(a2, key);
                    break;
                case 7:
                    if (a2.has(key)) {
                        bool = Boolean.valueOf(a2.optBoolean(key, true));
                    }
                    Unit unit = Unit.INSTANCE;
                    break;
                case 8:
                    if (a2.has(key)) {
                        bool2 = Boolean.valueOf(a2.optBoolean(key, false));
                    }
                    Unit unit2 = Unit.INSTANCE;
                    break;
                case 9:
                    str8 = JsonUtils.getOptionalString(a2, key);
                    break;
                case 10:
                    if (a2.has(key)) {
                        bool3 = Boolean.valueOf(a2.optBoolean(key));
                    }
                    Unit unit3 = Unit.INSTANCE;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        com.braze.models.outgoing.h hVar2 = new com.braze.models.outgoing.h(configurationProvider, str2, str3, str4, str5, str6, str7, bool, bool2, str8, bool3);
        if (a10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.l(12), 6, (Object) null);
            hVar2.f24872l = true;
        }
        return hVar2;
    }

    @Override // com.braze.storage.b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(com.braze.models.outgoing.h outboundObject, boolean z5) {
        String str = "{}";
        Intrinsics.d(outboundObject, "outboundObject");
        if (z5) {
            try {
                String string = this.f25299c.getString("cached_device", "{}");
                if (string != null) {
                    str = string;
                }
                this.f25299c.edit().putString("cached_device", JsonUtils.mergeJsonObjects(new JSONObject(str), outboundObject.getJsonKey()).toString()).apply();
                this.f25300d.edit().putBoolean("sfone", false).putInt("ldov", Build.VERSION.SDK_INT).apply();
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.l(9), 4, (Object) null);
            }
        }
    }
}
