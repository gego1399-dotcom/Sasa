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
public class h1 implements o1 {

    /* renamed from: a, reason: collision with root package name */
    private List<b1> f34252a;

    /* renamed from: b, reason: collision with root package name */
    private k0 f34253b;

    /* renamed from: c, reason: collision with root package name */
    private t0 f34254c;

    /* renamed from: d, reason: collision with root package name */
    private o1 f34255d;

    /* renamed from: e, reason: collision with root package name */
    private String f34256e = "";

    /* renamed from: f, reason: collision with root package name */
    private String f34257f;

    public h1(String str) {
        this.f34257f = str;
    }

    @Override // com.huawei.hms.hatool.o1
    public JSONObject a() {
        String str;
        List<b1> list = this.f34252a;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f34253b == null || this.f34254c == null || this.f34255d == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", this.f34253b.a());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject a2 = this.f34255d.a();
            a2.put("properties", this.f34254c.a());
            try {
                a2.put("events_global_properties", new JSONObject(this.f34256e));
            } catch (JSONException unused) {
                a2.put("events_global_properties", this.f34256e);
            }
            jSONObject2.put("events_common", a2);
            JSONArray jSONArray = new JSONArray();
            Iterator<b1> it = this.f34252a.iterator();
            while (it.hasNext()) {
                JSONObject a10 = it.next().a();
                if (a10 != null) {
                    jSONArray.put(a10);
                } else {
                    v.e("hmsSdk", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put("events", jSONArray);
            try {
                String a11 = n.a(k1.a(jSONObject2.toString().getBytes(Constants.ENCODING)), this.f34257f);
                if (TextUtils.isEmpty(a11)) {
                    v.e("hmsSdk", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put("event", a11);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        v.e("hmsSdk", str);
        return null;
    }

    public void a(k0 k0Var) {
        this.f34253b = k0Var;
    }

    public void a(l lVar) {
        this.f34255d = lVar;
    }

    public void a(t0 t0Var) {
        this.f34254c = t0Var;
    }

    public void a(String str) {
        if (str != null) {
            this.f34256e = str;
        }
    }

    public void a(List<b1> list) {
        this.f34252a = list;
    }
}
