package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.h.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: l, reason: collision with root package name */
    private static final String f34114l = "c";

    /* renamed from: a, reason: collision with root package name */
    private final GrsBaseInfo f34115a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f34116b;

    /* renamed from: c, reason: collision with root package name */
    private final com.huawei.hms.framework.network.grs.e.a f34117c;

    /* renamed from: d, reason: collision with root package name */
    private d f34118d;

    /* renamed from: i, reason: collision with root package name */
    private final com.huawei.hms.framework.network.grs.g.j.c f34123i;

    /* renamed from: e, reason: collision with root package name */
    private final Map<String, Future<d>> f34119e = new ConcurrentHashMap(16);

    /* renamed from: f, reason: collision with root package name */
    private final List<d> f34120f = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final JSONArray f34121g = new JSONArray();

    /* renamed from: h, reason: collision with root package name */
    private final List<String> f34122h = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    private String f34124j = "";

    /* renamed from: k, reason: collision with root package name */
    private long f34125k = 1;

    public c(com.huawei.hms.framework.network.grs.g.j.c cVar, com.huawei.hms.framework.network.grs.e.a aVar) {
        this.f34123i = cVar;
        this.f34115a = cVar.b();
        this.f34116b = cVar.a();
        this.f34117c = aVar;
        b();
        c();
    }

    private d b(d dVar) {
        String str;
        String str2;
        for (Map.Entry<String, Future<d>> entry : this.f34119e.entrySet()) {
            if (dVar != null && (dVar.o() || dVar.m())) {
                break;
            }
            try {
                dVar = entry.getValue().get(40000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e10) {
                e = e10;
                str = f34114l;
                str2 = "{checkResponse} when check result, find InterruptedException, check others";
                Logger.w(str, str2, e);
            } catch (CancellationException unused) {
                Logger.i(f34114l, "{checkResponse} when check result, find CancellationException, check others");
            } catch (ExecutionException e11) {
                e = e11;
                str = f34114l;
                str2 = "{checkResponse} when check result, find ExecutionException, check others";
                Logger.w(str, str2, e);
            } catch (TimeoutException unused2) {
                Logger.w(f34114l, "{checkResponse} when check result, find TimeoutException, cancel current request task");
                if (!entry.getValue().isCancelled()) {
                    entry.getValue().cancel(true);
                }
            }
        }
        return dVar;
    }

    private void c() {
        String grsParasKey = this.f34115a.getGrsParasKey(true, true, this.f34116b);
        this.f34124j = this.f34117c.a().a(grsParasKey + "ETag", "");
    }

    private String d() {
        com.huawei.hms.framework.network.grs.f.b a2 = com.huawei.hms.framework.network.grs.f.b.a(this.f34116b.getPackageName());
        com.huawei.hms.framework.network.grs.local.model.a a10 = a2 != null ? a2.a() : null;
        if (a10 == null) {
            return "";
        }
        String a11 = a10.a();
        Logger.v(f34114l, "get appName from local assets is{%s}", a11);
        return a11;
    }

    public d a(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        if (this.f34122h.isEmpty()) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        d a2 = a(executorService, this.f34122h, str, cVar);
        Logger.i(f34114l, "use 2.0 interface return http's code is：{%d}", Integer.valueOf(a2 == null ? 0 : a2.b()));
        e.a(new ArrayList(this.f34120f), SystemClock.elapsedRealtime() - elapsedRealtime, this.f34121g, this.f34116b);
        this.f34120f.clear();
        return a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0094 A[LOOP:0: B:2:0x0004->B:13:0x0094, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.huawei.hms.framework.network.grs.g.d a(java.util.concurrent.ExecutorService r12, java.util.List<java.lang.String> r13, java.lang.String r14, com.huawei.hms.framework.network.grs.e.c r15) {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r5 = r1
        L4:
            int r0 = r13.size()
            if (r5 >= r0) goto L9a
            java.lang.Object r0 = r13.get(r5)
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L86
            com.huawei.hms.framework.network.grs.g.a r3 = new com.huawei.hms.framework.network.grs.g.a
            android.content.Context r7 = r11.f34116b
            com.huawei.hms.framework.network.grs.GrsBaseInfo r9 = r11.f34115a
            r6 = r11
            r8 = r14
            r10 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.util.concurrent.Callable r14 = r3.g()
            java.util.concurrent.Future r14 = r12.submit(r14)
            java.util.Map<java.lang.String, java.util.concurrent.Future<com.huawei.hms.framework.network.grs.g.d>> r15 = r6.f34119e
            r15.put(r4, r14)
            r15 = 1
            long r3 = r6.f34125k     // Catch: java.lang.InterruptedException -> L61 java.util.concurrent.ExecutionException -> L63 java.util.concurrent.TimeoutException -> L66 java.util.concurrent.CancellationException -> L7e
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L61 java.util.concurrent.ExecutionException -> L63 java.util.concurrent.TimeoutException -> L66 java.util.concurrent.CancellationException -> L7e
            java.lang.Object r14 = r14.get(r3, r0)     // Catch: java.lang.InterruptedException -> L61 java.util.concurrent.ExecutionException -> L63 java.util.concurrent.TimeoutException -> L66 java.util.concurrent.CancellationException -> L7e
            com.huawei.hms.framework.network.grs.g.d r14 = (com.huawei.hms.framework.network.grs.g.d) r14     // Catch: java.lang.InterruptedException -> L61 java.util.concurrent.ExecutionException -> L63 java.util.concurrent.TimeoutException -> L66 java.util.concurrent.CancellationException -> L7e
            if (r14 == 0) goto L5e
            boolean r0 = r14.o()     // Catch: java.lang.InterruptedException -> L4a java.util.concurrent.ExecutionException -> L4d java.util.concurrent.TimeoutException -> L5a java.util.concurrent.CancellationException -> L5c
            if (r0 != 0) goto L51
            boolean r0 = r14.m()     // Catch: java.lang.InterruptedException -> L4a java.util.concurrent.ExecutionException -> L4d java.util.concurrent.TimeoutException -> L5a java.util.concurrent.CancellationException -> L5c
            if (r0 == 0) goto L5e
            goto L51
        L4a:
            r0 = move-exception
            r2 = r14
            goto L6e
        L4d:
            r0 = move-exception
            r15 = r0
            r2 = r14
            goto L76
        L51:
            java.lang.String r0 = com.huawei.hms.framework.network.grs.g.c.f34114l     // Catch: java.lang.InterruptedException -> L4a java.util.concurrent.ExecutionException -> L4d java.util.concurrent.TimeoutException -> L5a java.util.concurrent.CancellationException -> L5c
            java.lang.String r2 = "grs request return body is not null and is OK."
            com.huawei.hms.framework.common.Logger.i(r0, r2)     // Catch: java.lang.InterruptedException -> L4a java.util.concurrent.ExecutionException -> L4d java.util.concurrent.TimeoutException -> L5a java.util.concurrent.CancellationException -> L5c
            r2 = r14
            goto L8a
        L5a:
            r2 = r14
            goto L66
        L5c:
            r2 = r14
            goto L7e
        L5e:
            r2 = r14
        L5f:
            r15 = r1
            goto L8a
        L61:
            r0 = move-exception
            goto L6e
        L63:
            r0 = move-exception
            r15 = r0
            goto L76
        L66:
            java.lang.String r14 = com.huawei.hms.framework.network.grs.g.c.f34114l
            java.lang.String r15 = "the wait timed out"
            com.huawei.hms.framework.common.Logger.w(r14, r15)
            goto L5f
        L6e:
            java.lang.String r14 = com.huawei.hms.framework.network.grs.g.c.f34114l
            java.lang.String r3 = "the current thread was interrupted while waiting"
            com.huawei.hms.framework.common.Logger.w(r14, r3, r0)
            goto L8a
        L76:
            java.lang.String r14 = com.huawei.hms.framework.network.grs.g.c.f34114l
            java.lang.String r0 = "the computation threw an ExecutionException"
            com.huawei.hms.framework.common.Logger.w(r14, r0, r15)
            goto L5f
        L7e:
            java.lang.String r14 = com.huawei.hms.framework.network.grs.g.c.f34114l
            java.lang.String r0 = "{requestServer} the computation was cancelled"
            com.huawei.hms.framework.common.Logger.i(r14, r0)
            goto L8a
        L86:
            r6 = r11
            r8 = r14
            r10 = r15
            goto L5f
        L8a:
            if (r15 == 0) goto L94
            java.lang.String r12 = com.huawei.hms.framework.network.grs.g.c.f34114l
            java.lang.String r13 = "needBreak is true so need break current circulation"
            com.huawei.hms.framework.common.Logger.v(r12, r13)
            goto L9b
        L94:
            int r5 = r5 + 1
            r14 = r8
            r15 = r10
            goto L4
        L9a:
            r6 = r11
        L9b:
            com.huawei.hms.framework.network.grs.g.d r12 = r11.b(r2)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.g.c.a(java.util.concurrent.ExecutorService, java.util.List, java.lang.String, com.huawei.hms.framework.network.grs.e.c):com.huawei.hms.framework.network.grs.g.d");
    }

    private void b() {
        com.huawei.hms.framework.network.grs.g.j.d a2 = com.huawei.hms.framework.network.grs.g.i.a.a(this.f34116b);
        if (a2 == null) {
            Logger.w(f34114l, "g*s***_se****er_conf*** maybe has a big error");
            return;
        }
        a(a2);
        List<String> a10 = a2.a();
        if (a10 == null || a10.size() <= 0) {
            Logger.v(f34114l, "maybe grs_base_url config with [],please check.");
            return;
        }
        if (a10.size() > 10) {
            throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
        }
        String b7 = a2.b();
        if (a10.size() > 0) {
            for (String str : a10) {
                if (str.startsWith("https://")) {
                    a(b7, str);
                } else {
                    Logger.w(f34114l, "grs server just support https scheme url,please check.");
                }
            }
        }
        Logger.v(f34114l, "request to GRS server url is {%s}", this.f34122h);
    }

    public String a() {
        return this.f34124j;
    }

    public synchronized void a(d dVar) {
        try {
            this.f34120f.add(dVar);
            d dVar2 = this.f34118d;
            if (dVar2 == null || (!dVar2.o() && !this.f34118d.m())) {
                if (dVar.n()) {
                    Logger.i(f34114l, "GRS server open 503 limiting strategy.");
                    com.huawei.hms.framework.network.grs.h.d.a(this.f34115a.getGrsParasKey(true, true, this.f34116b), new d.a(dVar.k(), SystemClock.elapsedRealtime()));
                    return;
                }
                if (dVar.m()) {
                    Logger.i(f34114l, "GRS server open 304 Not Modified.");
                }
                if (!dVar.o() && !dVar.m()) {
                    Logger.v(f34114l, "grsResponseResult has exception so need return");
                    return;
                }
                this.f34118d = dVar;
                this.f34117c.a(this.f34115a, dVar, this.f34116b, this.f34123i);
                for (Map.Entry<String, Future<d>> entry : this.f34119e.entrySet()) {
                    if (!entry.getKey().equals(dVar.l()) && !entry.getValue().isCancelled()) {
                        Logger.i(f34114l, "future cancel");
                        entry.getValue().cancel(true);
                    }
                }
                return;
            }
            Logger.v(f34114l, "grsResponseResult is ok");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void a(com.huawei.hms.framework.network.grs.g.j.d dVar) {
    }

    private void a(String str, String str2) {
        StringBuilder o3 = j0.f.o(str2, str);
        String grsReqParamJoint = this.f34115a.getGrsReqParamJoint(false, false, d(), this.f34116b);
        if (!TextUtils.isEmpty(grsReqParamJoint)) {
            o3.append("?");
            o3.append(grsReqParamJoint);
        }
        this.f34122h.add(o3.toString());
    }
}
