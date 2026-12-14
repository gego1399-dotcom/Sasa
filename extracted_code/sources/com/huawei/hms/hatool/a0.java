package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a0 implements g {

    /* renamed from: a, reason: collision with root package name */
    private Context f34186a = q0.i();

    /* renamed from: b, reason: collision with root package name */
    private String f34187b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f34188c;

    /* renamed from: d, reason: collision with root package name */
    private String f34189d;

    /* renamed from: e, reason: collision with root package name */
    private String f34190e;

    /* renamed from: f, reason: collision with root package name */
    private String f34191f;

    /* renamed from: g, reason: collision with root package name */
    private String f34192g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f34193h;

    public a0(String str, JSONObject jSONObject, String str2, String str3, long j10) {
        this.f34187b = str;
        this.f34188c = jSONObject;
        this.f34189d = str2;
        this.f34190e = str3;
        this.f34191f = String.valueOf(j10);
        if (z.i(str2, "oper")) {
            p0 a2 = y.a().a(str2, j10);
            this.f34192g = a2.a();
            this.f34193h = Boolean.valueOf(a2.b());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        v.c("hmsSdk", "Begin to run EventRecordTask...");
        int h6 = q0.h();
        int k10 = a1.k(this.f34189d, this.f34190e);
        if (c0.a(this.f34186a, "stat_v2_1", h6 * 1048576)) {
            v.c("hmsSdk", "stat sp file reach max limited size, discard new event");
            e.a().a("", "alltype");
            return;
        }
        b1 b1Var = new b1();
        b1Var.b(this.f34187b);
        b1Var.a(this.f34188c.toString());
        b1Var.d(this.f34190e);
        b1Var.c(this.f34191f);
        b1Var.f(this.f34192g);
        Boolean bool = this.f34193h;
        b1Var.e(bool == null ? null : String.valueOf(bool));
        try {
            JSONObject d7 = b1Var.d();
            String a2 = n1.a(this.f34189d, this.f34190e);
            String a10 = d.a(this.f34186a, "stat_v2_1", a2, "");
            try {
                jSONArray = !TextUtils.isEmpty(a10) ? new JSONArray(a10) : new JSONArray();
            } catch (JSONException unused) {
                v.d("hmsSdk", "Cached data corrupted: stat_v2_1");
                jSONArray = new JSONArray();
            }
            jSONArray.put(d7);
            d.b(this.f34186a, "stat_v2_1", a2, jSONArray.toString());
            if (jSONArray.toString().length() > k10 * 1024) {
                e.a().a(this.f34189d, this.f34190e);
            }
        } catch (JSONException unused2) {
            v.e("hmsSdk", "eventRecord toJson error! The record failed.");
        }
    }
}
