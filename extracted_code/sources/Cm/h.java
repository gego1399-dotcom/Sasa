package Cm;

import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes4.dex */
public final class h implements Am.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f2790a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Am.b f2791b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f2792c;

    /* renamed from: d, reason: collision with root package name */
    public Method f2793d;

    /* renamed from: e, reason: collision with root package name */
    public Bm.a f2794e;

    /* renamed from: f, reason: collision with root package name */
    public final Queue f2795f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f2796g;

    public h(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z5) {
        this.f2790a = str;
        this.f2795f = linkedBlockingQueue;
        this.f2796g = z5;
    }

    public final Am.b a() {
        if (this.f2791b != null) {
            return this.f2791b;
        }
        if (this.f2796g) {
            return c.f2785a;
        }
        if (this.f2794e == null) {
            Queue queue = this.f2795f;
            Bm.a aVar = new Bm.a();
            aVar.f2190b = this;
            aVar.f2189a = this.f2790a;
            aVar.f2191c = queue;
            this.f2794e = aVar;
        }
        return this.f2794e;
    }

    @Override // Am.b
    public final void b(Object obj, String str) {
        a().b(obj, str);
    }

    @Override // Am.b
    public final boolean c() {
        return a().c();
    }

    @Override // Am.b
    public final boolean d() {
        return a().d();
    }

    @Override // Am.b
    public final boolean e() {
        return a().e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && h.class == obj.getClass() && this.f2790a.equals(((h) obj).f2790a);
    }

    @Override // Am.b
    public final void error(String str, Object... objArr) {
        a().error(str, objArr);
    }

    @Override // Am.b
    public final boolean f() {
        return a().f();
    }

    @Override // Am.b
    public final void g(Throwable th2) {
        a().g(th2);
    }

    @Override // Am.b
    public final String getName() {
        return this.f2790a;
    }

    @Override // Am.b
    public final void h(Exception exc) {
        a().h(exc);
    }

    public final int hashCode() {
        return this.f2790a.hashCode();
    }

    @Override // Am.b
    public final void i(String str, Object... objArr) {
        a().i(str, objArr);
    }

    @Override // Am.b
    public final void j(String str, Exception exc) {
        a().j(str, exc);
    }

    @Override // Am.b
    public final boolean k() {
        return a().k();
    }

    @Override // Am.b
    public final void l(String str) {
        a().l(str);
    }

    @Override // Am.b
    public final void m() {
        a().m();
    }

    @Override // Am.b
    public final void n(Object... objArr) {
        a().n(objArr);
    }

    @Override // Am.b
    public final void o(Integer num) {
        a().o(num);
    }

    @Override // Am.b
    public final void p(String str) {
        a().p(str);
    }

    @Override // Am.b
    public final void q(String str) {
        a().q(str);
    }

    @Override // Am.b
    public final void r(String str) {
        a().r(str);
    }

    @Override // Am.b
    public final boolean s(int i10) {
        return a().s(i10);
    }

    @Override // Am.b
    public final void t(Object obj, String str) {
        a().t(obj, str);
    }

    public final boolean u() {
        Boolean bool = this.f2792c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f2793d = this.f2791b.getClass().getMethod("log", Bm.b.class);
            this.f2792c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f2792c = Boolean.FALSE;
        }
        return this.f2792c.booleanValue();
    }
}
