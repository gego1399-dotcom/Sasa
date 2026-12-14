package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OWP extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final OWP f36109b = new OWP();

    public OWP() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Am am2 = (Am) obj;
        String str = SM.f36386b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SM.f36386b, am2.f35168b);
        jSONObject.put(SM.f36385W, am2.f35167W);
        jSONObject.put(SM.f36387f9, am2.f35169f9);
        return jSONObject;
    }
}
