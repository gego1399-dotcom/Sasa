package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class l0 {

    /* renamed from: a, reason: collision with root package name */
    private String f34292a;

    /* renamed from: b, reason: collision with root package name */
    private String f34293b;

    /* renamed from: c, reason: collision with root package name */
    private String f34294c;

    /* renamed from: d, reason: collision with root package name */
    private List<b1> f34295d;

    /* renamed from: e, reason: collision with root package name */
    private String f34296e;

    public l0(String str, String str2, String str3, List<b1> list, String str4) {
        this.f34292a = str;
        this.f34293b = str2;
        this.f34294c = str3;
        this.f34295d = list;
        this.f34296e = str4;
    }

    private String a(String str, String str2) {
        String str3;
        String f6 = a1.f(str, str2);
        if (TextUtils.isEmpty(f6)) {
            v.a("hmsSdk", "No report address,TAG : %s,TYPE: %s ", str, str2);
            return "";
        }
        if ("oper".equals(str2)) {
            str3 = "{url}/common/hmshioperqrt";
        } else if ("maint".equals(str2)) {
            str3 = "{url}/common/hmshimaintqrt";
        } else {
            if (!"diffprivacy".equals(str2)) {
                return "";
            }
            str3 = "{url}/common/common2";
        }
        return str3.replace("{url}", f6);
    }

    private void b() {
        if (c0.a(q0.i(), "backup_event", 5242880)) {
            v.d("hmsSdk", "backup file reach max limited size, discard new event ");
            return;
        }
        JSONArray c2 = c();
        String a2 = n1.a(this.f34292a, this.f34293b, this.f34296e);
        v.c("hmsSdk", "Update data cached into backup,spKey: " + a2);
        d.b(q0.i(), "backup_event", a2, c2.toString());
    }

    private JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        Iterator<b1> it = this.f34295d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().d());
            } catch (JSONException unused) {
                v.c("hmsSdk", "handleEvents: json error,Abandon this data");
            }
        }
        return jSONArray;
    }

    private h1 d() {
        return k.a(this.f34295d, this.f34292a, this.f34293b, this.f34296e, this.f34294c);
    }

    public void a() {
        String a2 = a(this.f34292a, this.f34293b);
        if (TextUtils.isEmpty(a2) && !"preins".equals(this.f34293b)) {
            v.e("hmsSdk", "collectUrl is empty");
            return;
        }
        if (!"_hms_config_tag".equals(this.f34292a) && !"_openness_config_tag".equals(this.f34292a)) {
            b();
        }
        h1 d7 = d();
        if (d7 == null) {
            b0.c().a(new d1(this.f34295d, this.f34292a, this.f34296e, this.f34293b));
            return;
        }
        byte[] a10 = a(d7);
        if (a10.length == 0) {
            v.e("hmsSdk", "request body is empty");
        } else {
            b0.b().a(new f(a10, a2, this.f34292a, this.f34293b, this.f34296e, this.f34295d));
        }
    }

    private byte[] a(h1 h1Var) {
        String str;
        try {
            JSONObject a2 = h1Var.a();
            if (a2 != null) {
                return k1.a(a2.toString().getBytes(Constants.ENCODING));
            }
            v.e("hmsSdk", "uploadEvents is null");
            return new byte[0];
        } catch (UnsupportedEncodingException unused) {
            str = "sendData(): getBytes - Unsupported coding format!!";
            v.e("hmsSdk", str);
            return new byte[0];
        } catch (JSONException unused2) {
            str = "uploadEvents to json error";
            v.e("hmsSdk", str);
            return new byte[0];
        }
    }
}
