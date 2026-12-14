package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.g.g;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private static final String f34049e = "a";

    /* renamed from: a, reason: collision with root package name */
    private final GrsBaseInfo f34050a;

    /* renamed from: b, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.a f34051b;

    /* renamed from: c, reason: collision with root package name */
    private g f34052c;

    /* renamed from: d, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.c f34053d;

    /* renamed from: com.huawei.hms.framework.network.grs.a$a, reason: collision with other inner class name */
    public static class C0005a implements com.huawei.hms.framework.network.grs.b {

        /* renamed from: a, reason: collision with root package name */
        String f34054a;

        /* renamed from: b, reason: collision with root package name */
        Map<String, String> f34055b;

        /* renamed from: c, reason: collision with root package name */
        IQueryUrlsCallBack f34056c;

        /* renamed from: d, reason: collision with root package name */
        Context f34057d;

        /* renamed from: e, reason: collision with root package name */
        GrsBaseInfo f34058e;

        /* renamed from: f, reason: collision with root package name */
        com.huawei.hms.framework.network.grs.e.a f34059f;

        public C0005a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
            this.f34054a = str;
            this.f34055b = map;
            this.f34056c = iQueryUrlsCallBack;
            this.f34057d = context;
            this.f34058e = grsBaseInfo;
            this.f34059f = aVar;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            Map<String, String> map = this.f34055b;
            if (map != null && !map.isEmpty()) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.f34054a, StringUtils.anonymizeMessage(new JSONObject(this.f34055b).toString()));
                this.f34056c.onCallBackSuccess(this.f34055b);
                return;
            }
            if (this.f34055b != null) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", this.f34054a);
                this.f34056c.onCallBackFail(-3);
                return;
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
            Map<String, String> a2 = com.huawei.hms.framework.network.grs.f.b.a(this.f34057d.getPackageName()).a(this.f34057d, this.f34059f, this.f34058e, this.f34054a, true);
            if (a2 == null || a2.isEmpty()) {
                Logger.e(a.f34049e, "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", this.f34054a);
            }
            if (a2 == null) {
                a2 = new ConcurrentHashMap<>();
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.f34054a, StringUtils.anonymizeMessage(new JSONObject(a2).toString()));
            this.f34056c.onCallBackSuccess(a2);
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(com.huawei.hms.framework.network.grs.g.d dVar) {
            String j10 = dVar.j();
            Map<String, String> a2 = a.a(j10, this.f34054a);
            if (!a2.isEmpty()) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls: Get URL from Current Called GRS Server Return [%s] Urls: %s", this.f34054a, StringUtils.anonymizeMessage(new JSONObject(a2).toString()));
                this.f34056c.onCallBackSuccess(a2);
                return;
            }
            Map<String, String> map = this.f34055b;
            if (map != null && !map.isEmpty()) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls: Return [%s][%s] Url: %s", this.f34054a, StringUtils.anonymizeMessage(new JSONObject(this.f34055b).toString()));
                this.f34056c.onCallBackSuccess(this.f34055b);
                return;
            }
            if (this.f34055b != null) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", this.f34054a);
                this.f34056c.onCallBackFail(-5);
                return;
            }
            if (!TextUtils.isEmpty(j10)) {
                Logger.e(a.f34049e, "The serviceName[%s] is not configured on the GRS server.", this.f34054a);
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
            Map<String, String> a10 = com.huawei.hms.framework.network.grs.f.b.a(this.f34057d.getPackageName()).a(this.f34057d, this.f34059f, this.f34058e, this.f34054a, true);
            if (a10 == null || a10.isEmpty()) {
                Logger.e(a.f34049e, "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", this.f34054a);
            }
            if (a10 == null) {
                a10 = new ConcurrentHashMap<>();
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", this.f34054a, StringUtils.anonymizeMessage(new JSONObject(a10).toString()));
            this.f34056c.onCallBackSuccess(a10);
        }
    }

    public static class b implements com.huawei.hms.framework.network.grs.b {

        /* renamed from: a, reason: collision with root package name */
        String f34060a;

        /* renamed from: b, reason: collision with root package name */
        String f34061b;

        /* renamed from: c, reason: collision with root package name */
        IQueryUrlCallBack f34062c;

        /* renamed from: d, reason: collision with root package name */
        String f34063d;

        /* renamed from: e, reason: collision with root package name */
        Context f34064e;

        /* renamed from: f, reason: collision with root package name */
        GrsBaseInfo f34065f;

        /* renamed from: g, reason: collision with root package name */
        com.huawei.hms.framework.network.grs.e.a f34066g;

        public b(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, String str3, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
            this.f34060a = str;
            this.f34061b = str2;
            this.f34062c = iQueryUrlCallBack;
            this.f34063d = str3;
            this.f34064e = context;
            this.f34065f = grsBaseInfo;
            this.f34066g = aVar;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            if (!TextUtils.isEmpty(this.f34063d)) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.f34060a, this.f34061b, StringUtils.anonymizeMessage(this.f34063d));
                this.f34062c.onCallBackSuccess(this.f34063d);
                return;
            }
            if (!TextUtils.isEmpty(this.f34063d)) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", this.f34060a, this.f34061b);
                this.f34062c.onCallBackFail(-3);
                return;
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
            String a2 = com.huawei.hms.framework.network.grs.f.b.a(this.f34064e.getPackageName()).a(this.f34064e, this.f34066g, this.f34065f, this.f34060a, this.f34061b, true);
            if (a2 == null || a2.isEmpty()) {
                Logger.e(a.f34049e, "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", this.f34060a, this.f34061b);
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.f34060a, this.f34061b, StringUtils.anonymizeMessage(a2));
            this.f34062c.onCallBackSuccess(a2);
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(com.huawei.hms.framework.network.grs.g.d dVar) {
            String j10 = dVar.j();
            Map<String, String> a2 = a.a(j10, this.f34060a);
            if (a2.containsKey(this.f34061b)) {
                String str = a.f34049e;
                String str2 = this.f34060a;
                String str3 = this.f34061b;
                Logger.i(str, "GrsClientManager.ayncGetGrsUrl: Get URL from Current Called GRS Server, Return [%s][%s] Url: %s", str2, str3, StringUtils.anonymizeMessage(a2.get(str3)));
                this.f34062c.onCallBackSuccess(a2.get(this.f34061b));
                return;
            }
            if (!TextUtils.isEmpty(this.f34063d)) {
                String str4 = a.f34049e;
                String str5 = this.f34060a;
                String str6 = this.f34061b;
                Logger.i(str4, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", str5, str6, StringUtils.anonymizeMessage(a2.get(str6)));
                this.f34062c.onCallBackSuccess(this.f34063d);
                return;
            }
            if (!TextUtils.isEmpty(this.f34063d)) {
                Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", this.f34060a, this.f34061b);
                this.f34062c.onCallBackFail(-5);
                return;
            }
            if (!TextUtils.isEmpty(j10)) {
                Logger.e(a.f34049e, "The serviceName[%s][%s] is not configured on the GRS server.", this.f34060a, this.f34061b);
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
            String a10 = com.huawei.hms.framework.network.grs.f.b.a(this.f34064e.getPackageName()).a(this.f34064e, this.f34066g, this.f34065f, this.f34060a, this.f34061b, true);
            if (a10 == null || a10.isEmpty()) {
                Logger.e(a.f34049e, "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", this.f34060a, this.f34061b);
            }
            Logger.i(a.f34049e, "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", this.f34060a, this.f34061b, StringUtils.anonymizeMessage(a10));
            this.f34062c.onCallBackSuccess(a10);
        }
    }

    public a(GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar, g gVar, com.huawei.hms.framework.network.grs.e.c cVar) {
        this.f34050a = grsBaseInfo;
        this.f34051b = aVar;
        this.f34052c = gVar;
        this.f34053d = cVar;
    }

    public static CountryCodeBean a(Context context, boolean z5) {
        return new CountryCodeBean(context, z5);
    }

    public String a(Context context, String str, int i10) {
        com.huawei.hms.framework.network.grs.g.d a2 = this.f34052c.a(new com.huawei.hms.framework.network.grs.g.j.c(this.f34050a, context), str, this.f34053d, i10);
        return a2 == null ? "" : a2.m() ? this.f34051b.a().a(this.f34050a.getGrsParasKey(true, true, context), "") : a2.j();
    }

    public String a(String str, String str2, Context context, int i10) {
        String str3;
        String str4;
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        String str5 = a(str, bVar, context).get(str2);
        if (bVar.a() && !TextUtils.isEmpty(str5)) {
            Logger.i(f34049e, "GrsClientManager.synGetGrsUrl: Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(str5));
            return str5;
        }
        String a2 = a(context, str, i10);
        String str6 = a(a2, str).get(str2);
        if (!TextUtils.isEmpty(str6)) {
            Logger.i(f34049e, "GrsClientManager.synGetGrsUrl: Get URL from Current Called GRS Server, Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(str6));
            return str6;
        }
        if (TextUtils.isEmpty(str5)) {
            if (!TextUtils.isEmpty(a2)) {
                Logger.e(f34049e, "The serviceName[%s][%s] is not configured on the GRS server.", str, str2);
            }
            String str7 = f34049e;
            Logger.i(str7, "GrsClientManager.synGetGrsUrl: Get URL from Local JSON File.");
            str3 = str;
            str4 = str2;
            str5 = com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName()).a(context, this.f34051b, this.f34050a, str3, str4, true);
            if (str5 == null || str5.isEmpty()) {
                Logger.e(str7, "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", str3, str4);
            }
        } else {
            str3 = str;
            str4 = str2;
        }
        Logger.i(f34049e, "GrsClientManager.synGetGrsUrl: Return [%s][%s] Url: %s", str3, str4, StringUtils.anonymizeMessage(str5));
        return str5;
    }

    public static Map<String, Map<String, String>> a(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        if (TextUtils.isEmpty(str)) {
            Logger.v(f34049e, "isSpExpire jsonValue is null.");
            return concurrentHashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (!TextUtils.isEmpty(next)) {
                    concurrentHashMap.put(next, a(jSONObject2));
                }
            }
            return concurrentHashMap;
        } catch (JSONException e10) {
            Logger.w(f34049e, "getServicesUrlsMap occur a JSONException: %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return concurrentHashMap;
        }
    }

    public Map<String, String> a(String str, Context context, int i10) {
        String str2;
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> a2 = a(str, bVar, context);
        if (bVar.a() && !a2.isEmpty()) {
            Logger.i(f34049e, "Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(a2).toString()));
            return a2;
        }
        String a10 = a(context, str, i10);
        Map<String, String> a11 = a(a10, str);
        if (!a11.isEmpty()) {
            Logger.i(f34049e, "GrsClientManager.synGetGrsUrls: Get URL from Current Called GRS Server Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(a11).toString()));
            return a11;
        }
        if (a2.isEmpty()) {
            if (!TextUtils.isEmpty(a10)) {
                Logger.e(f34049e, "The serviceName[%s] is not configured on the GRS server.", str);
            }
            String str3 = f34049e;
            Logger.i(str3, "GrsClientManager.synGetGrsUrls: Get URL from Local JSON File.");
            str2 = str;
            a2 = com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName()).a(context, this.f34051b, this.f34050a, str2, true);
            if (a2 == null || a2.isEmpty()) {
                Logger.e(str3, "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", str2);
            }
        } else {
            str2 = str;
        }
        Logger.i(f34049e, "GrsClientManager.synGetGrsUrls: Return [%s] Urls: %s", str2, StringUtils.anonymizeMessage(a2 != null ? new JSONObject(a2).toString() : ""));
        return a2;
    }

    private Map<String, String> a(String str, com.huawei.hms.framework.network.grs.e.b bVar, Context context) {
        Map<String, String> a2 = this.f34051b.a(this.f34050a, str, bVar, context);
        if (a2 != null && !a2.isEmpty()) {
            Logger.i(f34049e, "GrsClientManager.getUrlsLocal: Get URL from GRS Server Cache");
            return a2;
        }
        Map<String, String> a10 = com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName()).a(context, this.f34051b, this.f34050a, str, false);
        Logger.i(f34049e, "GrsClientManager.getUrlsLocal: Get URL from Local JSON File");
        return a10 != null ? a10 : new HashMap();
    }

    public static Map<String, String> a(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.w(f34049e, "isSpExpire jsonValue from server is null.");
            return hashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has(str2) ? jSONObject.getJSONObject(str2) : null;
            if (jSONObject2 == null) {
                Logger.w(f34049e, "getServiceNameUrls: paser null from server json data by {%s}.", str2);
                return hashMap;
            }
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject2.get(next).toString());
            }
            return hashMap;
        } catch (JSONException e10) {
            Logger.w(f34049e, "Method{getServiceNameUrls} query url from SP occur an JSONException: %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return hashMap;
        }
    }

    public static Map<String, String> a(JSONObject jSONObject) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String obj = jSONObject.get(next).toString();
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(obj)) {
                    concurrentHashMap.put(next, obj);
                }
            }
            return concurrentHashMap;
        } catch (JSONException e10) {
            Logger.w(f34049e, "getServiceUrls occur a JSONException: %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return concurrentHashMap;
        }
    }

    public void a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, int i10) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> a2 = a(str, bVar, context);
        if (!bVar.a()) {
            this.f34052c.a(new com.huawei.hms.framework.network.grs.g.j.c(this.f34050a, context), new C0005a(str, a2, iQueryUrlsCallBack, context, this.f34050a, this.f34051b), str, this.f34053d, i10);
        } else if (a2.isEmpty()) {
            Logger.i(f34049e, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", str);
            iQueryUrlsCallBack.onCallBackFail(-5);
        } else {
            String str2 = f34049e;
            Logger.i(str2, "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(a2).toString()));
            Logger.i(str2, "ayncGetGrsUrls: %s", StringUtils.anonymizeMessage(new JSONObject(a2).toString()));
            iQueryUrlsCallBack.onCallBackSuccess(a2);
        }
    }

    public void a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, Context context, int i10) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        String str3 = a(str, bVar, context).get(str2);
        if (!bVar.a()) {
            this.f34052c.a(new com.huawei.hms.framework.network.grs.g.j.c(this.f34050a, context), new b(str, str2, iQueryUrlCallBack, str3, context, this.f34050a, this.f34051b), str, this.f34053d, i10);
        } else if (TextUtils.isEmpty(str3)) {
            Logger.i(f34049e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", str, str2);
            iQueryUrlCallBack.onCallBackFail(-5);
        } else {
            Logger.i(f34049e, "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(str3));
            iQueryUrlCallBack.onCallBackSuccess(str3);
        }
    }
}
