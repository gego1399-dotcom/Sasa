package r0;

import kotlin.jvm.functions.Function1;
import mi.K0;

/* renamed from: r0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4679d extends AbstractC4681f {

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f54439e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC4681f f54440f;

    public C4679d(long j10, l lVar, Function1 function1, AbstractC4681f abstractC4681f) {
        super(j10, lVar);
        this.f54439e = function1;
        this.f54440f = abstractC4681f;
        abstractC4681f.k();
    }

    @Override // r0.AbstractC4681f
    public final void c() {
        if (this.f54445c) {
            return;
        }
        long j10 = this.f54444b;
        AbstractC4681f abstractC4681f = this.f54440f;
        if (j10 != abstractC4681f.g()) {
            a();
        }
        abstractC4681f.l();
        super.c();
    }

    @Override // r0.AbstractC4681f
    public final Function1 e() {
        return this.f54439e;
    }

    @Override // r0.AbstractC4681f
    public final boolean f() {
        return true;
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
    }

    @Override // r0.AbstractC4681f
    public final void n(v vVar) {
        K0 k02 = n.f54458a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // r0.AbstractC4681f
    public final AbstractC4681f u(Function1 function1) {
        return new C4679d(this.f54444b, this.f54443a, n.l(function1, this.f54439e, true), this.f54440f);
    }
}
