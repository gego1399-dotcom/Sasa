package za;

import Na.D;
import android.os.Bundle;
import android.util.Log;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nc.C4413s;
import org.json.JSONException;
import org.json.JSONObject;
import ya.A;

/* loaded from: classes.dex */
public final class e implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    public static final HashSet f59088f = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f59089a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f59090b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f59091c;

    /* renamed from: d, reason: collision with root package name */
    public final String f59092d;

    /* renamed from: e, reason: collision with root package name */
    public final String f59093e;

    public e(String contextName, String eventName, Double d7, Bundle bundle, boolean z5, boolean z6, UUID uuid) {
        String str;
        Intrinsics.d(contextName, "contextName");
        Intrinsics.d(eventName, "eventName");
        this.f59090b = z5;
        this.f59091c = z6;
        this.f59092d = eventName;
        C4413s.c(eventName);
        JSONObject jSONObject = new JSONObject();
        String str2 = (Ka.b.f9120a && Ka.b.f9122c.contains(eventName)) ? "_removed_" : eventName;
        jSONObject.put("_eventName", str2);
        jSONObject.put("_eventName_md5", C4413s.a(str2));
        jSONObject.put("_logTime", System.currentTimeMillis() / 1000);
        jSONObject.put("_ui", contextName);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            HashMap hashMap = new HashMap();
            for (String key : bundle.keySet()) {
                Intrinsics.c(key, "key");
                C4413s.c(key);
                Object obj = bundle.get(key);
                if (!(obj instanceof String) && !(obj instanceof Number)) {
                    throw new ya.i(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, key}, 2)));
                }
                hashMap.put(key, obj.toString());
            }
            if (Mj.a.f10349a && !hashMap.isEmpty()) {
                try {
                    List<String> G02 = CollectionsKt.G0(hashMap.keySet());
                    JSONObject jSONObject2 = new JSONObject();
                    for (String str3 : G02) {
                        Object obj2 = hashMap.get(str3);
                        if (obj2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        String str4 = (String) obj2;
                        if (Mj.a.T(str3) || Mj.a.T(str4)) {
                            hashMap.remove(str3);
                            if (!Mj.a.f10350b) {
                                str4 = "";
                            }
                            jSONObject2.put(str3, str4);
                        }
                    }
                    if (jSONObject2.length() != 0) {
                        String jSONObject3 = jSONObject2.toString();
                        Intrinsics.c(jSONObject3, "restrictiveParamJson.toString()");
                        hashMap.put("_onDeviceParams", jSONObject3);
                    }
                } catch (Exception unused) {
                }
            }
            if (Ka.b.f9120a) {
                HashMap hashMap2 = new HashMap();
                Iterator it = new ArrayList(hashMap.keySet()).iterator();
                while (it.hasNext()) {
                    String str5 = (String) it.next();
                    try {
                        Iterator it2 = new ArrayList(Ka.b.f9121b).iterator();
                        while (it2.hasNext()) {
                            Ka.a aVar = (Ka.a) it2.next();
                            if (aVar != null && Intrinsics.areEqual(eventName, aVar.a())) {
                                for (String str6 : ((HashMap) aVar.b()).keySet()) {
                                    if (Intrinsics.areEqual(str5, str6)) {
                                        str = (String) ((HashMap) aVar.b()).get(str6);
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (Exception e10) {
                        Log.w("Ka.b", "getMatchedRuleType failed", e10);
                    }
                    str = null;
                    if (str != null) {
                        hashMap2.put(str5, str);
                        hashMap.remove(str5);
                    }
                }
                if (!hashMap2.isEmpty()) {
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        for (Map.Entry entry : hashMap2.entrySet()) {
                            jSONObject4.put((String) entry.getKey(), (String) entry.getValue());
                        }
                        hashMap.put("_restrictedParams", jSONObject4.toString());
                    } catch (JSONException unused2) {
                    }
                }
            }
            if (Ea.b.f4156b) {
                ArrayList arrayList = new ArrayList(hashMap.keySet());
                Iterator it3 = new ArrayList(Ea.b.f4157c).iterator();
                while (it3.hasNext()) {
                    Ea.a aVar2 = (Ea.a) it3.next();
                    if (Intrinsics.areEqual(aVar2.b(), eventName)) {
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            String str7 = (String) it4.next();
                            if (((ArrayList) aVar2.a()).contains(str7)) {
                                hashMap.remove(str7);
                            }
                        }
                    }
                }
            }
            for (String str8 : hashMap.keySet()) {
                jSONObject.put(str8, hashMap.get(str8));
            }
        }
        if (d7 != null) {
            jSONObject.put("_valueToSum", d7.doubleValue());
        }
        if (this.f59091c) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.f59090b) {
            jSONObject.put("_implicitlyLogged", "1");
        } else {
            io.sentry.util.g gVar = D.f10601c;
            String jSONObject5 = jSONObject.toString();
            Intrinsics.c(jSONObject5, "eventObject.toString()");
            io.sentry.util.g.m(A.f58366c, "AppEvents", "Created app event '%s'", jSONObject5);
        }
        this.f59089a = jSONObject;
        String jSONObject6 = jSONObject.toString();
        Intrinsics.c(jSONObject6, "jsonObject.toString()");
        this.f59093e = C4413s.a(jSONObject6);
    }

    private final Object writeReplace() throws ObjectStreamException {
        String jSONObject = this.f59089a.toString();
        Intrinsics.c(jSONObject, "jsonObject.toString()");
        return new d(this.f59090b, this.f59091c, jSONObject, this.f59093e);
    }

    public final String toString() {
        JSONObject jSONObject = this.f59089a;
        return String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{jSONObject.optString("_eventName"), Boolean.valueOf(this.f59090b), jSONObject.toString()}, 3));
    }

    public e(boolean z5, boolean z6, String str, String str2) {
        JSONObject jSONObject = new JSONObject(str);
        this.f59089a = jSONObject;
        this.f59090b = z5;
        String optString = jSONObject.optString("_eventName");
        Intrinsics.c(optString, "jsonObject.optString(Constants.EVENT_NAME_EVENT_KEY)");
        this.f59092d = optString;
        this.f59093e = str2;
        this.f59091c = z6;
    }
}
