package Uj;

import Rj.InterfaceC0852h;
import Rj.InterfaceC0853i;
import Rj.InterfaceC0854j;
import ak.InterfaceC1168L;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class J extends Y implements InterfaceC0854j {

    /* renamed from: o, reason: collision with root package name */
    public final Object f16260o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(F f6, InterfaceC1168L descriptor) {
        super(f6, descriptor);
        Intrinsics.d(descriptor, "descriptor");
        this.f16260o = LazyKt.a(kotlin.j.f50883a, new A.D(27, this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.m
    public final InterfaceC0852h h() {
        return (I) this.f16260o.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Rj.InterfaceC0854j, Rj.m
    public final InterfaceC0853i h() {
        return (I) this.f16260o.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(F f6, String name, String signature, Object obj) {
        super(f6, name, signature, obj);
        Intrinsics.d(name, "name");
        Intrinsics.d(signature, "signature");
        this.f16260o = LazyKt.a(kotlin.j.f50883a, new A.D(27, this));
    }
}
