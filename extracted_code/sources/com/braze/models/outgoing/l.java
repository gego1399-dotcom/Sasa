package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import com.shakebugs.shake.chat.ChatNotification;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l implements IPutIntoJson, m {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f24881a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONArray f24882b;

    public l(JSONObject userObject) {
        Intrinsics.d(userObject, "userObject");
        this.f24881a = userObject;
        this.f24882b = new JSONArray().put(userObject);
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getPropertiesJSONObject() {
        JSONArray jsonArrayForJsonPut = this.f24882b;
        Intrinsics.c(jsonArrayForJsonPut, "jsonArrayForJsonPut");
        return jsonArrayForJsonPut;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.f24881a.length() == 0 || (this.f24881a.length() == 1 && this.f24881a.has(ChatNotification.USER));
    }
}
