package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class i extends l {

    /* renamed from: d, reason: collision with root package name */
    public static final String f25386d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* renamed from: c, reason: collision with root package name */
    public final String f25387c;

    public i(JSONObject jSONObject) {
        super(jSONObject);
        this.f25387c = jSONObject.getJSONObject("data").getString("product_id");
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        if (!(bVar instanceof com.braze.triggers.events.f) || StringUtils.isNullOrBlank(this.f25387c)) {
            return false;
        }
        com.braze.triggers.events.f fVar = (com.braze.triggers.events.f) bVar;
        if (!StringUtils.isNullOrBlank(fVar.f25414f) && fVar.f25414f.equals(this.f25387c)) {
            return this.f25390a.a(bVar);
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getKey() {
        JSONObject c2 = super.c();
        try {
            c2.put("type", "purchase_property");
            JSONObject jSONObject = c2.getJSONObject("data");
            jSONObject.put("product_id", this.f25387c);
            c2.put("data", jSONObject);
            return c2;
        } catch (JSONException e10) {
            BrazeLogger.e(f25386d, "Caught exception creating Json.", e10);
            return c2;
        }
    }
}
