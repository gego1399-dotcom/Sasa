package com.huawei.hms.framework.network.grs.g.j;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final GrsBaseInfo f34162a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f34163b;

    /* renamed from: c, reason: collision with root package name */
    private final Set<String> f34164c = new HashSet();

    public c(GrsBaseInfo grsBaseInfo, Context context) {
        this.f34162a = grsBaseInfo;
        this.f34163b = context;
    }

    private String e() {
        Set<String> b7 = com.huawei.hms.framework.network.grs.f.b.a(this.f34163b.getPackageName()).b();
        if (b7.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = b7.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("services", jSONArray);
            Logger.i("GrsRequestInfo", "post service list is:%s", jSONObject.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    private String f() {
        Logger.v("GrsRequestInfo", "getGeoipService enter");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f34164c.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("services", jSONArray);
            Logger.v("GrsRequestInfo", "post query service list is:%s", jSONObject.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public Context a() {
        return this.f34163b;
    }

    public GrsBaseInfo b() {
        return this.f34162a;
    }

    public String c() {
        return this.f34164c.size() == 0 ? e() : f();
    }

    public Set<String> d() {
        return this.f34164c;
    }

    public void a(String str) {
        this.f34164c.add(str);
    }
}
