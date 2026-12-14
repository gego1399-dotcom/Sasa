package r0;

import kotlin.jvm.functions.Function1;
import y.C5253K;

/* loaded from: classes3.dex */
public final class z extends C4677b {

    /* renamed from: o, reason: collision with root package name */
    public final C4677b f54503o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f54504p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f54505q;

    /* renamed from: r, reason: collision with root package name */
    public Function1 f54506r;

    /* renamed from: s, reason: collision with root package name */
    public Function1 f54507s;

    /* renamed from: t, reason: collision with root package name */
    public final long f54508t;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public z(r0.C4677b r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10, boolean r11, boolean r12) {
        /*
            r7 = this;
            mi.K0 r0 = r0.n.f54458a
            if (r8 == 0) goto La
            kotlin.jvm.functions.Function1 r0 = r8.e()
            if (r0 != 0) goto Le
        La:
            r0.a r0 = r0.n.f54467j
            kotlin.jvm.functions.Function1 r0 = r0.f54429e
        Le:
            kotlin.jvm.functions.Function1 r5 = r0.n.l(r9, r0, r11)
            if (r8 == 0) goto L1a
            kotlin.jvm.functions.Function1 r9 = r8.i()
            if (r9 != 0) goto L1e
        L1a:
            r0.a r9 = r0.n.f54467j
            kotlin.jvm.functions.Function1 r9 = r9.f54430f
        L1e:
            kotlin.jvm.functions.Function1 r6 = r0.n.b(r10, r9)
            r2 = 0
            r0.l r4 = r0.l.f54453e
            r1 = r7
            r1.<init>(r2, r4, r5, r6)
            r1.f54503o = r8
            r1.f54504p = r11
            r1.f54505q = r12
            kotlin.jvm.functions.Function1 r8 = r1.f54429e
            r1.f54506r = r8
            kotlin.jvm.functions.Function1 r8 = r1.f54430f
            r1.f54507s = r8
            long r8 = p0.h.b()
            r1.f54508t = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.z.<init>(r0.b, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, boolean):void");
    }

    @Override // r0.C4677b
    public final void B(C5253K c5253k) {
        r.k();
        throw null;
    }

    @Override // r0.C4677b
    public final C4677b C(Function1 function1, Function1 function12) {
        Function1 l10 = n.l(function1, this.f54506r, true);
        Function1 b7 = n.b(function12, this.f54507s);
        return !this.f54504p ? new z(D().C(null, b7), l10, b7, false, true) : D().C(l10, b7);
    }

    public final C4677b D() {
        C4677b c4677b = this.f54503o;
        return c4677b == null ? n.f54467j : c4677b;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void c() {
        C4677b c4677b;
        this.f54445c = true;
        if (!this.f54505q || (c4677b = this.f54503o) == null) {
            return;
        }
        c4677b.c();
    }

    @Override // r0.AbstractC4681f
    public final l d() {
        return D().d();
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final Function1 e() {
        return this.f54506r;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final boolean f() {
        return D().f();
    }

    @Override // r0.AbstractC4681f
    public final long g() {
        return D().g();
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final int h() {
        return D().h();
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final Function1 i() {
        return this.f54507s;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void k() {
        r.k();
        throw null;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void l() {
        r.k();
        throw null;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void m() {
        D().m();
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void n(v vVar) {
        D().n(vVar);
    }

    @Override // r0.AbstractC4681f
    public final void r(l lVar) {
        r.k();
        throw null;
    }

    @Override // r0.AbstractC4681f
    public final void s(long j10) {
        r.k();
        throw null;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void t(int i10) {
        D().t(i10);
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final AbstractC4681f u(Function1 function1) {
        Function1 l10 = n.l(function1, this.f54506r, true);
        return !this.f54504p ? n.h(D().u(null), l10, true) : D().u(l10);
    }

    @Override // r0.C4677b
    public final j w() {
        return D().w();
    }

    @Override // r0.C4677b
    public final C5253K x() {
        return D().x();
    }

    @Override // r0.C4677b
    /* renamed from: y */
    public final Function1 e() {
        return this.f54506r;
    }
}
