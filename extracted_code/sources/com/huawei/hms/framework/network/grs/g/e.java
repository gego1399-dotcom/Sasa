package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class e {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f34139a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f34140b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ JSONArray f34141c;

        public a(long j10, ArrayList arrayList, JSONArray jSONArray) {
            this.f34139a = j10;
            this.f34140b = arrayList;
            this.f34141c = jSONArray;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.huawei.hms.framework.network.grs.g.j.a aVar = new com.huawei.hms.framework.network.grs.g.j.a();
            aVar.put("total_time", this.f34139a);
            Iterator it = this.f34140b.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.o() || dVar.m()) {
                    aVar.put(e.b(dVar));
                    it.remove();
                    break;
                }
            }
            if (this.f34140b.size() > 0) {
                d dVar2 = (d) j0.f.d(1, this.f34140b);
                aVar.put(e.b(dVar2));
                this.f34140b.remove(dVar2);
            }
            if (this.f34140b.size() > 0) {
                Iterator it2 = this.f34140b.iterator();
                while (it2.hasNext()) {
                    this.f34141c.put(new JSONObject(e.b((d) it2.next())));
                }
            }
            if (this.f34141c.length() > 0) {
                aVar.put("failed_info", this.f34141c.toString());
            }
            Logger.d("HaReportHelper", "grssdk report data to aiops is: %s", new JSONObject(aVar.get()));
            HianalyticsHelper.getInstance().onEvent(aVar.get(), "grs_request");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LinkedHashMap<String, String> b(d dVar) {
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        Exception d7 = dVar.d();
        if (d7 != null) {
            linkedHashMapPack.put("error_code", ExceptionCode.getErrorCodeFromException(d7));
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, d7.getClass().getSimpleName());
            linkedHashMapPack.put("message", StringUtils.anonymizeMessage(d7.getMessage()));
        } else {
            linkedHashMapPack.put("error_code", dVar.b());
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, dVar.c());
        }
        try {
            linkedHashMapPack.put("domain", new URL(dVar.l()).getHost());
        } catch (MalformedURLException e10) {
            Logger.w("HaReportHelper", "report host MalformedURLException", e10);
        }
        linkedHashMapPack.put("req_start_time", dVar.h());
        linkedHashMapPack.put("req_end_time", dVar.g());
        linkedHashMapPack.put("req_total_time", dVar.i());
        return linkedHashMapPack.getAll();
    }

    public static void a(ArrayList<d> arrayList, long j10, JSONArray jSONArray, Context context) {
        if (context == null || arrayList == null || arrayList.size() <= 0 || !HianalyticsHelper.getInstance().isEnableReport(context)) {
            return;
        }
        HianalyticsHelper.getInstance().getReportExecutor().submit(new a(j10, arrayList, jSONArray));
    }
}
