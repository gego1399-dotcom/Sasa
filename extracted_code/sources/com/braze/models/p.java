package com.braze.models;

import com.braze.models.p;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class p implements IPutIntoJson {

    /* renamed from: a, reason: collision with root package name */
    public final q f24883a;

    /* renamed from: b, reason: collision with root package name */
    public final double f24884b;

    /* renamed from: c, reason: collision with root package name */
    public Double f24885c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24886d;

    public p(q sessionId, double d7, Double d8, boolean z5) {
        Intrinsics.d(sessionId, "sessionId");
        this.f24883a = sessionId;
        this.f24884b = d7;
        ((n) this).f24885c = d8;
        this.f24886d = z5;
    }

    public static final String a(double d7, p pVar) {
        return "End time '" + d7 + "' for session is less than the start time '" + pVar.f24884b + "' for this session.";
    }

    public static final String c() {
        return "Caught exception creating Session Json.";
    }

    public final long d() {
        Double e10 = e();
        if (e10 == null) {
            return -1L;
        }
        final double doubleValue = e10.doubleValue();
        long j10 = (long) (doubleValue - this.f24884b);
        if (j10 < 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, new Function0() { // from class: N5.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return p.a(doubleValue, this);
                }
            }, 6, (Object) null);
        }
        return j10;
    }

    public Double e() {
        return this.f24885c;
    }

    public final q f() {
        return this.f24883a;
    }

    public final double g() {
        return this.f24884b;
    }

    public final boolean h() {
        return this.f24886d;
    }

    public String toString() {
        return "\nSession(sessionId=" + this.f24883a + ", startTime=" + this.f24884b + ", endTime=" + e() + ", isSealed=" + this.f24886d + ", duration=" + d() + ")";
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONObject getJsonKey() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, this.f24883a);
            jSONObject.put("start_time", this.f24884b);
            jSONObject.put("is_sealed", this.f24886d);
            if (e() == null) {
                return jSONObject;
            }
            jSONObject.put("end_time", e());
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new N5.a(2), 4, (Object) null);
            return jSONObject;
        }
    }

    public p(JSONObject sessionData) {
        Intrinsics.d(sessionData, "sessionData");
        String string = sessionData.getString(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY);
        Intrinsics.c(string, "getString(...)");
        UUID fromString = UUID.fromString(string);
        Intrinsics.c(fromString, "fromString(...)");
        this.f24883a = new q(fromString);
        this.f24884b = sessionData.getDouble("start_time");
        this.f24886d = sessionData.getBoolean("is_sealed");
        this.f24885c = JsonUtils.getDoubleOrNull(sessionData, "end_time");
    }
}
