package com.incognia.internal;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class sb extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final sb f38095b = new sb();

    public sb() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        M39 m39 = (M39) obj;
        String str = XTA.f36724b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(XTA.f36724b, m39.f35885b);
        jSONObject.put(XTA.f36723W, m39.f35884W);
        if (m39.f35886f9 != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = m39.f35886f9.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put(XTA.f36725f9, jSONArray);
        }
        return jSONObject;
    }
}
