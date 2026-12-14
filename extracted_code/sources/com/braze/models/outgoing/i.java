package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i implements IPutIntoJson, m {

    /* renamed from: a, reason: collision with root package name */
    public final long f24873a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f24874b;

    public i(long j10, boolean z5) {
        this.f24873a = j10;
        this.f24874b = z5;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getJsonObject() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("config_time", this.f24873a);
        return jSONObject;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return !this.f24874b;
    }
}
