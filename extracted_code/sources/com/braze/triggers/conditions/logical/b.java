package com.braze.triggers.conditions.logical;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public abstract class b implements com.braze.triggers.conditions.c {

    /* renamed from: b, reason: collision with root package name */
    public static final String f25391b = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f25392a;

    public b(ArrayList arrayList) {
        this.f25392a = arrayList;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONArray getPropertiesJSONObject() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = this.f25392a.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.c) it.next()).getPropertiesJSONObject());
            }
            return jSONArray;
        } catch (Exception e10) {
            BrazeLogger.e(f25391b, "Caught exception creating Json.", e10);
            return jSONArray;
        }
    }
}
