package com.huawei.hms.framework.network.grs.e;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.g.d;
import com.huawei.hms.framework.network.grs.g.g;
import com.huawei.hms.framework.network.grs.h.e;
import j0.f;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private static final String f34083e = "a";

    /* renamed from: f, reason: collision with root package name */
    private static final Map<String, Map<String, Map<String, String>>> f34084f = new ConcurrentHashMap(16);

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f34085a = new ConcurrentHashMap(16);

    /* renamed from: b, reason: collision with root package name */
    private final c f34086b;

    /* renamed from: c, reason: collision with root package name */
    private final c f34087c;

    /* renamed from: d, reason: collision with root package name */
    private final g f34088d;

    public a(c cVar, c cVar2, g gVar) {
        this.f34087c = cVar2;
        this.f34086b = cVar;
        this.f34088d = gVar;
        gVar.a(this);
    }

    public c a() {
        return this.f34086b;
    }

    public g b() {
        return this.f34088d;
    }

    public c c() {
        return this.f34087c;
    }

    public Map<String, String> a(GrsBaseInfo grsBaseInfo, String str, b bVar, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        Map<String, Map<String, Map<String, String>>> map = f34084f;
        Map<String, Map<String, String>> map2 = map.get(grsParasKey);
        if (map2 != null && !map2.isEmpty()) {
            a(grsBaseInfo, bVar, context, str);
            return map2.get(str);
        }
        Logger.i(f34083e, "Cache size is: " + map.size());
        return new HashMap();
    }

    public void b(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        String a2 = this.f34086b.a(grsParasKey, "");
        String a10 = this.f34086b.a(grsParasKey + "time", "0");
        long j10 = 0;
        if (!TextUtils.isEmpty(a10) && a10.matches("\\d+")) {
            try {
                j10 = Long.parseLong(a10);
            } catch (NumberFormatException e10) {
                Logger.w(f34083e, "convert urlParamKey from String to Long catch NumberFormatException.", e10);
            }
        }
        Map<String, Map<String, Map<String, String>>> map = f34084f;
        map.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(a2));
        Logger.i(f34083e, "Cache size is: " + map.size());
        this.f34085a.put(grsParasKey, Long.valueOf(j10));
        a(grsBaseInfo, grsParasKey, context);
    }

    public void a(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        this.f34086b.b(grsParasKey + "time", "0");
        this.f34085a.remove(grsParasKey + "time");
        Map<String, Map<String, Map<String, String>>> map = f34084f;
        map.remove(grsParasKey);
        Logger.i(f34083e, "Cache size is: " + map.size());
        this.f34088d.a(grsParasKey);
    }

    private void a(GrsBaseInfo grsBaseInfo, b bVar, Context context, String str) {
        Long l10 = this.f34085a.get(grsBaseInfo.getGrsParasKey(true, true, context));
        if (e.a(l10)) {
            bVar.a(2);
            return;
        }
        if (e.a(l10, 300000L)) {
            this.f34088d.a(new com.huawei.hms.framework.network.grs.g.j.c(grsBaseInfo, context), null, str, this.f34087c, -1);
        }
        bVar.a(1);
    }

    public void a(GrsBaseInfo grsBaseInfo, d dVar, Context context, com.huawei.hms.framework.network.grs.g.j.c cVar) {
        if (dVar.f() == 2) {
            Logger.w(f34083e, "update cache from server failed");
            return;
        }
        if (cVar.d().size() == 0) {
            String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
            if (dVar.m()) {
                f34084f.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(this.f34086b.a(grsParasKey, "")));
            } else {
                this.f34086b.b(grsParasKey, dVar.j());
                f34084f.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(dVar.j()));
            }
            if (!TextUtils.isEmpty(dVar.e())) {
                this.f34086b.b(f.h(grsParasKey, "ETag"), dVar.e());
            }
            this.f34086b.b(f.h(grsParasKey, "time"), dVar.a());
            this.f34085a.put(grsParasKey, Long.valueOf(Long.parseLong(dVar.a())));
        } else {
            this.f34086b.b("geoipCountryCode", dVar.j());
            this.f34086b.b("geoipCountryCodetime", dVar.a());
        }
        Logger.i(f34083e, "Cache size is: " + f34084f.size());
    }

    private void a(GrsBaseInfo grsBaseInfo, String str, Context context) {
        if (e.a(this.f34085a.get(str), 300000L)) {
            this.f34088d.a(new com.huawei.hms.framework.network.grs.g.j.c(grsBaseInfo, context), null, null, this.f34087c, -1);
        }
    }
}
