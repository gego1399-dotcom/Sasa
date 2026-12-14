package Rk;

import A.D;
import Qk.AbstractC0744z;
import Qk.U;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import java.util.Collection;
import java.util.List;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i implements Dk.b {

    /* renamed from: a, reason: collision with root package name */
    public final U f14596a;

    /* renamed from: b, reason: collision with root package name */
    public Function0 f14597b;

    /* renamed from: c, reason: collision with root package name */
    public final i f14598c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1173Q f14599d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f14600e;

    public /* synthetic */ i(U u, Ok.d dVar, InterfaceC1173Q interfaceC1173Q, int i10) {
        this(u, (i10 & 2) != 0 ? null : dVar, (i) null, (i10 & 8) != 0 ? null : interfaceC1173Q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        i iVar = (i) obj;
        i iVar2 = this.f14598c;
        if (iVar2 == null) {
            iVar2 = this;
        }
        i iVar3 = iVar.f14598c;
        if (iVar3 != null) {
            iVar = iVar3;
        }
        return iVar2 == iVar;
    }

    @Override // Qk.Q
    public final List getParameters() {
        return CollectionsKt.emptyList();
    }

    @Override // Dk.b
    public final U getProjection() {
        return this.f14596a;
    }

    public final int hashCode() {
        i iVar = this.f14598c;
        return iVar != null ? iVar.hashCode() : super.hashCode();
    }

    @Override // Qk.Q
    public final Xj.h i() {
        AbstractC0744z b7 = this.f14596a.b();
        Intrinsics.c(b7, "projection.type");
        return Ol.l.D(b7);
    }

    @Override // Qk.Q
    public final InterfaceC1188g j() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Qk.Q
    public final Collection k() {
        List list = (List) this.f14600e.getValue();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // Qk.Q
    public final boolean l() {
        return false;
    }

    public final String toString() {
        return "CapturedType(" + this.f14596a + ')';
    }

    public i(U projection, Function0 function0, i iVar, InterfaceC1173Q interfaceC1173Q) {
        Intrinsics.d(projection, "projection");
        this.f14596a = projection;
        this.f14597b = function0;
        this.f14598c = iVar;
        this.f14599d = interfaceC1173Q;
        this.f14600e = LazyKt.a(kotlin.j.f50883a, new D(20, this));
    }
}
