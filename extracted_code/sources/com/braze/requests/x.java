package com.braze.requests;

import A.B;
import com.braze.events.internal.g0;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.models.outgoing.j;
import com.braze.models.outgoing.k;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import java.util.concurrent.TimeUnit;
import kotlin.collections.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class x extends b {

    /* renamed from: j, reason: collision with root package name */
    public final com.braze.triggers.actions.f f25116j;

    /* renamed from: k, reason: collision with root package name */
    public final com.braze.triggers.events.b f25117k;

    /* renamed from: l, reason: collision with root package name */
    public final m f25118l;
    public final String m;
    public final long n;

    /* renamed from: o, reason: collision with root package name */
    public final long f25119o;

    /* renamed from: p, reason: collision with root package name */
    public final com.braze.triggers.actions.f f25120p;

    /* renamed from: q, reason: collision with root package name */
    public final k f25121q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(k2 serverConfigStorageProvider, String urlBase, com.braze.triggers.actions.f templatedTriggeredAction, com.braze.triggers.events.b triggerEvent, String str) {
        super(new com.braze.requests.util.d(urlBase.concat("template")), str, serverConfigStorageProvider);
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(urlBase, "urlBase");
        Intrinsics.d(templatedTriggeredAction, "templatedTriggeredAction");
        Intrinsics.d(triggerEvent, "triggerEvent");
        this.f25116j = templatedTriggeredAction;
        this.f25117k = triggerEvent;
        this.f25118l = m.f25070g;
        this.m = templatedTriggeredAction.f();
        int i10 = templatedTriggeredAction.d().f25398e;
        this.n = i10 == -1 ? TimeUnit.SECONDS.toMillis(r3.f25397d + 30) : i10;
        this.f25119o = templatedTriggeredAction.g();
        this.f25120p = templatedTriggeredAction;
        this.f25121q = new j().a(str).a();
    }

    public static final String l() {
        return "Experienced JSONException while retrieving parameters. Returning null.";
    }

    @Override // com.braze.requests.n
    public final boolean a() {
        return false;
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final JSONObject b() {
        JSONObject b7 = super.b();
        if (b7 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trigger_id", this.m);
            jSONObject.put("trigger_event_type", this.f25117k.a());
            com.braze.models.k kVar = ((com.braze.triggers.events.i) this.f25117k).f25420c;
            jSONObject.put("data", kVar != null ? ((com.braze.models.outgoing.event.b) kVar).getJsonKey() : null);
            b7.put("template", jSONObject);
            String str = this.f25121q.f24878a;
            if (str != null && str.length() != 0) {
                b7.put("respond_with", this.f25121q.getJsonKey());
            }
            return b7;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new W8.c(24), 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.f25118l;
    }

    @Override // com.braze.requests.b
    public final String toString() {
        com.braze.triggers.actions.f fVar = this.f25116j;
        com.braze.triggers.events.b bVar = this.f25117k;
        String str = this.m;
        long j10 = this.f25119o;
        long j11 = ((com.braze.triggers.events.i) bVar).f25419b + this.n;
        com.braze.triggers.actions.f fVar2 = this.f25120p;
        StringBuilder sb2 = new StringBuilder("TemplateRequest(templatedTriggeredAction=");
        sb2.append(fVar);
        sb2.append(", triggerEvent=");
        sb2.append(bVar);
        sb2.append(", triggerAnalyticsId='");
        sb2.append(str);
        sb2.append("', templatePayloadExpirationTimestamp=");
        sb2.append(j10);
        B.y(sb2, ", getTemplatedDataExpiration=", j11, "triggeredAction=");
        sb2.append(fVar2);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.g apiResponse) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(apiResponse, "apiResponse");
        InAppMessageBase inAppMessageBase = apiResponse.f24905g;
        if (inAppMessageBase != null) {
            inAppMessageBase.setLocalPrefetchedAssetPaths(y.y(this.f25116j.f25374f));
        }
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.d responseError) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(responseError, "responseError");
        super.a(internalPublisher, externalPublisher, responseError);
        if (responseError instanceof com.braze.models.response.b) {
            ((com.braze.events.d) internalPublisher).b(new g0(this.f25117k, this.f25116j), g0.class);
        }
    }
}
