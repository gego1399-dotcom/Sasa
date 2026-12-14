package Uj;

import ak.InterfaceC1168L;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class Y extends l0 implements Rj.s {
    public final Object m;
    public final Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(F f6, InterfaceC1168L descriptor) {
        super(f6, descriptor);
        Intrinsics.d(descriptor, "descriptor");
        kotlin.j jVar = kotlin.j.f50883a;
        this.m = LazyKt.a(jVar, new X(this, 0));
        this.n = LazyKt.a(jVar, new X(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.x
    public final Rj.q g() {
        return (W) this.m.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.s
    public final Object get() {
        return ((W) this.m.getValue()).call(new Object[0]);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Uj.l0
    public final h0 y() {
        return (W) this.m.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.x
    public final Rj.r g() {
        return (W) this.m.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(F f6, String name, String signature, Object obj) {
        super(f6, name, signature, obj);
        Intrinsics.d(name, "name");
        Intrinsics.d(signature, "signature");
        kotlin.j jVar = kotlin.j.f50883a;
        this.m = LazyKt.a(jVar, new X(this, 0));
        this.n = LazyKt.a(jVar, new X(this, 1));
    }
}
