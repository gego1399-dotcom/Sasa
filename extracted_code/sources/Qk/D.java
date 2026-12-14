package Qk;

import M0.C0585d;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class D extends AbstractC0744z {

    /* renamed from: b, reason: collision with root package name */
    public final Pk.o f12977b;

    /* renamed from: c, reason: collision with root package name */
    public final Lambda f12978c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.i f12979d;

    /* JADX WARN: Multi-variable type inference failed */
    public D(Pk.o storageManager, Function0 function0) {
        Intrinsics.d(storageManager, "storageManager");
        this.f12977b = storageManager;
        this.f12978c = (Lambda) function0;
        this.f12979d = ((Pk.l) storageManager).b(function0);
    }

    @Override // Qk.AbstractC0744z
    public final e0 A() {
        AbstractC0744z B10 = B();
        while (B10 instanceof D) {
            B10 = ((D) B10).B();
        }
        Intrinsics.b(B10, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (e0) B10;
    }

    public final AbstractC0744z B() {
        return (AbstractC0744z) this.f12979d.invoke();
    }

    @Override // Qk.AbstractC0744z
    public final Jk.o n0() {
        return B().n0();
    }

    @Override // Qk.AbstractC0744z
    public final List t() {
        return B().t();
    }

    public final String toString() {
        Pk.i iVar = this.f12979d;
        return (iVar.f12495c == Pk.k.f12499a || iVar.f12495c == Pk.k.f12500b) ? "<Not computed yet>" : B().toString();
    }

    @Override // Qk.AbstractC0744z
    public final M w() {
        return B().w();
    }

    @Override // Qk.AbstractC0744z
    public final Q x() {
        return B().x();
    }

    @Override // Qk.AbstractC0744z
    public final boolean y() {
        return B().y();
    }

    @Override // Qk.AbstractC0744z
    /* renamed from: z */
    public final AbstractC0744z D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new D(this.f12977b, new C0585d(3, kotlinTypeRefiner, this));
    }
}
