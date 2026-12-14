package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ocM extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final ocM f37815b = new ocM();

    public ocM() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        sh shVar = (sh) obj;
        String str = wJ.f38567b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(wJ.f38567b, shVar.f38105b);
        jSONObject.put(wJ.f38566W, shVar.f38104W);
        String str2 = shVar.f38106f9;
        if (str2 != null) {
            jSONObject.put(wJ.f38568f9, str2);
        }
        return jSONObject;
    }
}
