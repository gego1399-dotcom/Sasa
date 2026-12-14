package r0;

import kotlin.jvm.functions.Function1;
import mi.K0;

/* renamed from: r0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4680e extends AbstractC4681f {

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f54441e;

    /* renamed from: f, reason: collision with root package name */
    public int f54442f;

    public C4680e(long j10, l lVar, Function1 function1) {
        super(j10, lVar);
        this.f54441e = function1;
        this.f54442f = 1;
    }

    @Override // r0.AbstractC4681f
    public final void c() {
        if (this.f54445c) {
            return;
        }
        l();
        super.c();
    }

    @Override // r0.AbstractC4681f
    public final Function1 e() {
        return this.f54441e;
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
        this.f54442f++;
    }

    @Override // r0.AbstractC4681f
    public final void l() {
        int i10 = this.f54442f - 1;
        this.f54442f = i10;
        if (i10 == 0) {
            a();
        }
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
        n.d(this);
        return new C4679d(this.f54444b, this.f54443a, n.l(function1, this.f54441e, true), this);
    }
}
