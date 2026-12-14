package com.huawei.hms.hatool;

import android.content.Context;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    s0 f34194a;

    /* renamed from: b, reason: collision with root package name */
    s0 f34195b;

    /* renamed from: c, reason: collision with root package name */
    Context f34196c;

    /* renamed from: d, reason: collision with root package name */
    String f34197d;

    public b(Context context) {
        if (context != null) {
            this.f34196c = context.getApplicationContext();
        }
        this.f34194a = new s0();
        this.f34195b = new s0();
    }

    public b a(int i10, String str) {
        v.c("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i10);
        if (!p1.b(str)) {
            str = "";
        }
        if (i10 == 0) {
            this.f34194a.b(str);
            return this;
        }
        if (i10 != 1) {
            v.f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
            return this;
        }
        this.f34195b.b(str);
        return this;
    }

    @Deprecated
    public b b(boolean z5) {
        v.c("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
        this.f34194a.j().b(z5);
        this.f34195b.j().b(z5);
        return this;
    }

    @Deprecated
    public b c(boolean z5) {
        v.c("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
        this.f34194a.j().c(z5);
        this.f34195b.j().c(z5);
        return this;
    }

    public b a(String str) {
        v.c("hmsSdk", "Builder.setAppID is execute");
        this.f34197d = str;
        return this;
    }

    @Deprecated
    public b a(boolean z5) {
        v.c("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        this.f34194a.j().a(z5);
        this.f34195b.j().a(z5);
        return this;
    }

    public void a() {
        if (this.f34196c == null) {
            v.b("hmsSdk", "analyticsConf create(): context is null,create failed!");
            return;
        }
        v.c("hmsSdk", "Builder.create() is execute.");
        z0 z0Var = new z0("_hms_config_tag");
        z0Var.b(new s0(this.f34194a));
        z0Var.a(new s0(this.f34195b));
        m.a().a(this.f34196c);
        g0.a().a(this.f34196c);
        q.c().a(z0Var);
        m.a().a(this.f34197d);
    }
}
