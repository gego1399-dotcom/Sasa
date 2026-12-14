package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class uS extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final uS f38266b = new uS();

    public uS() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        String str = uNM.f38260b;
        if (jSONObject.isNull(str)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        int i10 = jSONObject.getInt(str);
        String str2 = uNM.f38259W;
        if (jSONObject.isNull(str2)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        int i11 = jSONObject.getInt(str2);
        String str3 = uNM.f38261f9;
        if (jSONObject.isNull(str3)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        long j10 = jSONObject.getLong(str3);
        String str4 = uNM.sVU;
        if (jSONObject.isNull(str4)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        boolean z5 = jSONObject.getBoolean(str4);
        String str5 = uNM.gmP;
        if (jSONObject.isNull(str5)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        boolean z6 = jSONObject.getBoolean(str5);
        String str6 = uNM.f38257J;
        String string = !jSONObject.isNull(str6) ? jSONObject.getString(str6) : null;
        String str7 = uNM.PqK;
        String string2 = !jSONObject.isNull(str7) ? jSONObject.getString(str7) : null;
        String str8 = uNM.f38258V;
        Integer valueOf = !jSONObject.isNull(str8) ? Integer.valueOf(jSONObject.getInt(str8)) : null;
        String str9 = uNM.olU;
        return new MM(i10, i11, j10, z5, z6, string, string2, valueOf, jSONObject.isNull(str9) ? null : Boolean.valueOf(jSONObject.getBoolean(str9)));
    }
}
