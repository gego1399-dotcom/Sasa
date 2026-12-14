package com.incognia.internal;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class vA extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final vA f38329b = new vA();

    public vA() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = GbW.f35582b;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : ((P6) obj).f36182b.entrySet()) {
            jSONObject2.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
        }
        jSONObject.put(GbW.f35582b, jSONObject2);
        return jSONObject;
    }
}
