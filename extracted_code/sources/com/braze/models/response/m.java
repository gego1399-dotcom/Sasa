package com.braze.models.response;

import A.B;
import M5.s;
import Rh.C;
import al.w;
import androidx.room.I;
import com.braze.managers.d1;
import com.braze.managers.h1;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: A, reason: collision with root package name */
    public Long f24925A;

    /* renamed from: B, reason: collision with root package name */
    public long f24926B;

    /* renamed from: C, reason: collision with root package name */
    public long f24927C;

    /* renamed from: D, reason: collision with root package name */
    public long f24928D;

    /* renamed from: E, reason: collision with root package name */
    public Map f24929E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f24930F;

    /* renamed from: G, reason: collision with root package name */
    public int f24931G;

    /* renamed from: a, reason: collision with root package name */
    public long f24932a;

    /* renamed from: b, reason: collision with root package name */
    public Set f24933b;

    /* renamed from: c, reason: collision with root package name */
    public Set f24934c;

    /* renamed from: d, reason: collision with root package name */
    public Set f24935d;

    /* renamed from: e, reason: collision with root package name */
    public int f24936e;

    /* renamed from: f, reason: collision with root package name */
    public int f24937f;

    /* renamed from: g, reason: collision with root package name */
    public int f24938g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f24939h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f24940i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f24941j;

    /* renamed from: k, reason: collision with root package name */
    public long f24942k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f24943l;
    public boolean m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f24944o;

    /* renamed from: p, reason: collision with root package name */
    public long f24945p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f24946q;

    /* renamed from: r, reason: collision with root package name */
    public int f24947r;

    /* renamed from: s, reason: collision with root package name */
    public int f24948s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f24949t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public int f24950v;

    /* renamed from: w, reason: collision with root package name */
    public int f24951w;

    /* renamed from: x, reason: collision with root package name */
    public int f24952x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f24953y;

    /* renamed from: z, reason: collision with root package name */
    public String f24954z;

    public m() {
        int i10 = k2.f25205f;
        int i11 = k2.f25206g;
        this.f24932a = 0L;
        this.f24933b = null;
        this.f24934c = null;
        this.f24935d = null;
        this.f24936e = -1;
        this.f24937f = -1;
        this.f24938g = -1;
        this.f24939h = false;
        this.f24940i = false;
        this.f24941j = false;
        this.f24942k = -1L;
        this.f24943l = false;
        this.m = false;
        this.n = -1;
        this.f24944o = false;
        this.f24945p = 86400L;
        this.f24946q = true;
        this.f24947r = 30;
        this.f24948s = 30;
        this.f24949t = false;
        this.u = -1L;
        this.f24950v = i10;
        this.f24951w = i11;
        this.f24952x = 3;
        this.f24953y = false;
        this.f24954z = null;
        this.f24925A = null;
        this.f24926B = 0L;
        this.f24927C = 0L;
        this.f24928D = 0L;
        this.f24929E = null;
        this.f24930F = false;
        this.f24931G = 0;
    }

    public static final String g() {
        return "Caught error parsing global rate limit config.";
    }

    public static final String k(JSONObject jSONObject) {
        return "sdkDebuggerObject contains invalid values. Disabling SDK debugging. " + jSONObject;
    }

    public final void a(JSONObject jSONObject) {
        int i10;
        JSONObject optJSONObject = jSONObject.optJSONObject("banners");
        if (optJSONObject != null) {
            try {
                this.f24930F = optJSONObject.getBoolean("enabled");
                i10 = optJSONObject.getInt("max_placements");
                this.f24931G = i10;
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(28), 4, (Object) null);
            }
            if (!this.f24930F || i10 > 0) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new U5.c(this, 0), 7, (Object) null);
            this.f24930F = false;
            this.f24931G = 0;
        }
    }

    public final void b(JSONObject jSONObject) {
        m mVar;
        boolean z5;
        JSONObject optJSONObject = jSONObject.optJSONObject("content_cards");
        if (optJSONObject != null) {
            try {
                z5 = optJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e10) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(26), 4, (Object) null);
                z5 = false;
            }
            mVar.f24941j = z5;
        }
    }

    public final void c(JSONObject jSONObject) {
        m mVar;
        boolean z5;
        JSONObject optJSONObject = jSONObject.optJSONObject("dust");
        if (optJSONObject != null) {
            try {
                z5 = optJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e10) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(27), 4, (Object) null);
                z5 = false;
            }
            mVar.f24949t = z5;
        }
    }

    public final void d(JSONObject jSONObject) {
        m mVar;
        boolean z5;
        JSONObject optJSONObject = jSONObject.optJSONObject("ephemeral_events");
        if (optJSONObject != null) {
            try {
                z5 = optJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e10) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(21), 4, (Object) null);
                z5 = false;
            }
            mVar.f24943l = z5;
        }
    }

    public final void e(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("feature_flags");
        if (optJSONObject != null) {
            try {
                this.m = optJSONObject.optBoolean("enabled");
                this.n = optJSONObject.getInt("refresh_rate_limit");
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(25), 4, (Object) null);
                this.m = false;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f24932a == mVar.f24932a && Intrinsics.areEqual(this.f24933b, mVar.f24933b) && Intrinsics.areEqual(this.f24934c, mVar.f24934c) && Intrinsics.areEqual(this.f24935d, mVar.f24935d) && this.f24936e == mVar.f24936e && this.f24937f == mVar.f24937f && this.f24938g == mVar.f24938g && this.f24939h == mVar.f24939h && this.f24940i == mVar.f24940i && this.f24941j == mVar.f24941j && this.f24942k == mVar.f24942k && this.f24943l == mVar.f24943l && this.m == mVar.m && this.n == mVar.n && this.f24944o == mVar.f24944o && this.f24945p == mVar.f24945p && this.f24946q == mVar.f24946q && this.f24947r == mVar.f24947r && this.f24948s == mVar.f24948s && this.f24949t == mVar.f24949t && this.u == mVar.u && this.f24950v == mVar.f24950v && this.f24951w == mVar.f24951w && this.f24952x == mVar.f24952x && this.f24953y == mVar.f24953y && Intrinsics.areEqual(this.f24954z, mVar.f24954z) && Intrinsics.areEqual(this.f24925A, mVar.f24925A) && this.f24926B == mVar.f24926B && this.f24927C == mVar.f24927C && this.f24928D == mVar.f24928D && Intrinsics.areEqual(this.f24929E, mVar.f24929E) && this.f24930F == mVar.f24930F && this.f24931G == mVar.f24931G;
    }

    public final void f(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("geofences");
        if (optJSONObject != null) {
            try {
                this.f24936e = optJSONObject.getInt("min_time_since_last_request");
                this.f24937f = optJSONObject.getInt("min_time_since_last_report");
                this.f24940i = optJSONObject.getBoolean("enabled");
                this.f24939h = true;
                this.f24938g = optJSONObject.optInt("max_num_to_register", 20);
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(24), 4, (Object) null);
                this.f24936e = -1;
                this.f24937f = -1;
                this.f24938g = -1;
                this.f24940i = false;
                this.f24939h = false;
            }
        }
    }

    public final void h(JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("global_request_rate_limit");
            if (optJSONObject != null) {
                if (!optJSONObject.getBoolean("enabled")) {
                    this.f24946q = false;
                    return;
                }
                int i10 = optJSONObject.getInt("refill_rate");
                int i11 = optJSONObject.getInt("capacity");
                if (i11 < 10) {
                    this.f24946q = false;
                } else {
                    if (i10 <= 0) {
                        return;
                    }
                    this.f24946q = true;
                    this.f24948s = i11;
                    this.f24947r = i10;
                    g(optJSONObject);
                }
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(29), 4, (Object) null);
            this.f24946q = false;
            this.f24929E = null;
        }
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.f24932a) * 31;
        Set set = this.f24933b;
        int hashCode2 = (hashCode + (set == null ? 0 : set.hashCode())) * 31;
        Set set2 = this.f24934c;
        int hashCode3 = (hashCode2 + (set2 == null ? 0 : set2.hashCode())) * 31;
        Set set3 = this.f24935d;
        int h6 = B.h(B.e(this.f24952x, B.e(this.f24951w, B.e(this.f24950v, B.f(B.h(B.e(this.f24948s, B.e(this.f24947r, B.h(B.f(B.h(B.e(this.n, B.h(B.h(B.f(B.h(B.h(B.h(B.e(this.f24938g, B.e(this.f24937f, B.e(this.f24936e, (hashCode3 + (set3 == null ? 0 : set3.hashCode())) * 31, 31), 31), 31), 31, this.f24939h), 31, this.f24940i), 31, this.f24941j), 31, this.f24942k), 31, this.f24943l), 31, this.m), 31), 31, this.f24944o), 31, this.f24945p), 31, this.f24946q), 31), 31), 31, this.f24949t), 31, this.u), 31), 31), 31), 31, this.f24953y);
        String str = this.f24954z;
        int hashCode4 = (h6 + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.f24925A;
        int f6 = B.f(B.f(B.f((hashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31, 31, this.f24926B), 31, this.f24927C), 31, this.f24928D);
        Map map = this.f24929E;
        return Integer.hashCode(this.f24931G) + B.h((f6 + (map != null ? map.hashCode() : 0)) * 31, 31, this.f24930F);
    }

    public final void i(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("push_max");
        if (optJSONObject != null) {
            try {
                this.f24944o = optJSONObject.optBoolean("enabled");
                this.f24945p = optJSONObject.optLong("redeliver_buffer", 86400L);
                this.u = optJSONObject.optLong("redeliver_dedupe_buffer", -1L);
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(23), 4, (Object) null);
                this.f24944o = false;
                this.f24945p = 0L;
                this.u = -1L;
            }
        }
    }

    public final void j(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("sdk_debugger");
        if (optJSONObject == null) {
            return;
        }
        try {
            d1 a2 = h1.f24662k.a(optJSONObject, false);
            if (a2.f24637a) {
                this.f24953y = true;
                this.f24954z = a2.f24639c;
                Long l10 = a2.f24638b;
                if (l10 != null) {
                    this.f24925A = Long.valueOf(l10.longValue());
                }
                this.f24926B = a2.f24640d;
                this.f24927C = a2.f24641e;
                this.f24928D = a2.f24642f;
            }
            String str = this.f24954z;
            if (str != null && !StringsKt.G1(str) && this.f24926B > 0 && this.f24927C > 0 && this.f24928D > 0) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new U5.b(optJSONObject, 2), 7, (Object) null);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(22), 4, (Object) null);
        }
        this.f24953y = false;
        this.f24954z = null;
        this.f24926B = 0L;
        this.f24927C = 0L;
        this.f24928D = 0L;
    }

    public final String toString() {
        long j10 = this.f24932a;
        Set set = this.f24933b;
        Set set2 = this.f24934c;
        Set set3 = this.f24935d;
        int i10 = this.f24936e;
        int i11 = this.f24937f;
        int i12 = this.f24938g;
        boolean z5 = this.f24939h;
        boolean z6 = this.f24940i;
        boolean z10 = this.f24941j;
        long j11 = this.f24942k;
        boolean z11 = this.f24943l;
        boolean z12 = this.m;
        int i13 = this.n;
        boolean z13 = this.f24944o;
        long j12 = this.f24945p;
        boolean z14 = this.f24946q;
        int i14 = this.f24947r;
        int i15 = this.f24948s;
        boolean z15 = this.f24949t;
        long j13 = this.u;
        int i16 = this.f24950v;
        int i17 = this.f24951w;
        int i18 = this.f24952x;
        boolean z16 = this.f24953y;
        String str = this.f24954z;
        Long l10 = this.f24925A;
        long j14 = this.f24926B;
        long j15 = this.f24927C;
        long j16 = this.f24928D;
        Map map = this.f24929E;
        boolean z17 = this.f24930F;
        int i19 = this.f24931G;
        StringBuilder sb2 = new StringBuilder("ServerConfig(configTime=");
        sb2.append(j10);
        sb2.append(", blocklistedEvents=");
        sb2.append(set);
        sb2.append(", blocklistedAttributes=");
        sb2.append(set2);
        sb2.append(", blocklistedPurchases=");
        sb2.append(set3);
        B.x(sb2, ", minTimeSinceLastRequest=", i10, ", minTimeSinceLastReport=", i11);
        sb2.append(", maxNumToRegister=");
        sb2.append(i12);
        sb2.append(", geofencesEnabledSet=");
        sb2.append(z5);
        sb2.append(", geofencesEnabled=");
        sb2.append(z6);
        sb2.append(", isContentCardsFeatureEnabled=");
        sb2.append(z10);
        B.y(sb2, ", messagingSessionTimeout=", j11, ", ephemeralEventsEnabled=");
        sb2.append(z11);
        sb2.append(", featureFlagsEnabled=");
        sb2.append(z12);
        sb2.append(", featureFlagsRefreshRateLimit=");
        sb2.append(i13);
        sb2.append(", pushMaxEnabled=");
        sb2.append(z13);
        sb2.append(", pushMaxRedeliverBuffer=");
        sb2.append(j12);
        sb2.append(", globalRequestRateLimitEnabled=");
        sb2.append(z14);
        B.x(sb2, ", globalRequestRateLimitBucketRefillRate=", i14, ", globalRequestRateLimitBucketCapacity=", i15);
        sb2.append(", isDustFeatureEnabled=");
        sb2.append(z15);
        sb2.append(", pushMaxRedeliverDedupeBuffer=");
        sb2.append(j13);
        sb2.append(", defaultBackoffMinSleepMs=");
        sb2.append(i16);
        B.x(sb2, ", defaultBackoffMaxSleepMs=", i17, ", defaultBackoffScaleFactor=", i18);
        sb2.append(", sdkDebuggerEnabled=");
        sb2.append(z16);
        sb2.append(", sdkDebuggerAuthCode=");
        sb2.append(str);
        sb2.append(", sdkDebuggerExpirationTime=");
        sb2.append(l10);
        sb2.append(", sdkDebuggerFlushIntervalBytes=");
        sb2.append(j14);
        B.y(sb2, ", sdkDebuggerFlushIntervalSeconds=", j15, ", sdkDebuggerMaxPayloadBytes=");
        sb2.append(j16);
        sb2.append(", globalRequestRateLimitOverrides=");
        sb2.append(map);
        sb2.append(", bannersEnabled=");
        sb2.append(z17);
        sb2.append(", maxBannerPlacements=");
        sb2.append(i19);
        sb2.append(")");
        return sb2.toString();
    }

    public final void g(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("endpoint_overrides");
        if (optJSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> keys = optJSONObject.keys();
            Intrinsics.c(keys, "keys(...)");
            while (keys.hasNext()) {
                String destinationSuffix = keys.next();
                com.braze.requests.l lVar = com.braze.requests.m.f25065b;
                Intrinsics.checkNotNull(destinationSuffix);
                lVar.getClass();
                Intrinsics.d(destinationSuffix, "destinationSuffix");
                com.braze.requests.m mVar = (com.braze.requests.m) com.braze.requests.m.f25066c.get(destinationSuffix);
                if (mVar != null) {
                    JSONObject jSONObject2 = optJSONObject.getJSONObject(destinationSuffix);
                    int i10 = jSONObject2.getInt("capacity");
                    int i11 = jSONObject2.getInt("refill_rate");
                    if (i10 > 0 && i11 > 0) {
                        linkedHashMap.put(mVar, new j(i10, i11));
                    }
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            this.f24929E = linkedHashMap;
        }
    }

    public static final String b() {
        return "Error getting required content cards fields. Using defaults.";
    }

    public static final String c() {
        return "Error getting required DUST enabled field. Using default of false.";
    }

    public static final String d() {
        return "Error getting required ephemeral events fields. Using defaults.";
    }

    public static final String e() {
        return "Error getting required feature flag fields. Disabling feature flags.";
    }

    public static final String a(m mVar) {
        return C.j(mVar.f24931G, "Banners enabled but maxBannerPlacement is ", ". Not enabling banners.");
    }

    public static final String i() {
        return "Error getting required SDK debugging fields. Disabling SDK debugging.";
    }

    public static final String f() {
        return "Error getting required geofence fields. Using defaults.";
    }

    public static final String h() {
        return "Error getting required push max fields. Disabling push max.";
    }

    public static final String a() {
        return "Error getting required banner configuration fields. Disabling banners.";
    }

    public static HashSet a(JSONObject jSONObject, String str) {
        Iterator wVar;
        HashSet hashSet = new HashSet();
        if (jSONObject.has(str)) {
            JSONArray optJSONArray = jSONObject.optJSONArray(str);
            if (optJSONArray == null) {
                wVar = CollectionsKt.emptyList().iterator();
            } else {
                wVar = new w(al.m.n2(al.m.e2(CollectionsKt.A(I.U1(0, optJSONArray.length())), new k(optJSONArray)), new l(optJSONArray)));
            }
            while (wVar.hasNext()) {
                hashSet.add((String) wVar.next());
            }
        }
        return hashSet;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(JSONObject configJson) {
        this();
        Intrinsics.d(configJson, "configJson");
        this.f24932a = configJson.optLong("time", 0L);
        this.f24942k = configJson.optLong("messaging_session_timeout", -1L);
        this.f24933b = a(configJson, "events_blacklist");
        this.f24934c = a(configJson, "attributes_blacklist");
        this.f24935d = a(configJson, "purchases_blacklist");
        b(configJson);
        f(configJson);
        d(configJson);
        e(configJson);
        i(configJson);
        h(configJson);
        c(configJson);
        JSONObject optJSONObject = configJson.optJSONObject("request_backoff");
        if (optJSONObject != null) {
            this.f24950v = optJSONObject.optInt("min_sleep_duration_ms", this.f24950v);
            this.f24951w = optJSONObject.optInt("max_sleep_duration_ms", this.f24951w);
            this.f24952x = optJSONObject.optInt("scale_factor", this.f24952x);
        }
        j(configJson);
        a(configJson);
    }
}
