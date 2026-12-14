package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    protected d f34103a;

    /* renamed from: b, reason: collision with root package name */
    private final String f34104b;

    /* renamed from: c, reason: collision with root package name */
    private final c f34105c;

    /* renamed from: d, reason: collision with root package name */
    private final int f34106d;

    /* renamed from: e, reason: collision with root package name */
    private final Context f34107e;

    /* renamed from: f, reason: collision with root package name */
    private final String f34108f;

    /* renamed from: g, reason: collision with root package name */
    private final GrsBaseInfo f34109g;

    /* renamed from: h, reason: collision with root package name */
    private final com.huawei.hms.framework.network.grs.e.c f34110h;

    public a(String str, int i10, c cVar, Context context, String str2, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.c cVar2) {
        this.f34104b = str;
        this.f34105c = cVar;
        this.f34106d = i10;
        this.f34107e = context;
        this.f34108f = str2;
        this.f34109g = grsBaseInfo;
        this.f34110h = cVar2;
    }

    public Context a() {
        return this.f34107e;
    }

    public c b() {
        return this.f34105c;
    }

    public String c() {
        return this.f34104b;
    }

    public int d() {
        return this.f34106d;
    }

    public String e() {
        return this.f34108f;
    }

    public com.huawei.hms.framework.network.grs.e.c f() {
        return this.f34110h;
    }

    public Callable<d> g() {
        return new f(this.f34104b, this.f34106d, this.f34105c, this.f34107e, this.f34108f, this.f34109g, this.f34110h);
    }
}
