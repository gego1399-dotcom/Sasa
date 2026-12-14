package com.huawei.hms.hatool;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class f0 extends k0 {

    /* renamed from: g, reason: collision with root package name */
    private String f34231g = "";

    @Override // com.huawei.hms.hatool.o1
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol_version", "3");
        jSONObject.put("compress_mode", "1");
        jSONObject.put("serviceid", this.f34283d);
        jSONObject.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, this.f34280a);
        jSONObject.put("hmac", this.f34231g);
        jSONObject.put("chifer", this.f34285f);
        jSONObject.put("timestamp", this.f34281b);
        jSONObject.put("servicetag", this.f34282c);
        jSONObject.put("requestid", this.f34284e);
        return jSONObject;
    }

    public void g(String str) {
        this.f34231g = str;
    }
}
