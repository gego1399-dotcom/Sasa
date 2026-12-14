package com.braze.models;

import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class o implements IPutIntoJson {

    /* renamed from: a, reason: collision with root package name */
    public final String f24846a;

    /* renamed from: b, reason: collision with root package name */
    public final long f24847b;

    public o(String log) {
        Intrinsics.d(log, "log");
        long nowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.f24846a = log;
        this.f24847b = nowInMilliseconds;
    }

    public final String c() {
        return this.f24846a;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getJsonKey() {
        return new JSONObject().put("log", this.f24846a).put("time", this.f24847b);
    }
}
