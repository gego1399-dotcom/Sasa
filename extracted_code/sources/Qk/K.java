package Qk;

import ak.InterfaceC1173Q;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class K extends U {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1173Q f12990a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12991b;

    public K(InterfaceC1173Q typeParameter) {
        Intrinsics.d(typeParameter, "typeParameter");
        this.f12990a = typeParameter;
        this.f12991b = LazyKt.a(kotlin.j.f50883a, new A.D(17, this));
    }

    @Override // Qk.U
    public final int a() {
        return 3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Qk.U
    public final AbstractC0744z b() {
        return (AbstractC0744z) this.f12991b.getValue();
    }

    @Override // Qk.U
    public final boolean c() {
        return true;
    }

    @Override // Qk.U
    public final U d(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
