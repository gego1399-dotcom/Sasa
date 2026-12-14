package Uj;

import ak.InterfaceC1168L;
import kotlin.LazyKt;
import kotlin.jvm.internal.AbstractC4081c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class e0 extends l0 implements Rj.w {
    public final Object m;
    public final Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(F f6, String name, String signature) {
        super(f6, name, signature, AbstractC4081c.NO_RECEIVER);
        Intrinsics.d(name, "name");
        Intrinsics.d(signature, "signature");
        kotlin.j jVar = kotlin.j.f50883a;
        this.m = LazyKt.a(jVar, new d0(this, 0));
        this.n = LazyKt.a(jVar, new d0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.x
    public final Rj.q g() {
        return (c0) this.m.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) this.m.getValue()).call(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Uj.l0
    public final h0 y() {
        return (c0) this.m.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.x
    public final Rj.v g() {
        return (c0) this.m.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(F f6, InterfaceC1168L descriptor) {
        super(f6, descriptor);
        Intrinsics.d(descriptor, "descriptor");
        kotlin.j jVar = kotlin.j.f50883a;
        this.m = LazyKt.a(jVar, new d0(this, 0));
        this.n = LazyKt.a(jVar, new d0(this, 1));
    }
}
