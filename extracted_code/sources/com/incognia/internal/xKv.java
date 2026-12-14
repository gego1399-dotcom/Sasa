package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class xKv extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final xKv f38618b = new xKv();

    public xKv() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        s0 s0Var = (s0) obj;
        String str = Kdw.f35804b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Kdw.f35804b, s0Var.f38043b);
        jSONObject.put(Kdw.f35803W, s0Var.f38042W);
        return jSONObject;
    }
}
