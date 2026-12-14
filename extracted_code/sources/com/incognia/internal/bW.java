package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class bW extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final bW f36976b = new bW();

    public bW() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = HhA.f35651b;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = ((TOS) obj).f36466b;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            jSONArray.put((JSONObject) obj2);
        }
        jSONObject.put(HhA.f35651b, jSONArray);
        return kotlin.text.p.c1(jSONObject.toString());
    }
}
