package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class OCd extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final OCd f36080b = new OCd();

    public OCd() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        sD sDVar = (sD) obj;
        String str = nGc.f37732b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(nGc.f37732b, sDVar.f38069b);
        jSONObject.put(nGc.f37731W, sDVar.f38068W);
        Long l10 = sDVar.f38070f9;
        if (l10 != null) {
            jSONObject.put(nGc.f37733f9, l10);
        }
        return jSONObject;
    }
}
