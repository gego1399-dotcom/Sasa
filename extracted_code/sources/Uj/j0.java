package Uj;

import Rj.InterfaceC0852h;
import ak.InterfaceC1167K;
import ak.InterfaceC1184c;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class j0 extends f0 implements InterfaceC0852h {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f16329h;

    /* renamed from: f, reason: collision with root package name */
    public final t0 f16330f = v0.a(null, new i0(this, 1));

    /* renamed from: g, reason: collision with root package name */
    public final Object f16331g = LazyKt.a(kotlin.j.f50883a, new i0(this, 0));

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f16329h = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(j0.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j0) && Intrinsics.areEqual(x(), ((j0) obj).x());
    }

    @Override // Rj.InterfaceC0847c
    public final String getName() {
        return Rh.C.s(new StringBuilder("<set-"), x().f16339g, '>');
    }

    public final int hashCode() {
        return x().hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Uj.AbstractC0961s
    public final Vj.e j() {
        return (Vj.e) this.f16331g.getValue();
    }

    @Override // Uj.AbstractC0961s
    public final InterfaceC1184c n() {
        Rj.x xVar = f16329h[0];
        Object invoke = this.f16330f.invoke();
        Intrinsics.c(invoke, "<get-descriptor>(...)");
        return (dk.K) invoke;
    }

    public final String toString() {
        return "setter of " + x();
    }

    @Override // Uj.f0
    public final InterfaceC1167K w() {
        Rj.x xVar = f16329h[0];
        Object invoke = this.f16330f.invoke();
        Intrinsics.c(invoke, "<get-descriptor>(...)");
        return (dk.K) invoke;
    }
}
