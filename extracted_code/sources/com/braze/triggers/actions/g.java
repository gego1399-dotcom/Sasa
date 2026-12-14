package com.braze.triggers.actions;

import A.B;
import U.l;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class g implements a {

    /* renamed from: a, reason: collision with root package name */
    public final String f25369a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.config.c f25370b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25371c;

    /* renamed from: d, reason: collision with root package name */
    public com.braze.triggers.utils.b f25372d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f25373e;

    public g(JSONObject json) {
        Intrinsics.d(json, "json");
        ArrayList arrayList = new ArrayList();
        this.f25373e = arrayList;
        this.f25369a = json.getString(User.JsonKeys.ID);
        this.f25370b = new com.braze.triggers.config.c(json);
        JSONArray jSONArray = json.getJSONArray("trigger_condition");
        if (jSONArray.length() > 0) {
            com.braze.triggers.utils.c cVar = com.braze.triggers.utils.c.f25459a;
            Intrinsics.checkNotNull(jSONArray);
            arrayList.addAll(com.braze.triggers.utils.c.a(jSONArray));
        }
        this.f25371c = json.optBoolean("prefetch", true);
    }

    public static final String a(g gVar, com.braze.triggers.events.b bVar) {
        return B.o("Triggered action ", gVar.f25369a, " not eligible to be triggered by ", bVar.a(), " event. Current device time outside triggered action time window.");
    }

    public final boolean b(com.braze.triggers.events.b event) {
        Intrinsics.d(event, "event");
        if ((this.f25370b.f25394a != -1 && DateTimeUtils.nowInSeconds() <= this.f25370b.f25394a) || (this.f25370b.f25395b != -1 && DateTimeUtils.nowInSeconds() >= this.f25370b.f25395b)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new l(23, this, event), 7, (Object) null);
            return false;
        }
        Iterator it = this.f25373e.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (((com.braze.triggers.conditions.d) it.next()).a(event)) {
                break;
            }
            i10++;
        }
        return i10 != -1;
    }

    public final String c() {
        return this.f25369a;
    }

    public final com.braze.triggers.config.c d() {
        return this.f25370b;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public JSONObject getJsonKey() {
        try {
            JSONObject jsonKey = this.f25370b.getJsonKey();
            if (jsonKey == null) {
                return null;
            }
            jsonKey.put(User.JsonKeys.ID, this.f25369a);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f25373e.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.d) it.next()).getJsonKey());
            }
            jsonKey.put("trigger_condition", jSONArray);
            jsonKey.put("prefetch", this.f25371c);
            return jsonKey;
        } catch (JSONException unused) {
            return null;
        }
    }
}
