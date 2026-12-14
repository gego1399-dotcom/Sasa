package com.braze.communication;

import A.B;
import C5.o;
import Rh.C;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final b f24353a;

    public e(b httpConnector) {
        Intrinsics.d(httpConnector, "httpConnector");
        this.f24353a = httpConnector;
    }

    public static final String b() {
        return "Exception while logging result: ";
    }

    public final d a(com.braze.requests.util.d requestTarget, HashMap requestHeaders, JSONObject payload) {
        Intrinsics.d(requestTarget, "requestTarget");
        Intrinsics.d(requestHeaders, "requestHeaders");
        Intrinsics.d(payload, "payload");
        Lazy lazy = LazyKt.lazy(new D5.b(requestTarget, requestHeaders, payload, 0));
        a(requestTarget, requestHeaders, lazy, payload);
        long currentTimeMillis = System.currentTimeMillis();
        d a2 = this.f24353a.a(requestTarget, requestHeaders, payload);
        a(lazy, requestTarget, a2.f24314b, a2.f24315c, System.currentTimeMillis() - currentTimeMillis);
        return a2;
    }

    public static final String a(com.braze.requests.util.d dVar, Map map, JSONObject jSONObject) {
        Object[] objArr = {dVar, map, jSONObject};
        String str = p.f25347a;
        long j10 = 1;
        for (int i10 = 0; i10 < 3; i10++) {
            j10 *= objArr[i10].hashCode();
        }
        String hexString = Long.toHexString(j10);
        Intrinsics.c(hexString, "toHexString(...)");
        return hexString;
    }

    public final void a(final com.braze.requests.util.d dVar, final HashMap hashMap, final Lazy lazy, final JSONObject jSONObject) {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, dVar.f25107d, new Function0() { // from class: D5.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.braze.communication.e.a(Lazy.this, dVar, this, hashMap, jSONObject);
                }
            }, 3, (Object) null);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new o(5), 4, (Object) null);
        }
    }

    public static final String a(Lazy lazy, com.braze.requests.util.d dVar, e eVar, Map map, JSONObject jSONObject) {
        String p10;
        Object value = lazy.getValue();
        eVar.getClass();
        String a2 = a(map);
        if (jSONObject == null) {
            p10 = "";
        } else {
            p10 = C.p("and JSON :\n", JsonUtils.getPrettyPrintedString(jSONObject));
        }
        return l.Z0("\n                |Making request with id => \"" + value + "\"\n                |to url: " + dVar + "\n                \n                |with headers:\n                " + a2 + "\n                |\n                |" + p10 + "\n                ");
    }

    public static final String a() {
        return "Exception while logging request: ";
    }

    public final void a(final Lazy lazy, final com.braze.requests.util.d dVar, final Map map, final JSONObject jSONObject, final long j10) {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: D5.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.braze.communication.e.a(Lazy.this, dVar, j10, this, map, jSONObject);
                }
            }, 7, (Object) null);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new o(6), 4, (Object) null);
        }
    }

    public static final String a(Lazy lazy, com.braze.requests.util.d dVar, long j10, e eVar, Map map, JSONObject jSONObject) {
        Object value = lazy.getValue();
        eVar.getClass();
        return l.Z0("\n                |Made request with id => \"" + value + "\"\n                |to url: " + dVar + "\n                |took: " + j10 + "ms\n                \n                |with response headers:\n                " + a(map) + "\n                |\n                |and response JSON:\n                |" + JsonUtils.getPrettyPrintedString(jSONObject) + "\n                ");
    }

    public static String a(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(B.o("|\"", (String) entry.getKey(), "\" => \"", (String) entry.getValue(), "\""));
        }
        return CollectionsKt.T(arrayList, "\n", null, null, null, 62);
    }
}
