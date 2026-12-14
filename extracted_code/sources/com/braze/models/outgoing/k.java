package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import com.shakebugs.shake.chat.ChatNotification;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k implements IPutIntoJson, m {

    /* renamed from: a, reason: collision with root package name */
    public final String f24878a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f24879b;

    /* renamed from: c, reason: collision with root package name */
    public final i f24880c;

    public k(String str, Boolean bool, i iVar) {
        this.f24878a = str;
        this.f24879b = bool;
        this.f24880c = iVar;
    }

    public final boolean c() {
        return this.f24879b != null;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        i iVar;
        JSONObject jsonObject = getJsonObject();
        if (jsonObject.length() == 0) {
            return true;
        }
        if (this.f24879b == null && (iVar = this.f24880c) != null) {
            return !iVar.f24874b;
        }
        if (jsonObject.length() == 1) {
            return jsonObject.has(ChatNotification.USER);
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONObject getJsonObject() {
        JSONObject jSONObject = new JSONObject();
        String str = this.f24878a;
        if (str != null && str.length() != 0) {
            jSONObject.put(ChatNotification.USER, this.f24878a);
        }
        Boolean bool = this.f24879b;
        if (bool != null) {
            jSONObject.put("triggers", bool.booleanValue());
        }
        i iVar = this.f24880c;
        if (iVar != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("config_time", iVar.f24873a);
            jSONObject.put("config", jSONObject2);
        }
        return jSONObject;
    }
}
