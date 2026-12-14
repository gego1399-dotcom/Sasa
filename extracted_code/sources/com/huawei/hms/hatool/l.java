package com.huawei.hms.hatool;

import org.json.JSONObject;
import org.mp4parser.boxes.UserBox;

/* loaded from: classes4.dex */
public class l extends t {

    /* renamed from: b, reason: collision with root package name */
    private String f34286b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f34287c = "";

    /* renamed from: d, reason: collision with root package name */
    private String f34288d = "";

    /* renamed from: e, reason: collision with root package name */
    private String f34289e = "";

    /* renamed from: f, reason: collision with root package name */
    protected String f34290f = "";

    /* renamed from: g, reason: collision with root package name */
    private String f34291g;

    @Override // com.huawei.hms.hatool.o1
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.f34353a);
        jSONObject.put("oaid", this.f34291g);
        jSONObject.put(UserBox.TYPE, this.f34290f);
        jSONObject.put("upid", this.f34289e);
        jSONObject.put("imei", this.f34286b);
        jSONObject.put("sn", this.f34287c);
        jSONObject.put("udid", this.f34288d);
        return jSONObject;
    }

    public void b(String str) {
        this.f34286b = str;
    }

    public void c(String str) {
        this.f34291g = str;
    }

    public void d(String str) {
        this.f34287c = str;
    }

    public void e(String str) {
        this.f34288d = str;
    }

    public void f(String str) {
        this.f34289e = str;
    }

    public void g(String str) {
        this.f34290f = str;
    }
}
