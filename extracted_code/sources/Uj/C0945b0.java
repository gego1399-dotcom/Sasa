package Uj;

import ak.InterfaceC1168L;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0945b0 extends l0 implements Rj.u {
    public final Object m;
    public final Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0945b0(F f6, String name, String signature, Object obj) {
        super(f6, name, signature, obj);
        Intrinsics.d(name, "name");
        Intrinsics.d(signature, "signature");
        kotlin.j jVar = kotlin.j.f50883a;
        this.m = LazyKt.a(jVar, new C0943a0(this, 0));
        this.n = LazyKt.a(jVar, new C0943a0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.x
    public final Rj.q g() {
        return (Z) this.m.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.u
    public final Object get(Object obj) {
        return ((Z) this.m.getValue()).call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Uj.l0
    public final h0 y() {
        return (Z) this.m.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.x
    public final Rj.t g() {
        return (Z) this.m.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0945b0(F f6, InterfaceC1168L descriptor) {
        super(f6, descriptor);
        Intrinsics.d(descriptor, "descriptor");
        kotlin.j jVar = kotlin.j.f50883a;
        this.m = LazyKt.a(jVar, new C0943a0(this, 0));
        this.n = LazyKt.a(jVar, new C0943a0(this, 1));
    }
}
