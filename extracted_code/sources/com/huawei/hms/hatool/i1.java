package com.huawei.hms.hatool;

import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes4.dex */
public class i1 {

    /* renamed from: a, reason: collision with root package name */
    private String f34260a;

    /* renamed from: b, reason: collision with root package name */
    private String f34261b;

    /* renamed from: c, reason: collision with root package name */
    private String f34262c;

    /* renamed from: d, reason: collision with root package name */
    private String f34263d;

    /* renamed from: e, reason: collision with root package name */
    private long f34264e;

    public i1(String str, String str2, String str3, String str4, long j10) {
        this.f34260a = str;
        this.f34261b = str2;
        this.f34262c = str3;
        this.f34263d = str4;
        this.f34264e = j10;
    }

    public void a() {
        v.c("StreamEventHandler", "Begin to handle stream events...");
        b1 b1Var = new b1();
        b1Var.b(this.f34262c);
        b1Var.d(this.f34261b);
        b1Var.a(this.f34263d);
        b1Var.c(String.valueOf(this.f34264e));
        if ("oper".equals(this.f34261b) && z.i(this.f34260a, "oper")) {
            p0 a2 = y.a().a(this.f34260a, this.f34264e);
            String a10 = a2.a();
            Boolean valueOf = Boolean.valueOf(a2.b());
            b1Var.f(a10);
            b1Var.e(String.valueOf(valueOf));
        }
        String replace = UUID.randomUUID().toString().replace("-", "");
        ArrayList arrayList = new ArrayList();
        arrayList.add(b1Var);
        new l0(this.f34260a, this.f34261b, q0.g(), arrayList, replace).a();
    }
}
