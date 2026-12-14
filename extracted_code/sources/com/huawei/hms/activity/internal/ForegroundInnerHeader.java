package com.huawei.hms.activity.internal;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ForegroundInnerHeader {

    /* renamed from: a, reason: collision with root package name */
    private int f33578a;

    /* renamed from: b, reason: collision with root package name */
    private String f33579b;

    /* renamed from: c, reason: collision with root package name */
    private String f33580c;

    public void fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f33578a = JsonUtil.getIntValue(jSONObject, "apkVersion");
            this.f33579b = JsonUtil.getStringValue(jSONObject, "action");
            this.f33580c = JsonUtil.getStringValue(jSONObject, "responseCallbackKey");
        } catch (JSONException e10) {
            HMSLog.e("ForegroundInnerHeader", "fromJson failed: " + e10.getMessage());
        }
    }

    public String getAction() {
        return this.f33579b;
    }

    public int getApkVersion() {
        return this.f33578a;
    }

    public String getResponseCallbackKey() {
        return this.f33580c;
    }

    public void setAction(String str) {
        this.f33579b = str;
    }

    public void setApkVersion(int i10) {
        this.f33578a = i10;
    }

    public void setResponseCallbackKey(String str) {
        this.f33580c = str;
    }

    public String toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("apkVersion", this.f33578a);
            jSONObject.put("action", this.f33579b);
            jSONObject.put("responseCallbackKey", this.f33580c);
        } catch (JSONException e10) {
            HMSLog.e("ForegroundInnerHeader", "ForegroundInnerHeader toJson failed: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "apkVersion:" + this.f33578a + ", action:" + this.f33579b + ", responseCallbackKey:" + this.f33580c;
    }
}
