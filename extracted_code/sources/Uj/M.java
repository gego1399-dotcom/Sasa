package Uj;

import kotlin.Unit;

/* loaded from: classes4.dex */
public final class M extends j0 implements Kj.n {

    /* renamed from: i, reason: collision with root package name */
    public final N f16263i;

    public M(N n) {
        this.f16263i = n;
    }

    @Override // Rj.p
    public final Rj.x d() {
        return this.f16263i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((M) this.f16263i.f16264o.getValue()).call(obj, obj2, obj3);
        return Unit.INSTANCE;
    }

    @Override // Uj.f0
    public final l0 x() {
        return this.f16263i;
    }
}
