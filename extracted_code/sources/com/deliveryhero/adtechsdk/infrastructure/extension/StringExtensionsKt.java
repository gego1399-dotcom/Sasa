package com.deliveryhero.adtechsdk.infrastructure.extension;

import al.C1208a;
import al.k;
import al.m;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u001a\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"tryToAddJsonProperties", "", "newProperties", "", "", "toJsonStringMapOrNull", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StringExtensionsKt {
    public static final Map<String, String> toJsonStringMapOrNull(String str) {
        Intrinsics.d(str, "<this>");
        if (!p.m1(StringsKt.j2(str).toString(), "{", false)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.c(keys, "keys(...)");
            k a2 = m.a2(keys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ((C1208a) a2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                linkedHashMap.put(next, jSONObject.get((String) next).toString());
            }
            return linkedHashMap;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final String tryToAddJsonProperties(String str, Map<String, ? extends Object> newProperties) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(newProperties, "newProperties");
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (Map.Entry<String, ? extends Object> entry : newProperties.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            String jSONObject2 = jSONObject.toString();
            Intrinsics.c(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException unused) {
            return str;
        }
    }
}
