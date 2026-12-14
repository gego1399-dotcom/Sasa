package Dk;

import Qk.AbstractC0744z;
import Qk.U;
import Rk.i;
import Xj.h;
import ak.InterfaceC1188g;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final U f3575a;

    /* renamed from: b, reason: collision with root package name */
    public i f3576b;

    public c(U projection) {
        Intrinsics.d(projection, "projection");
        this.f3575a = projection;
        projection.a();
    }

    @Override // Qk.Q
    public final List getParameters() {
        return CollectionsKt.emptyList();
    }

    @Override // Dk.b
    public final U getProjection() {
        return this.f3575a;
    }

    @Override // Qk.Q
    public final h i() {
        h i10 = this.f3575a.b().x().i();
        Intrinsics.c(i10, "projection.type.constructor.builtIns");
        return i10;
    }

    @Override // Qk.Q
    public final /* bridge */ /* synthetic */ InterfaceC1188g j() {
        return null;
    }

    @Override // Qk.Q
    public final Collection k() {
        U u = this.f3575a;
        AbstractC0744z b7 = u.a() == 3 ? u.b() : i().n();
        Intrinsics.c(b7, "if (projection.projectio… builtIns.nullableAnyType");
        return o.h(b7);
    }

    @Override // Qk.Q
    public final boolean l() {
        return false;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f3575a + ')';
    }
}
