package c3;

/* loaded from: classes3.dex */
public final class k0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final e0 f23475a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23476b;

    public k0(e0 e0Var, long j10) {
        this.f23475a = e0Var;
        this.f23476b = j10;
    }

    @Override // c3.e0
    public final void a() {
        this.f23475a.a();
    }

    @Override // c3.e0
    public final boolean isReady() {
        return this.f23475a.isReady();
    }

    @Override // c3.e0
    public final int m(long j10) {
        return this.f23475a.m(j10 - this.f23476b);
    }

    @Override // c3.e0
    public final int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        int n = this.f23475a.n(bVar, fVar, i10);
        if (n == -4) {
            fVar.f6106f += this.f23476b;
        }
        return n;
    }
}
