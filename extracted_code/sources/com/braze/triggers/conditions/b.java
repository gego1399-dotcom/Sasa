package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b extends l {

    /* renamed from: d, reason: collision with root package name */
    public static final String f25376d = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* renamed from: c, reason: collision with root package name */
    public final String f25377c;

    public b(JSONObject jSONObject) {
        super(jSONObject);
        this.f25377c = jSONObject.getJSONObject("data").getString("event_name");
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        if (!(bVar instanceof com.braze.triggers.events.a)) {
            return false;
        }
        com.braze.triggers.events.a aVar = (com.braze.triggers.events.a) bVar;
        if (StringUtils.isNullOrBlank(aVar.f25411f) || !aVar.f25411f.equals(this.f25377c)) {
            return false;
        }
        return this.f25390a.a(bVar);
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getKey() {
        JSONObject c2 = super.c();
        try {
            c2.put("type", "custom_event_property");
            JSONObject jSONObject = c2.getJSONObject("data");
            jSONObject.put("event_name", this.f25377c);
            c2.put("data", jSONObject);
            return c2;
        } catch (JSONException e10) {
            BrazeLogger.e(f25376d, "Caught exception creating CustomEventWithPropertiesTriggerCondition Json.", e10);
            return c2;
        }
    }
}
