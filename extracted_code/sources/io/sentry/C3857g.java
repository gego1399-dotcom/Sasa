package io.sentry;

import io.sentry.protocol.C3879a;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import java.util.Enumeration;
import java.util.Set;

/* renamed from: io.sentry.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3857g extends Contexts {

    /* renamed from: c, reason: collision with root package name */
    public final Contexts f49112c;

    /* renamed from: d, reason: collision with root package name */
    public final Contexts f49113d;

    /* renamed from: e, reason: collision with root package name */
    public final Contexts f49114e;

    /* renamed from: f, reason: collision with root package name */
    public final ScopeType f49115f;

    public C3857g(Contexts contexts, Contexts contexts2, Contexts contexts3, ScopeType scopeType) {
        this.f49112c = contexts;
        this.f49113d = contexts2;
        this.f49114e = contexts3;
        this.f49115f = scopeType;
    }

    public final Contexts A() {
        Contexts contexts = new Contexts();
        contexts.m(this.f49112c);
        contexts.m(this.f49113d);
        contexts.m(this.f49114e);
        return contexts;
    }

    @Override // io.sentry.protocol.Contexts
    public final void a() {
        z().a();
    }

    @Override // io.sentry.protocol.Contexts
    public final boolean b(Object obj) {
        return this.f49112c.b(obj) || this.f49113d.b(obj) || this.f49114e.b(obj);
    }

    @Override // io.sentry.protocol.Contexts
    public final Set c() {
        return A().f49237a.entrySet();
    }

    @Override // io.sentry.protocol.Contexts
    public final Object d(Object obj) {
        Object d7 = this.f49114e.d(obj);
        if (d7 != null) {
            return d7;
        }
        Object d8 = this.f49113d.d(obj);
        return d8 != null ? d8 : this.f49112c.d(obj);
    }

    @Override // io.sentry.protocol.Contexts
    public final C3879a e() {
        C3879a e10 = this.f49114e.e();
        if (e10 != null) {
            return e10;
        }
        C3879a e11 = this.f49113d.e();
        return e11 != null ? e11 : this.f49112c.e();
    }

    @Override // io.sentry.protocol.Contexts
    public final io.sentry.protocol.f f() {
        io.sentry.protocol.f f6 = this.f49114e.f();
        if (f6 != null) {
            return f6;
        }
        io.sentry.protocol.f f10 = this.f49113d.f();
        return f10 != null ? f10 : this.f49112c.f();
    }

    @Override // io.sentry.protocol.Contexts
    public final FeatureFlags g() {
        FeatureFlags g8 = this.f49114e.g();
        if (g8 != null) {
            return g8;
        }
        FeatureFlags g9 = this.f49113d.g();
        return g9 != null ? g9 : this.f49112c.g();
    }

    @Override // io.sentry.protocol.Contexts
    public final io.sentry.protocol.l h() {
        io.sentry.protocol.l h6 = this.f49114e.h();
        if (h6 != null) {
            return h6;
        }
        io.sentry.protocol.l h10 = this.f49113d.h();
        return h10 != null ? h10 : this.f49112c.h();
    }

    @Override // io.sentry.protocol.Contexts
    public final io.sentry.protocol.o i() {
        io.sentry.protocol.o i10 = this.f49114e.i();
        if (i10 != null) {
            return i10;
        }
        io.sentry.protocol.o i11 = this.f49113d.i();
        return i11 != null ? i11 : this.f49112c.i();
    }

    @Override // io.sentry.protocol.Contexts
    public final z1 j() {
        z1 j10 = this.f49114e.j();
        if (j10 != null) {
            return j10;
        }
        z1 j11 = this.f49113d.j();
        return j11 != null ? j11 : this.f49112c.j();
    }

    @Override // io.sentry.protocol.Contexts
    public final Enumeration k() {
        return A().f49237a.keys();
    }

    @Override // io.sentry.protocol.Contexts
    public final Object l(Object obj, String str) {
        return z().l(obj, str);
    }

    @Override // io.sentry.protocol.Contexts
    public final void m(Contexts contexts) {
        z().m(contexts);
    }

    @Override // io.sentry.protocol.Contexts
    public final Object n(Object obj) {
        return z().n(obj);
    }

    @Override // io.sentry.protocol.Contexts
    public final void o(C3879a c3879a) {
        z().o(c3879a);
    }

    @Override // io.sentry.protocol.Contexts
    public final void p(io.sentry.protocol.d dVar) {
        z().p(dVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void q(io.sentry.protocol.f fVar) {
        z().q(fVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void r(FeatureFlags featureFlags) {
        z().r(featureFlags);
    }

    @Override // io.sentry.protocol.Contexts
    public final void s(io.sentry.protocol.i iVar) {
        z().s(iVar);
    }

    @Override // io.sentry.protocol.Contexts, io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        A().serialize(objectWriter, iLogger);
    }

    @Override // io.sentry.protocol.Contexts
    public final void t(io.sentry.protocol.l lVar) {
        z().t(lVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void u(io.sentry.protocol.m mVar) {
        z().u(mVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void v(io.sentry.protocol.o oVar) {
        z().v(oVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void w(io.sentry.protocol.w wVar) {
        z().w(wVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void x(z1 z1Var) {
        z().x(z1Var);
    }

    public final Contexts z() {
        int i10 = AbstractC3854f.f49088a[this.f49115f.ordinal()];
        Contexts contexts = this.f49114e;
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? contexts : this.f49112c : this.f49113d : contexts;
    }
}
