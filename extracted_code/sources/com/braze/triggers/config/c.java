package com.braze.triggers.config;

import c6.C1595h;
import com.braze.models.IPutIntoJson;
import com.braze.support.BrazeLogger;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c implements IPutIntoJson {

    /* renamed from: a, reason: collision with root package name */
    public final long f25394a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25395b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25396c;

    /* renamed from: d, reason: collision with root package name */
    public final int f25397d;

    /* renamed from: e, reason: collision with root package name */
    public final int f25398e;

    /* renamed from: f, reason: collision with root package name */
    public final b f25399f;

    /* renamed from: g, reason: collision with root package name */
    public final int f25400g;

    public c(JSONObject json) {
        Intrinsics.d(json, "json");
        this.f25394a = json.optLong("start_time", -1L);
        this.f25395b = json.optLong("end_time", -1L);
        this.f25396c = json.optInt(RemoteMessageConst.Notification.PRIORITY, 0);
        this.f25400g = json.optInt("min_seconds_since_last_trigger", -1);
        this.f25397d = json.optInt("delay", 0);
        this.f25398e = json.optInt("timeout", -1);
        this.f25399f = new b(json);
    }

    public static final String c() {
        return "Could not convert ScheduleConfig to JSON";
    }

    public final int d() {
        return this.f25397d;
    }

    public final b e() {
        return this.f25399f;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONObject getKey() {
        try {
            JSONObject key = this.f25399f.getKey();
            if (key == null) {
                return null;
            }
            key.put("start_time", this.f25394a);
            key.put("end_time", this.f25395b);
            key.put(RemoteMessageConst.Notification.PRIORITY, this.f25396c);
            key.put("min_seconds_since_last_trigger", this.f25400g);
            key.put("timeout", this.f25398e);
            key.put("delay", this.f25397d);
            return key;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1595h(15), 4, (Object) null);
            return null;
        }
    }
}
