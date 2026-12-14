package com.huawei.hms.common.internal;

import android.text.TextUtils;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ResponseWrap {

    /* renamed from: a, reason: collision with root package name */
    private String f33854a;

    /* renamed from: b, reason: collision with root package name */
    private ResponseHeader f33855b;

    public ResponseWrap(ResponseHeader responseHeader) {
        this.f33855b = responseHeader;
    }

    public boolean fromJson(String str) {
        if (this.f33855b == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f33855b.setStatusCode(JsonUtil.getIntValue(jSONObject, "status_code"));
            this.f33855b.setErrorCode(JsonUtil.getIntValue(jSONObject, "error_code"));
            this.f33855b.setErrorReason(JsonUtil.getStringValue(jSONObject, "error_reason"));
            this.f33855b.setSrvName(JsonUtil.getStringValue(jSONObject, "srv_name"));
            this.f33855b.setApiName(JsonUtil.getStringValue(jSONObject, "api_name"));
            this.f33855b.setAppID(JsonUtil.getStringValue(jSONObject, HiAnalyticsConstant.BI_KEY_APP_ID));
            this.f33855b.setPkgName(JsonUtil.getStringValue(jSONObject, "pkg_name"));
            this.f33855b.setSessionId(JsonUtil.getStringValue(jSONObject, PerseusUserLocalDataStoreImpl.SESSION_ID_KEY));
            this.f33855b.setTransactionId(JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.TRANSACTION_ID));
            this.f33855b.setResolution(JsonUtil.getStringValue(jSONObject, "resolution"));
            this.f33854a = JsonUtil.getStringValue(jSONObject, "body");
            return true;
        } catch (JSONException e10) {
            HMSLog.e("ResponseWrap", "fromJson failed: " + e10.getMessage());
            return false;
        }
    }

    public String getBody() {
        if (TextUtils.isEmpty(this.f33854a)) {
            this.f33854a = new JSONObject().toString();
        }
        return this.f33854a;
    }

    public ResponseHeader getResponseHeader() {
        return this.f33855b;
    }

    public void setBody(String str) {
        this.f33854a = str;
    }

    public void setResponseHeader(ResponseHeader responseHeader) {
        this.f33855b = responseHeader;
    }

    public String toJson() {
        if (this.f33855b == null) {
            return "{}";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", this.f33855b.getStatusCode());
            jSONObject.put("error_code", this.f33855b.getErrorCode());
            jSONObject.put("error_reason", this.f33855b.getErrorReason());
            jSONObject.put("srv_name", this.f33855b.getSrvName());
            jSONObject.put("api_name", this.f33855b.getApiName());
            jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.f33855b.getAppID());
            jSONObject.put("pkg_name", this.f33855b.getPkgName());
            jSONObject.put(CommonCode.MapKey.TRANSACTION_ID, this.f33855b.getTransactionId());
            jSONObject.put("resolution", this.f33855b.getResolution());
            String sessionId = this.f33855b.getSessionId();
            if (!TextUtils.isEmpty(sessionId)) {
                jSONObject.put(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, sessionId);
            }
            if (!TextUtils.isEmpty(this.f33854a)) {
                jSONObject.put("body", this.f33854a);
            }
        } catch (JSONException e10) {
            HMSLog.e("ResponseWrap", "toJson failed: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "ResponseWrap{body='" + this.f33854a + "', responseHeader=" + this.f33855b + '}';
    }
}
