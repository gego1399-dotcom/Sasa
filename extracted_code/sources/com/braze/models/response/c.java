package com.braze.models.response;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f24893a;

    /* renamed from: b, reason: collision with root package name */
    public final long f24894b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24895c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONArray f24896d;

    public c(JSONObject jsonObject) {
        Intrinsics.d(jsonObject, "jsonObject");
        this.f24893a = jsonObject.optLong("last_card_updated_at", -1L);
        this.f24894b = jsonObject.optLong("last_full_sync_at", -1L);
        this.f24895c = jsonObject.optBoolean("full_sync", false);
        this.f24896d = jsonObject.optJSONArray("cards");
    }

    public c(String serializedCardJson) {
        Intrinsics.d(serializedCardJson, "serializedCardJson");
        this.f24895c = false;
        this.f24893a = -1L;
        this.f24894b = -1L;
        this.f24896d = new JSONArray().put(new JSONObject(serializedCardJson));
    }
}
