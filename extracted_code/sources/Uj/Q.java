package Uj;

import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Q extends C {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f16270g;

    /* renamed from: c, reason: collision with root package name */
    public final t0 f16271c;

    /* renamed from: d, reason: collision with root package name */
    public final t0 f16272d;

    /* renamed from: e, reason: collision with root package name */
    public final u0 f16273e;

    /* renamed from: f, reason: collision with root package name */
    public final u0 f16274f;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f16270g = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(Q.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(Q.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(Q.class), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(Q.class), "metadata", "getMetadata()Lkotlin/Triple;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(Q.class), "members", "getMembers()Ljava/util/Collection;"))};
    }

    public Q(T t9) {
        super(t9);
        this.f16271c = v0.a(null, new A.D(29, t9));
        this.f16272d = v0.a(null, new P(this, 1));
        this.f16273e = new u0(new O(this, t9));
        this.f16274f = new u0(new P(this, 0));
        v0.a(null, new O(t9, this));
    }

    public final Triple a() {
        Rj.x xVar = f16270g[3];
        return (Triple) this.f16274f.invoke();
    }

    public final Class b() {
        Rj.x xVar = f16270g[2];
        return (Class) this.f16273e.invoke();
    }

    public final Jk.o c() {
        Rj.x xVar = f16270g[1];
        Object invoke = this.f16272d.invoke();
        Intrinsics.c(invoke, "<get-scope>(...)");
        return (Jk.o) invoke;
    }
}
