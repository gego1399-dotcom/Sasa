package com.huawei.hms.hatool;

import android.content.Context;
import android.util.Pair;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class v0 implements g {

    /* renamed from: a, reason: collision with root package name */
    private Context f34364a = q0.i();

    /* renamed from: b, reason: collision with root package name */
    private String f34365b;

    /* renamed from: c, reason: collision with root package name */
    private String f34366c;

    /* renamed from: d, reason: collision with root package name */
    private String f34367d;

    public v0(String str, String str2, String str3) {
        this.f34365b = str;
        this.f34366c = str2;
        this.f34367d = str3;
    }

    private void a(String str, List<b1> list) {
        Pair<String, String> a2 = n1.a(str);
        new u(list, (String) a2.first, (String) a2.second, this.f34367d).a();
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, List<b1>> a2;
        v.c("hmsSdk", "eventReportTask is running");
        boolean a10 = c0.a(this.f34364a);
        if (a10) {
            v.c("hmsSdk", "workKey is refresh,begin report all data");
            this.f34366c = "alltype";
        }
        try {
            try {
                a2 = c1.a(this.f34364a, this.f34365b, this.f34366c);
            } catch (IllegalArgumentException e10) {
                v.e("hmsSdk", "readEventRecords handData IllegalArgumentException:" + e10.getMessage());
                if ("alltype".equals(this.f34366c)) {
                    d.a(this.f34364a, "stat_v2_1", new String[0]);
                    d.a(this.f34364a, "cached_v2_1", new String[0]);
                } else {
                    String a11 = n1.a(this.f34365b, this.f34366c);
                    d.a(this.f34364a, "stat_v2_1", a11);
                    d.a(this.f34364a, "cached_v2_1", a11);
                }
            } catch (Exception e11) {
                v.e("hmsSdk", "readEventRecords handData Exception:" + e11.getMessage());
                if ("alltype".equals(this.f34366c)) {
                    d.a(this.f34364a, "stat_v2_1", new String[0]);
                    d.a(this.f34364a, "cached_v2_1", new String[0]);
                } else {
                    String a12 = n1.a(this.f34365b, this.f34366c);
                    d.a(this.f34364a, "stat_v2_1", a12);
                    d.a(this.f34364a, "cached_v2_1", a12);
                }
            }
            if (a2.size() == 0) {
                v.b("hmsSdk", "no have events to report: tag:%s : type:%s", this.f34365b, this.f34366c);
                if ("alltype".equals(this.f34366c)) {
                    d.a(this.f34364a, "stat_v2_1", new String[0]);
                    d.a(this.f34364a, "cached_v2_1", new String[0]);
                    return;
                } else {
                    String a13 = n1.a(this.f34365b, this.f34366c);
                    d.a(this.f34364a, "stat_v2_1", a13);
                    d.a(this.f34364a, "cached_v2_1", a13);
                    return;
                }
            }
            for (Map.Entry<String, List<b1>> entry : a2.entrySet()) {
                a(entry.getKey(), entry.getValue());
            }
            if ("alltype".equals(this.f34366c)) {
                d.a(this.f34364a, "stat_v2_1", new String[0]);
                d.a(this.f34364a, "cached_v2_1", new String[0]);
            } else {
                String a14 = n1.a(this.f34365b, this.f34366c);
                d.a(this.f34364a, "stat_v2_1", a14);
                d.a(this.f34364a, "cached_v2_1", a14);
            }
            if (a10) {
                v.c("hmsSdk", "refresh local key");
                o0.d().b();
            }
        } catch (Throwable th2) {
            if ("alltype".equals(this.f34366c)) {
                d.a(this.f34364a, "stat_v2_1", new String[0]);
                d.a(this.f34364a, "cached_v2_1", new String[0]);
            } else {
                String a15 = n1.a(this.f34365b, this.f34366c);
                d.a(this.f34364a, "stat_v2_1", a15);
                d.a(this.f34364a, "cached_v2_1", a15);
            }
            throw th2;
        }
    }
}
