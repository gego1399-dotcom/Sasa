package Uj;

import Rj.InterfaceC0852h;
import ak.InterfaceC1168L;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class N extends e0 implements Rj.m {

    /* renamed from: o, reason: collision with root package name */
    public final Object f16264o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(F f6, InterfaceC1168L descriptor) {
        super(f6, descriptor);
        Intrinsics.d(descriptor, "descriptor");
        this.f16264o = LazyKt.a(kotlin.j.f50883a, new A.D(28, this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.m
    public final InterfaceC0852h h() {
        return (M) this.f16264o.getValue();
    }
}
