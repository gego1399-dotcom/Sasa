package Uj;

/* loaded from: classes4.dex */
public final class c0 extends h0 implements Rj.v {

    /* renamed from: i, reason: collision with root package name */
    public final e0 f16303i;

    public c0(e0 e0Var) {
        this.f16303i = e0Var;
    }

    @Override // Rj.p
    public final Rj.x d() {
        return this.f16303i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) this.f16303i.m.getValue()).call(obj, obj2);
    }

    @Override // Uj.f0
    public final l0 x() {
        return this.f16303i;
    }
}
