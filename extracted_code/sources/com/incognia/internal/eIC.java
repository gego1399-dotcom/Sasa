package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class eIC extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final eIC f37150b = new eIC();

    public eIC() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        String str = nGc.f37732b;
        if (jSONObject.isNull(str)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        String string = jSONObject.getString(str);
        String str2 = nGc.f37731W;
        if (jSONObject.isNull(str2)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        long j10 = jSONObject.getLong(str2);
        String str3 = nGc.f37733f9;
        return new sD(string, j10, !jSONObject.isNull(str3) ? Long.valueOf(jSONObject.getLong(str3)) : null);
    }
}
