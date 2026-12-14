package com.shakebugs.shake.internal;

import android.content.Context;
import android.os.Build;
import com.shakebugs.shake.ShakeGlobalReportConfiguration;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class b8 {

    /* renamed from: a, reason: collision with root package name */
    private final k6 f40341a;

    /* renamed from: b, reason: collision with root package name */
    private final u6 f40342b;

    /* renamed from: c, reason: collision with root package name */
    private final i6 f40343c;

    /* renamed from: d, reason: collision with root package name */
    private final a8 f40344d;

    /* renamed from: e, reason: collision with root package name */
    private final i7 f40345e;

    /* renamed from: f, reason: collision with root package name */
    private final s6 f40346f;

    public b8(Context context, y6 y6Var, InterfaceC2803w1 interfaceC2803w1, a7 a7Var, g8 g8Var, ShakeGlobalReportConfiguration shakeGlobalReportConfiguration, h7 h7Var) {
        k6 k6Var = new k6();
        this.f40341a = k6Var;
        i6 i6Var = new i6(interfaceC2803w1, k6Var, y6Var, g8Var, a7Var);
        this.f40343c = i6Var;
        i6Var.e();
        a8 a8Var = new a8(interfaceC2803w1, new s7(context).a(), y6Var, g8Var, new y7());
        this.f40344d = a8Var;
        a8Var.b();
        a8Var.a(shakeGlobalReportConfiguration.getShakingThreshold());
        if (Build.VERSION.SDK_INT < 33) {
            i7 i7Var = new i7(new n8(context), interfaceC2803w1, y6Var, h7Var);
            this.f40345e = i7Var;
            i7Var.b();
        } else {
            this.f40345e = null;
        }
        u6 u6Var = new u6(context);
        this.f40342b = u6Var;
        s6 s6Var = new s6(interfaceC2803w1, u6Var, y6Var, g8Var);
        this.f40346f = s6Var;
        s6Var.b();
    }

    public void a(WeakReference weakReference) {
        this.f40341a.a(weakReference);
        this.f40342b.a(weakReference);
    }

    public void b() {
        this.f40343c.g();
        this.f40344d.d();
        i7 i7Var = this.f40345e;
        if (i7Var != null) {
            i7Var.d();
        }
        this.f40346f.d();
    }

    public void c() {
        this.f40343c.g();
        this.f40344d.f();
        i7 i7Var = this.f40345e;
        if (i7Var != null) {
            i7Var.e();
        }
        this.f40346f.f();
    }

    public void d() {
        this.f40343c.h();
        this.f40344d.f();
        i7 i7Var = this.f40345e;
        if (i7Var != null) {
            i7Var.e();
        }
        this.f40346f.f();
    }

    public void a(int i10) {
        this.f40344d.a(i10);
    }

    public void a() {
        this.f40343c.f();
        this.f40344d.c();
        i7 i7Var = this.f40345e;
        if (i7Var != null) {
            i7Var.c();
        }
        this.f40346f.c();
    }
}
