package com.huawei.hms.hatool;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class d1 implements g {

    /* renamed from: a, reason: collision with root package name */
    private String f34218a;

    /* renamed from: b, reason: collision with root package name */
    private String f34219b;

    /* renamed from: c, reason: collision with root package name */
    private String f34220c;

    /* renamed from: d, reason: collision with root package name */
    private List<b1> f34221d;

    public d1(List<b1> list, String str, String str2, String str3) {
        this.f34218a = str;
        this.f34219b = str2;
        this.f34220c = str3;
        this.f34221d = list;
    }

    private void a() {
        d.a(q0.i(), "backup_event", n1.a(this.f34218a, this.f34220c, this.f34219b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<b1> list = this.f34221d;
        if (list == null || list.size() == 0) {
            v.d("hmsSdk", "failed events is empty");
            return;
        }
        if (c0.a(q0.i(), "cached_v2_1", q0.k() * 1048576)) {
            v.e("hmsSdk", "The cacheFile is full,Can not writing data! reqID:" + this.f34219b);
            return;
        }
        String a2 = n1.a(this.f34218a, this.f34220c);
        List<b1> list2 = c1.b(q0.i(), "cached_v2_1", a2).get(a2);
        if (list2 != null && list2.size() != 0) {
            this.f34221d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<b1> it = this.f34221d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().d());
            } catch (JSONException unused) {
                v.e("hmsSdk", "event to json error");
            }
        }
        String jSONArray2 = jSONArray.toString();
        if (jSONArray2.length() > q0.h() * 1048576) {
            v.e("hmsSdk", "this failed data is too long,can not writing it");
            this.f34221d = null;
            return;
        }
        v.d("hmsSdk", "data send failed, write to cache file...reqID:" + this.f34219b);
        d.b(q0.i(), "cached_v2_1", a2, jSONArray2);
        a();
    }
}
