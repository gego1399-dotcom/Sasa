package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Wiq extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final Wiq f36659b = new Wiq();

    public Wiq() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        String str = Kdw.f35804b;
        if (jSONObject.isNull(str)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        int i10 = jSONObject.getInt(str);
        String str2 = Kdw.f35803W;
        if (jSONObject.isNull(str2)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        return new s0(i10, jSONObject.getLong(str2));
    }
}
