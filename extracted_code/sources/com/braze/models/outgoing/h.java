package com.braze.models.outgoing;

import M5.s;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h implements IPutIntoJson, m {
    public static final g n = new g();

    /* renamed from: a, reason: collision with root package name */
    public final BrazeConfigurationProvider f24861a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24862b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24863c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24864d;

    /* renamed from: e, reason: collision with root package name */
    public final String f24865e;

    /* renamed from: f, reason: collision with root package name */
    public final String f24866f;

    /* renamed from: g, reason: collision with root package name */
    public final String f24867g;

    /* renamed from: h, reason: collision with root package name */
    public final Boolean f24868h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f24869i;

    /* renamed from: j, reason: collision with root package name */
    public final String f24870j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f24871k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f24872l;
    public boolean m;

    public h(BrazeConfigurationProvider configurationProvider, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, Boolean bool3) {
        Intrinsics.d(configurationProvider, "configurationProvider");
        this.f24861a = configurationProvider;
        this.f24862b = str;
        this.f24863c = str2;
        this.f24864d = str3;
        this.f24865e = str4;
        this.f24866f = str5;
        this.f24867g = str6;
        this.f24868h = bool;
        this.f24869i = bool2;
        this.f24870j = str7;
        this.f24871k = bool3;
        this.m = true;
    }

    public static final String c() {
        return "Caught exception creating device Json.";
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return getKey().length() == 0;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONObject getKey() {
        JSONObject jSONObject = new JSONObject();
        try {
            g gVar = n;
            gVar.a(this.f24861a, jSONObject, DeviceKey.ANDROID_VERSION, this.f24862b);
            gVar.a(this.f24861a, jSONObject, DeviceKey.CARRIER, this.f24863c);
            gVar.a(this.f24861a, jSONObject, DeviceKey.BRAND, this.f24864d);
            gVar.a(this.f24861a, jSONObject, DeviceKey.MODEL, this.f24865e);
            gVar.a(this.f24861a, jSONObject, DeviceKey.LOCALE, this.f24866f);
            if (this.m) {
                gVar.a(this.f24861a, jSONObject, DeviceKey.NOTIFICATIONS_ENABLED, this.f24868h);
            }
            gVar.a(this.f24861a, jSONObject, DeviceKey.IS_BACKGROUND_RESTRICTED, this.f24869i);
            gVar.a(this.f24861a, jSONObject, DeviceKey.GOOGLE_ADVERTISING_ID, this.f24870j);
            Boolean bool = this.f24871k;
            if (bool != null) {
                gVar.a(this.f24861a, jSONObject, DeviceKey.AD_TRACKING_ENABLED, bool);
            }
            String str = this.f24867g;
            if (str != null && !StringsKt.G1(str)) {
                gVar.a(this.f24861a, jSONObject, DeviceKey.TIMEZONE, this.f24867g);
            }
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(18), 4, (Object) null);
            return jSONObject;
        }
    }
}
