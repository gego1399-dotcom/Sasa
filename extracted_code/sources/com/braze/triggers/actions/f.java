package com.braze.triggers.actions;

import B5.C0180f;
import Rh.C;
import al.m;
import android.content.Context;
import androidx.room.I;
import c6.C1595h;
import com.braze.managers.r;
import com.braze.requests.x;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class f extends h {

    /* renamed from: g, reason: collision with root package name */
    public final r f25365g;

    /* renamed from: h, reason: collision with root package name */
    public final String f25366h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f25367i;

    /* renamed from: j, reason: collision with root package name */
    public long f25368j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(JSONObject json, r brazeManager) {
        super(json);
        Intrinsics.d(json, "json");
        Intrinsics.d(brazeManager, "brazeManager");
        this.f25367i = new ArrayList();
        this.f25368j = -1L;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0180f(json, 18), 7, (Object) null);
        this.f25365g = brazeManager;
        JSONObject jSONObject = json.getJSONObject("data");
        this.f25366h = jSONObject.getString("trigger_id");
        JSONArray optJSONArray = jSONObject.optJSONArray("prefetch_image_urls");
        if (optJSONArray != null) {
            a(optJSONArray, com.braze.triggers.enums.b.f25408b);
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("prefetch_zip_urls");
        if (optJSONArray2 != null) {
            a(optJSONArray2, com.braze.triggers.enums.b.f25407a);
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("prefetch_file_urls");
        if (optJSONArray3 != null) {
            a(optJSONArray3, com.braze.triggers.enums.b.f25409c);
        }
    }

    public static final String a(JSONObject jSONObject) {
        return C.p("Parsing templated triggered action with JSON: ", JsonUtils.getPrettyPrintedString(jSONObject));
    }

    public static final String e() {
        return "Could not convert TemplatedTriggeredAction to JSON";
    }

    @Override // com.braze.triggers.actions.a
    public final ArrayList b() {
        return new ArrayList(this.f25367i);
    }

    public final String f() {
        return this.f25366h;
    }

    @Override // com.braze.triggers.actions.g, com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONObject getJsonKey() {
        try {
            JSONObject jsonKey = super.getJsonKey();
            if (jsonKey == null) {
                return null;
            }
            jsonKey.put("type", "templated_iam");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger_id", this.f25366h);
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            Iterator it = this.f25367i.iterator();
            while (it.hasNext()) {
                com.braze.triggers.utils.a aVar = (com.braze.triggers.utils.a) it.next();
                int ordinal = aVar.f25455a.ordinal();
                if (ordinal == 0) {
                    jSONArray2.put(aVar.f25456b);
                } else if (ordinal == 1) {
                    jSONArray.put(aVar.f25456b);
                } else {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    jSONArray3.put(aVar.f25456b);
                }
            }
            jSONObject.put("prefetch_image_urls", jSONArray);
            jSONObject.put("prefetch_zip_urls", jSONArray2);
            jSONObject.put("prefetch_file_urls", jSONArray3);
            jsonKey.put("data", jSONObject);
            return jsonKey;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1595h(11), 4, (Object) null);
            return null;
        }
    }

    public final long g() {
        return this.f25368j;
    }

    @Override // com.braze.triggers.actions.a
    public final void a(Context context, com.braze.events.e internalEventPublisher, com.braze.triggers.events.b triggerEvent, long j10) {
        Intrinsics.d(context, "context");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(triggerEvent, "triggerEvent");
        this.f25368j = j10;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new com.deliveryhero.perseus.e(4, this), 7, (Object) null);
        r rVar = this.f25365g;
        rVar.getClass();
        rVar.a(new x(rVar.f24752f, rVar.f24751e.getBaseUrlForRequests(), this, triggerEvent, rVar.f24748b));
    }

    public static final String a(f fVar) {
        return C.j(fVar.d().d(), "Posting templating request after delay of ", " seconds.");
    }

    public final void a(JSONArray jSONArray, com.braze.triggers.enums.b bVar) {
        al.x n22 = m.n2(m.e2(CollectionsKt.A(I.U1(0, jSONArray.length())), new d(jSONArray)), new e(jSONArray));
        Iterator it = n22.f20104a.iterator();
        while (it.hasNext()) {
            this.f25367i.add(new com.braze.triggers.utils.a(bVar, (String) n22.f20105b.invoke(it.next())));
        }
    }
}
