package com.huawei.hms.framework.network.grs;

import A.B;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.g.g;
import com.huawei.hms.framework.network.grs.g.h;
import j0.f;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: i, reason: collision with root package name */
    private static final String f34067i = "c";

    /* renamed from: j, reason: collision with root package name */
    private static final ExecutorService f34068j = ExecutorsUtils.newSingleThreadExecutor("GRS_GrsClient-Init");

    /* renamed from: k, reason: collision with root package name */
    private static long f34069k = 0;

    /* renamed from: a, reason: collision with root package name */
    private GrsBaseInfo f34070a;

    /* renamed from: b, reason: collision with root package name */
    private Context f34071b;

    /* renamed from: c, reason: collision with root package name */
    private g f34072c;

    /* renamed from: d, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.a f34073d;

    /* renamed from: e, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.c f34074e;

    /* renamed from: f, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.c f34075f;

    /* renamed from: g, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.a f34076g;

    /* renamed from: h, reason: collision with root package name */
    private FutureTask<Boolean> f34077h;

    public class a implements Callable<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f34078a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ GrsBaseInfo f34079b;

        public a(Context context, GrsBaseInfo grsBaseInfo) {
            this.f34078a = context;
            this.f34079b = grsBaseInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            c.this.f34072c = new g();
            c.this.f34074e = new com.huawei.hms.framework.network.grs.e.c(this.f34078a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_conf_");
            c.this.f34075f = new com.huawei.hms.framework.network.grs.e.c(this.f34078a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_services_");
            c cVar = c.this;
            cVar.f34073d = new com.huawei.hms.framework.network.grs.e.a(cVar.f34074e, c.this.f34075f, c.this.f34072c);
            c cVar2 = c.this;
            cVar2.f34076g = new com.huawei.hms.framework.network.grs.a(cVar2.f34070a, c.this.f34073d, c.this.f34072c, c.this.f34075f);
            if (com.huawei.hms.framework.network.grs.f.b.a(this.f34078a.getPackageName()) == null) {
                new com.huawei.hms.framework.network.grs.f.b(this.f34078a, true);
            }
            String c2 = new com.huawei.hms.framework.network.grs.g.j.c(this.f34079b, this.f34078a).c();
            Logger.v(c.f34067i, "scan serviceSet is: " + c2);
            String a2 = c.this.f34075f.a("services", "");
            String a10 = h.a(a2, c2);
            if (!TextUtils.isEmpty(a10)) {
                c.this.f34075f.b("services", a10);
                Logger.i(c.f34067i, "postList is:" + StringUtils.anonymizeMessage(a10));
                Logger.i(c.f34067i, "currentServices:" + StringUtils.anonymizeMessage(a2));
                if (!a10.equals(a2)) {
                    c.this.f34072c.a(c.this.f34070a.getGrsParasKey(true, true, this.f34078a));
                    c.this.f34072c.a(new com.huawei.hms.framework.network.grs.g.j.c(this.f34079b, this.f34078a), null, null, c.this.f34075f, c.this.f34070a.getQueryTimeout());
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - c.f34069k;
            if (c.f34069k == 0 || TimeUnit.MILLISECONDS.toHours(elapsedRealtime) > 24) {
                Logger.i(c.f34067i, "Try to clear unUsed sp data.");
                long unused = c.f34069k = SystemClock.elapsedRealtime();
                c cVar3 = c.this;
                cVar3.a(cVar3.f34074e.a());
            }
            c.this.f34073d.b(this.f34079b, this.f34078a);
            return Boolean.TRUE;
        }
    }

    public c(Context context, GrsBaseInfo grsBaseInfo) {
        this.f34077h = null;
        this.f34071b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        a(grsBaseInfo);
        GrsBaseInfo grsBaseInfo2 = this.f34070a;
        FutureTask<Boolean> futureTask = new FutureTask<>(new a(this.f34071b, grsBaseInfo2));
        this.f34077h = futureTask;
        f34068j.execute(futureTask);
        Logger.i(f34067i, "GrsClient Instance is init, GRS SDK version: %s, GrsBaseInfoParam: app_name=%s, reg_country=%s, ser_country=%s, issue_country=%s ,queryTimeout=%d", com.huawei.hms.framework.network.grs.h.a.a(), grsBaseInfo2.getAppName(), grsBaseInfo.getRegCountry(), grsBaseInfo.getSerCountry(), grsBaseInfo.getIssueCountry(), Integer.valueOf(grsBaseInfo.getQueryTimeout()));
    }

    public c(GrsBaseInfo grsBaseInfo) {
        this.f34077h = null;
        a(grsBaseInfo);
    }

    private boolean e() {
        String str;
        String str2;
        FutureTask<Boolean> futureTask = this.f34077h;
        if (futureTask == null) {
            return false;
        }
        try {
            return futureTask.get(8L, TimeUnit.SECONDS).booleanValue();
        } catch (InterruptedException e10) {
            e = e10;
            str = f34067i;
            str2 = "init compute task interrupted.";
            Logger.w(str, str2, e);
            return false;
        } catch (CancellationException unused) {
            Logger.i(f34067i, "init compute task canceled.");
            return false;
        } catch (ExecutionException e11) {
            e = e11;
            str = f34067i;
            str2 = "init compute task failed.";
            Logger.w(str, str2, e);
            return false;
        } catch (TimeoutException unused2) {
            Logger.w(f34067i, "init compute task timed out");
            return false;
        } catch (Exception e12) {
            e = e12;
            str = f34067i;
            str2 = "init compute task occur unknown Exception";
            Logger.w(str, str2, e);
            return false;
        }
    }

    public boolean b() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        if (!e() || (grsBaseInfo = this.f34070a) == null || (context = this.f34071b) == null) {
            return false;
        }
        this.f34073d.a(grsBaseInfo, context);
        return true;
    }

    private boolean b(long j10) {
        return System.currentTimeMillis() - j10 <= 604800000;
    }

    public String a(String str, String str2, int i10) {
        if (this.f34070a == null || str == null || str2 == null) {
            Logger.w(f34067i, "invalid para!");
            return null;
        }
        if (e()) {
            return this.f34076g.a(str, str2, this.f34071b, i10);
        }
        return null;
    }

    public Map<String, String> a(String str, int i10) {
        if (this.f34070a != null && str != null) {
            return e() ? this.f34076g.a(str, this.f34071b, i10) : new HashMap();
        }
        Logger.w(f34067i, "invalid para!");
        return new HashMap();
    }

    public void a() {
        if (e()) {
            String grsParasKey = this.f34070a.getGrsParasKey(true, true, this.f34071b);
            this.f34074e.a(grsParasKey);
            this.f34074e.a(grsParasKey + "time");
            this.f34074e.a(grsParasKey + "ETag");
            this.f34072c.a(grsParasKey);
        }
    }

    private void a(GrsBaseInfo grsBaseInfo) {
        try {
            this.f34070a = grsBaseInfo.m39clone();
        } catch (CloneNotSupportedException e10) {
            Logger.w(f34067i, "GrsClient catch CloneNotSupportedException", e10);
            this.f34070a = grsBaseInfo.copy();
        }
    }

    public void a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, int i10) {
        if (iQueryUrlsCallBack == null) {
            Logger.w(f34067i, "IQueryUrlsCallBack is must not null for process continue.");
            return;
        }
        if (this.f34070a == null || str == null) {
            iQueryUrlsCallBack.onCallBackFail(-6);
        } else if (e()) {
            this.f34076g.a(str, iQueryUrlsCallBack, this.f34071b, i10);
        } else {
            Logger.i(f34067i, "grs init task has not completed.");
            iQueryUrlsCallBack.onCallBackFail(-7);
        }
    }

    public void a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, int i10) {
        if (iQueryUrlCallBack == null) {
            Logger.w(f34067i, "IQueryUrlCallBack is must not null for process continue.");
            return;
        }
        if (this.f34070a == null || str == null || str2 == null) {
            iQueryUrlCallBack.onCallBackFail(-6);
        } else if (e()) {
            this.f34076g.a(str, str2, iQueryUrlCallBack, this.f34071b, i10);
        } else {
            Logger.i(f34067i, "grs init task has not completed.");
            iQueryUrlCallBack.onCallBackFail(-7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, ?> map) {
        if (map == null || map.isEmpty()) {
            Logger.v(f34067i, "sp's content is empty.");
            return;
        }
        Set<String> keySet = map.keySet();
        for (String str : keySet) {
            if (str.endsWith(this.f34071b.getPackageName() + "time")) {
                String a2 = this.f34074e.a(str, "");
                long j10 = 0;
                if (!TextUtils.isEmpty(a2) && a2.matches("\\d+")) {
                    try {
                        j10 = Long.parseLong(a2);
                    } catch (NumberFormatException e10) {
                        Logger.w(f34067i, "convert expire time from String to Long catch NumberFormatException.", e10);
                    }
                }
                String i10 = B.i(4, 0, str);
                String h6 = f.h(i10, "ETag");
                if (!b(j10) || !keySet.contains(i10) || !keySet.contains(h6)) {
                    Logger.i(f34067i, "init interface auto clear some invalid sp's data: ".concat(str));
                    this.f34074e.a(i10);
                    this.f34074e.a(str);
                    this.f34074e.a(h6);
                }
            }
        }
    }

    public boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass() && (obj instanceof c)) {
            return this.f34070a.compare(((c) obj).f34070a);
        }
        return false;
    }
}
