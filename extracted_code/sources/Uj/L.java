package Uj;

import Gl.C0418o;
import Rj.InterfaceC0852h;
import Rj.InterfaceC0855k;
import ak.InterfaceC1168L;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class L extends C0945b0 implements Rj.l {

    /* renamed from: o, reason: collision with root package name */
    public final Object f16262o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(F f6, String name, String signature, Object obj) {
        super(f6, name, signature, obj);
        Intrinsics.d(name, "name");
        Intrinsics.d(signature, "signature");
        this.f16262o = LazyKt.a(kotlin.j.f50883a, new C0418o(4, this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.l
    public final void c(Object obj, Object obj2) {
        ((K) this.f16262o.getValue()).call(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.m
    public final InterfaceC0852h h() {
        return (K) this.f16262o.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.l, Rj.m
    public final InterfaceC0855k h() {
        return (K) this.f16262o.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(F f6, InterfaceC1168L descriptor) {
        super(f6, descriptor);
        Intrinsics.d(descriptor, "descriptor");
        this.f16262o = LazyKt.a(kotlin.j.f50883a, new C0418o(4, this));
    }
}
