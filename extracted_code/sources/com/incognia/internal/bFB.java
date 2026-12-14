package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class bFB extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final bFB f36958b = new bFB();

    public bFB() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        JSONObject jSONObject = (JSONObject) obj;
        String str = XTA.f36724b;
        if (jSONObject.isNull(str)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        long j10 = jSONObject.getLong(str);
        String str2 = XTA.f36723W;
        if (jSONObject.isNull(str2)) {
            throw new IllegalArgumentException("Non-nullable field missing in JSON.");
        }
        int i10 = jSONObject.getInt(str2);
        String str3 = XTA.f36725f9;
        if (jSONObject.isNull(str3)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray(str3);
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                arrayList.add(jSONArray.getString(i11));
            }
        }
        return new M39(j10, i10, arrayList);
    }
}
