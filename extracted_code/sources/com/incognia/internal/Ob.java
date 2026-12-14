package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Ob extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final Ob f36112b = new Ob();

    public Ob() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        String str = u24.f38235b;
        Long valueOf = !jSONObject.isNull(str) ? Long.valueOf(jSONObject.getLong(str)) : null;
        String str2 = u24.f38234W;
        return new SO(valueOf, jSONObject.isNull(str2) ? null : Long.valueOf(jSONObject.getLong(str2)));
    }
}
