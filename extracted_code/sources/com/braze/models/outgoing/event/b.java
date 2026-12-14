package com.braze.models.outgoing.event;

import M5.s;
import Rh.C;
import Rj.x;
import com.braze.enums.d;
import com.braze.models.k;
import com.braze.models.q;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.shakebugs.shake.chat.ChatNotification;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.w;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b implements k {

    /* renamed from: g, reason: collision with root package name */
    public static final a f24849g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x[] f24850h;

    /* renamed from: a, reason: collision with root package name */
    public final d f24851a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f24852b;

    /* renamed from: c, reason: collision with root package name */
    public final double f24853c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24854d;

    /* renamed from: e, reason: collision with root package name */
    public final com.braze.support.delegates.a f24855e;

    /* renamed from: f, reason: collision with root package name */
    public final com.braze.support.delegates.a f24856f;

    static {
        m mVar = new m(b.class, "userId", "getUserId()Ljava/lang/String;", 0);
        kotlin.jvm.internal.x xVar = w.f50902a;
        f24850h = new x[]{xVar.f(mVar), C.g(b.class, "sessionId", "getSessionId()Lcom/braze/models/SessionId;", 0, xVar)};
        f24849g = new a();
    }

    public b(d type, JSONObject data, double d7, String uniqueIdentifier) {
        Intrinsics.d(type, "type");
        Intrinsics.d(data, "data");
        Intrinsics.d(uniqueIdentifier, "uniqueIdentifier");
        this.f24851a = type;
        this.f24852b = data;
        this.f24853c = d7;
        this.f24854d = uniqueIdentifier;
        this.f24855e = new com.braze.support.delegates.a();
        this.f24856f = new com.braze.support.delegates.a();
        if (type == d.f24423I) {
            throw new IllegalArgumentException("Event type cannot be unknown.");
        }
    }

    public static final String c() {
        return "Caught exception creating Braze event json";
    }

    public final void a(q qVar) {
        this.f24856f.setValue(this, f24850h[1], qVar);
    }

    public final d d() {
        return this.f24851a;
    }

    public final String e() {
        return this.f24854d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(getClass(), obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f24854d, ((b) obj).f24854d);
    }

    public final int hashCode() {
        return this.f24854d.hashCode();
    }

    public final String toString() {
        return a();
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONObject getPropertiesJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f24851a.f24447a);
            jSONObject.put("data", this.f24852b);
            jSONObject.put("time", this.f24853c);
            com.braze.support.delegates.a aVar = this.f24855e;
            x[] xVarArr = f24850h;
            x property = xVarArr[0];
            aVar.getClass();
            Intrinsics.d(property, "property");
            String str = (String) aVar.f25336a;
            if (str != null && str.length() != 0) {
                com.braze.support.delegates.a aVar2 = this.f24855e;
                x property2 = xVarArr[0];
                aVar2.getClass();
                Intrinsics.d(property2, "property");
                jSONObject.put(ChatNotification.USER, (String) aVar2.f25336a);
            }
            com.braze.support.delegates.a aVar3 = this.f24856f;
            x property3 = xVarArr[1];
            aVar3.getClass();
            Intrinsics.d(property3, "property");
            q qVar = (q) aVar3.f25336a;
            if (qVar != null) {
                jSONObject.put(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, qVar.f24888b);
            }
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(20), 4, (Object) null);
            return jSONObject;
        }
    }

    public /* synthetic */ b(d dVar, JSONObject jSONObject, double d7, int i10) {
        this(dVar, (i10 & 2) != 0 ? new JSONObject() : jSONObject, (i10 & 4) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d7, UUID.randomUUID().toString());
    }
}
