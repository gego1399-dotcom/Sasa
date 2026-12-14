package com.braze.requests;

import B5.C0182h;
import B5.C0197x;
import Rh.C;
import com.braze.events.BrazeNetworkFailureEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.events.internal.h0;
import com.braze.managers.d1;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.framework.h f24993a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.communication.e f24994b;

    /* renamed from: c, reason: collision with root package name */
    public final com.braze.events.e f24995c;

    /* renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f24996d;

    /* renamed from: e, reason: collision with root package name */
    public final com.braze.managers.r f24997e;

    /* renamed from: f, reason: collision with root package name */
    public final k2 f24998f;

    /* renamed from: g, reason: collision with root package name */
    public final com.braze.storage.p f24999g;

    /* renamed from: h, reason: collision with root package name */
    public final com.braze.requests.util.a f25000h;

    /* renamed from: i, reason: collision with root package name */
    public final com.braze.requests.framework.c f25001i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f25002j;

    /* renamed from: k, reason: collision with root package name */
    public final n f25003k;

    public d(com.braze.requests.framework.h requestInfo, com.braze.communication.e httpConnector, com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.managers.r brazeManager, k2 serverConfigStorage, com.braze.storage.p contentCardsStorage, com.braze.requests.util.a endpointMetadataProvider, com.braze.requests.framework.c requestDispatchCallback) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(httpConnector, "httpConnector");
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(serverConfigStorage, "serverConfigStorage");
        Intrinsics.d(contentCardsStorage, "contentCardsStorage");
        Intrinsics.d(endpointMetadataProvider, "endpointMetadataProvider");
        Intrinsics.d(requestDispatchCallback, "requestDispatchCallback");
        this.f24993a = requestInfo;
        this.f24994b = httpConnector;
        this.f24995c = internalPublisher;
        this.f24996d = externalPublisher;
        this.f24997e = brazeManager;
        this.f24998f = serverConfigStorage;
        this.f24999g = contentCardsStorage;
        this.f25000h = endpointMetadataProvider;
        this.f25001i = requestDispatchCallback;
        HashMap hashMap = new HashMap();
        hashMap.put("Accept-Encoding", "gzip, deflate");
        hashMap.put("Content-Type", "application/json");
        this.f25002j = hashMap;
        n nVar = requestInfo.f25043a;
        this.f25003k = nVar;
        nVar.a(hashMap);
    }

    public static final String b() {
        return "Experienced network communication exception processing API response. Sending network error event.";
    }

    public static final String d() {
        return "Api response was null, failing task.";
    }

    public final com.braze.models.response.a a() {
        ((b) this.f25003k).f24987d = Long.valueOf(DateTimeUtils.nowInSeconds());
        com.braze.requests.util.d e10 = ((b) this.f25003k).e();
        JSONObject b7 = this.f25003k.b();
        if (b7 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new D5.a(e10, 1), 6, (Object) null);
            return new com.braze.models.response.n(this.f25003k, new com.braze.communication.d(-1, (Map) null, 6));
        }
        this.f25002j.put("X-Braze-Last-Req-Ms-Ago", String.valueOf(this.f25000h.a(e10)));
        this.f25002j.put("X-Braze-Req-Attempt", String.valueOf(this.f25000h.b(e10)));
        this.f25002j.put("X-Braze-Req-Tokens-Remaining", String.valueOf(this.f24993a.f25047e));
        Integer num = this.f24993a.f25048f;
        if (num != null) {
            this.f25002j.put("X-Braze-Ept-Req-Tokens-Remaining", String.valueOf(num.intValue()));
        }
        int i10 = com.braze.communication.c.f24312a;
        com.braze.communication.d a2 = this.f24994b.a(e10, this.f25002j, b7);
        if (a2.f24315c != null) {
            return new com.braze.models.response.g(this.f25003k, a2, this.f24997e);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new defpackage.c(2), 6, (Object) null);
        ((com.braze.events.d) this.f24996d).b(new BrazeNetworkFailureEvent(this.f25003k, a2), BrazeNetworkFailureEvent.class);
        return new com.braze.models.response.n(this.f25003k, a2);
    }

    public final void c() {
        com.braze.models.response.a a2 = a();
        if (!(a2 instanceof com.braze.models.response.g)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new defpackage.c(3), 6, (Object) null);
            com.braze.models.response.f fVar = new com.braze.models.response.f(this.f25003k, a2.f24889a);
            this.f25003k.a(this.f24995c, this.f24996d, fVar);
            ((com.braze.events.d) this.f24995c).b(new com.braze.events.internal.f(this.f25003k), com.braze.events.internal.f.class);
            a(fVar);
            this.f25001i.a(a2);
            return;
        }
        com.braze.models.response.g gVar = (com.braze.models.response.g) a2;
        com.braze.models.response.d dVar = gVar.f24902d;
        if (dVar == null) {
            this.f25000h.c(((b) this.f25003k).e());
            this.f25003k.a(this.f24995c, this.f24996d, gVar);
            this.f25001i.a(gVar);
        } else {
            a(dVar);
            this.f25003k.a(this.f24995c, this.f24996d, gVar.f24902d);
            this.f25001i.a((com.braze.models.response.a) gVar);
        }
        a(gVar);
        if (gVar.f24902d instanceof com.braze.models.response.h) {
            ((com.braze.events.d) this.f24995c).b(new com.braze.events.internal.f(this.f25003k), com.braze.events.internal.f.class);
        } else {
            ((com.braze.events.d) this.f24995c).b(new com.braze.events.internal.g(this.f25003k), com.braze.events.internal.g.class);
        }
    }

    public static final String b(com.braze.models.response.d dVar) {
        return C.p("Received server error from request: ", dVar.a());
    }

    public final void b(ArrayList arrayList) {
        if (arrayList != null) {
            c.a(arrayList, new X5.c(this, arrayList, 0));
        }
    }

    public static final Unit b(d dVar, List list) {
        ((com.braze.events.d) dVar.f24995c).b(new h0(list), h0.class);
        return Unit.INSTANCE;
    }

    public static final String a(com.braze.requests.util.d dVar) {
        return "Could not parse request parameters for POST request to " + dVar + ", cancelling request.";
    }

    public final void a(com.braze.models.response.g apiResponse) {
        Intrinsics.d(apiResponse, "apiResponse");
        String str = this.f24997e.f24748b;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0182h(str, 16), 6, (Object) null);
        a(apiResponse.f24904f, str);
        a(apiResponse.f24907i);
        b(apiResponse.f24906h);
        a(apiResponse.f24908j);
        a(apiResponse.f24909k);
        a(apiResponse.f24905g, str);
        String str2 = apiResponse.f24910l;
        String str3 = apiResponse.m;
        String str4 = apiResponse.n;
        if (str2 != null && str3 != null && str4 != null) {
            ((com.braze.events.d) this.f24995c).b(new com.braze.events.internal.h(str2, str3, str4), com.braze.events.internal.h.class);
        }
        a(apiResponse.f24912p);
        d1 d1Var = apiResponse.f24913q;
        if (d1Var != null) {
            ((com.braze.events.d) this.f24995c).b(new com.braze.events.internal.t(d1Var), com.braze.events.internal.t.class);
        }
    }

    public static final String a(String str) {
        return C.p("Processing server response payload for user with id: ", str);
    }

    public final void a(com.braze.models.response.d responseError) {
        Intrinsics.d(responseError, "responseError");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new X5.d(responseError, 0), 6, (Object) null);
        ((com.braze.events.d) this.f24995c).b(new com.braze.events.internal.x(responseError), com.braze.events.internal.x.class);
        n nVar = this.f25003k;
        if (nVar instanceof x) {
            com.braze.events.e eVar = this.f24996d;
            String a2 = ((x) nVar).f25117k.a();
            Intrinsics.c(a2, "getTriggerEventType(...)");
            ((com.braze.events.d) eVar).b(new NoMatchingTriggerEvent(a2), NoMatchingTriggerEvent.class);
        }
    }

    public final void a(com.braze.models.response.c cVar, String str) {
        if (cVar != null) {
            c.a(cVar, new D5.b(this, cVar, str, 3));
        }
    }

    public static final Unit a(d dVar, com.braze.models.response.c cVar, String str) {
        ContentCardsUpdatedEvent a2 = dVar.f24999g.a(cVar, str);
        if (a2 != null) {
            ((com.braze.events.d) dVar.f24996d).b(a2, ContentCardsUpdatedEvent.class);
        }
        return Unit.INSTANCE;
    }

    public final void a(com.braze.models.response.m mVar) {
        if (mVar != null) {
            c.a(mVar, new C0197x(10, this, mVar));
        }
    }

    public static final Unit a(d dVar, com.braze.models.response.m serverConfig) {
        dVar.f24998f.a(serverConfig);
        ((com.braze.events.d) dVar.f24995c).b(new com.braze.events.internal.w(serverConfig), com.braze.events.internal.w.class);
        Intrinsics.d(serverConfig, "serverConfig");
        d1 d1Var = new d1(serverConfig.f24953y, serverConfig.f24925A, serverConfig.f24954z, serverConfig.f24926B, serverConfig.f24927C, serverConfig.f24928D);
        ((com.braze.events.d) dVar.f24995c).b(new com.braze.events.internal.t(d1Var), com.braze.events.internal.t.class);
        return Unit.INSTANCE;
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            c.a(arrayList, new X5.c(this, arrayList, 1));
        }
    }

    public static final Unit a(d dVar, List list) {
        ((com.braze.events.d) dVar.f24995c).b(new com.braze.events.internal.l(list), com.braze.events.internal.l.class);
        return Unit.INSTANCE;
    }

    public final void a(JSONArray jSONArray) {
        if (jSONArray != null) {
            c.a(jSONArray, new C0197x(9, this, jSONArray));
        }
    }

    public static final Unit a(d dVar, JSONArray jSONArray) {
        ((com.braze.events.d) dVar.f24995c).b(new com.braze.events.internal.i(jSONArray), com.braze.events.internal.i.class);
        return Unit.INSTANCE;
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            c.a(jSONObject, new C0197x(8, this, jSONObject));
        }
    }

    public static final Unit a(d dVar, JSONObject jSONObject) {
        ((com.braze.events.d) dVar.f24995c).b(new com.braze.events.internal.a(jSONObject), com.braze.events.internal.a.class);
        return Unit.INSTANCE;
    }

    public final void a(InAppMessageBase inAppMessageBase, String str) {
        if (inAppMessageBase != null) {
            c.a(inAppMessageBase, new D5.b(this, inAppMessageBase, str, 4));
        }
    }

    public static final Unit a(d dVar, IInAppMessage iInAppMessage, String str) {
        n nVar = dVar.f25003k;
        if (nVar instanceof x) {
            iInAppMessage.setExpirationTimestamp(((x) nVar).f25119o);
            com.braze.events.e eVar = dVar.f24995c;
            x xVar = (x) dVar.f25003k;
            ((com.braze.events.d) eVar).b(new com.braze.events.internal.m(xVar.f25117k, xVar.f25120p, iInAppMessage, str), com.braze.events.internal.m.class);
        }
        return Unit.INSTANCE;
    }
}
