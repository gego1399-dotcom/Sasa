package com.huawei.hms.hatool;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b1 implements o1 {

    /* renamed from: a, reason: collision with root package name */
    private String f34207a;

    /* renamed from: b, reason: collision with root package name */
    private String f34208b;

    /* renamed from: c, reason: collision with root package name */
    private String f34209c;

    /* renamed from: d, reason: collision with root package name */
    private String f34210d;

    /* renamed from: e, reason: collision with root package name */
    private String f34211e;

    /* renamed from: f, reason: collision with root package name */
    private String f34212f;

    @Override // com.huawei.hms.hatool.o1
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f34207a);
        jSONObject.put("eventtime", this.f34210d);
        jSONObject.put("event", this.f34208b);
        jSONObject.put("event_session_name", this.f34211e);
        jSONObject.put("first_session_event", this.f34212f);
        if (TextUtils.isEmpty(this.f34209c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.f34209c));
        return jSONObject;
    }

    public String b() {
        return this.f34210d;
    }

    public String c() {
        return this.f34207a;
    }

    public JSONObject d() {
        JSONObject a2 = a();
        a2.put("properties", n.b(this.f34209c, o0.d().a()));
        return a2;
    }

    public void e(String str) {
        this.f34212f = str;
    }

    public void f(String str) {
        this.f34211e = str;
    }

    public void a(String str) {
        this.f34209c = str;
    }

    public void b(String str) {
        this.f34208b = str;
    }

    public void c(String str) {
        this.f34210d = str;
    }

    public void d(String str) {
        this.f34207a = str;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f34208b = jSONObject.optString("event");
        this.f34209c = n.a(jSONObject.optString("properties"), o0.d().a());
        this.f34207a = jSONObject.optString("type");
        this.f34210d = jSONObject.optString("eventtime");
        this.f34211e = jSONObject.optString("event_session_name");
        this.f34212f = jSONObject.optString("first_session_event");
    }
}
