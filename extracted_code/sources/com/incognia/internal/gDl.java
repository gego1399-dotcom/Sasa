package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gDl extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final gDl f37259b = new gDl();

    public gDl() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        String str = wJ.f38567b;
        if (jSONObject.isNull(str)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        int i10 = jSONObject.getInt(str);
        String str2 = wJ.f38566W;
        if (jSONObject.isNull(str2)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        long j10 = jSONObject.getLong(str2);
        String str3 = wJ.f38568f9;
        return new sh(i10, j10, !jSONObject.isNull(str3) ? jSONObject.getString(str3) : null);
    }
}
