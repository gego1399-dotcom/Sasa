package r0;

import kotlin.jvm.functions.Function1;
import mi.K0;

/* renamed from: r0.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4675A extends AbstractC4681f {

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC4681f f54424e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f54425f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f54426g;

    /* renamed from: h, reason: collision with root package name */
    public Function1 f54427h;

    /* renamed from: i, reason: collision with root package name */
    public final long f54428i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4675A(AbstractC4681f abstractC4681f, Function1 function1, boolean z5, boolean z6) {
        super(0L, l.f54453e);
        Function1 e10;
        K0 k02 = n.f54458a;
        this.f54424e = abstractC4681f;
        this.f54425f = z5;
        this.f54426g = z6;
        this.f54427h = n.l(function1, (abstractC4681f == null || (e10 = abstractC4681f.e()) == null) ? n.f54467j.f54429e : e10, z5);
        this.f54428i = p0.h.b();
    }

    @Override // r0.AbstractC4681f
    public final void c() {
        AbstractC4681f abstractC4681f;
        this.f54445c = true;
        if (!this.f54426g || (abstractC4681f = this.f54424e) == null) {
            return;
        }
        abstractC4681f.c();
    }

    @Override // r0.AbstractC4681f
    public final l d() {
        return v().d();
    }

    @Override // r0.AbstractC4681f
    public final Function1 e() {
        return this.f54427h;
    }

    @Override // r0.AbstractC4681f
    public final boolean f() {
        return v().f();
    }

    @Override // r0.AbstractC4681f
    public final long g() {
        return v().g();
    }

    @Override // r0.AbstractC4681f
    public final Function1 i() {
        return null;
    }

    @Override // r0.AbstractC4681f
    public final void k() {
        r.k();
        throw null;
    }

    @Override // r0.AbstractC4681f
    public final void l() {
        r.k();
        throw null;
    }

    @Override // r0.AbstractC4681f
    public final void m() {
        v().m();
    }

    @Override // r0.AbstractC4681f
    public final void n(v vVar) {
        v().n(vVar);
    }

    @Override // r0.AbstractC4681f
    public final AbstractC4681f u(Function1 function1) {
        Function1 l10 = n.l(function1, this.f54427h, true);
        return !this.f54425f ? n.h(v().u(null), l10, true) : v().u(l10);
    }

    public final AbstractC4681f v() {
        AbstractC4681f abstractC4681f = this.f54424e;
        return abstractC4681f == null ? n.f54467j : abstractC4681f;
    }
}
