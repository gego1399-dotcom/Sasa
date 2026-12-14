package Zj;

import M0.C0585d;
import Rj.x;
import ak.InterfaceC1186e;
import ck.InterfaceC1664c;
import dk.C3001A;
import dk.C3015k;
import java.util.Collection;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class g implements InterfaceC1664c {

    /* renamed from: d, reason: collision with root package name */
    public static final e f19350d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ x[] f19351e;

    /* renamed from: f, reason: collision with root package name */
    public static final C5432c f19352f;

    /* renamed from: g, reason: collision with root package name */
    public static final C5435f f19353g;

    /* renamed from: h, reason: collision with root package name */
    public static final C5431b f19354h;

    /* renamed from: a, reason: collision with root package name */
    public final C3001A f19355a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f19356b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.i f19357c;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f19351e = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(g.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};
        f19350d = new e();
        f19352f = Xj.n.f18484j;
        C5434e c5434e = Xj.m.f18454c;
        C5435f f6 = c5434e.f();
        Intrinsics.c(f6, "cloneable.shortName()");
        f19353g = f6;
        f19354h = C5431b.j(c5434e.g());
    }

    public g(Pk.l lVar, C3001A c3001a) {
        f computeContainingDeclaration = f.f19349c;
        Intrinsics.d(computeContainingDeclaration, "computeContainingDeclaration");
        this.f19355a = c3001a;
        this.f19356b = computeContainingDeclaration;
        this.f19357c = lVar.b(new C0585d(16, this, lVar));
    }

    @Override // ck.InterfaceC1664c
    public final boolean a(C5432c packageFqName, C5435f name) {
        Intrinsics.d(packageFqName, "packageFqName");
        Intrinsics.d(name, "name");
        return Intrinsics.areEqual(name, f19353g) && Intrinsics.areEqual(packageFqName, f19352f);
    }

    @Override // ck.InterfaceC1664c
    public final InterfaceC1186e b(C5431b classId) {
        Intrinsics.d(classId, "classId");
        if (!Intrinsics.areEqual(classId, f19354h)) {
            return null;
        }
        return (C3015k) io.sentry.config.a.M(this.f19357c, f19351e[0]);
    }

    @Override // ck.InterfaceC1664c
    public final Collection c(C5432c packageFqName) {
        Intrinsics.d(packageFqName, "packageFqName");
        if (!Intrinsics.areEqual(packageFqName, f19352f)) {
            return u.f50854a;
        }
        return kotlin.collections.o.i((C3015k) io.sentry.config.a.M(this.f19357c, f19351e[0]));
    }
}
