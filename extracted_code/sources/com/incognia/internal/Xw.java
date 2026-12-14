package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class Xw extends kotlin.jvm.internal.i implements Function1 {
    public Xw(Object obj) {
        super(1, 0, ozT.class, obj, "deserializeFromJson", "deserializeFromJson(Lorg/json/JSONObject;)Ljava/util/List;");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONArray jSONArray;
        JSONObject jSONObject = (JSONObject) obj;
        ozT ozt = (ozT) this.receiver;
        if (jSONObject != null) {
            jSONArray = jSONObject.optJSONArray(ozt.f37832f9);
        } else {
            ozt.getClass();
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(ozt.f37830W.invoke(jSONArray.getJSONObject(i10)));
        }
        return arrayList;
    }
}
