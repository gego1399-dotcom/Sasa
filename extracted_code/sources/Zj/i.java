package Zj;

import M0.C0585d;
import Rj.x;
import ck.InterfaceC1663b;
import ck.InterfaceC1665d;
import dk.C3001A;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;

/* loaded from: classes4.dex */
public final class i extends Xj.h {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x[] f19359h;

    /* renamed from: f, reason: collision with root package name */
    public Xj.k f19360f;

    /* renamed from: g, reason: collision with root package name */
    public final Pk.i f19361g;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f19359h = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(i.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Pk.l lVar) {
        super(lVar);
        AbstractC3533l.p(1, "kind");
        this.f19361g = lVar.b(new C0585d(17, this, lVar));
        int d7 = AbstractC3328c.d(1);
        if (d7 == 1) {
            c();
        } else {
            if (d7 != 2) {
                return;
            }
            c();
        }
    }

    public final o J() {
        return (o) io.sentry.config.a.M(this.f19361g, f19359h[0]);
    }

    @Override // Xj.h
    public final InterfaceC1663b d() {
        return J();
    }

    @Override // Xj.h
    public final Iterable l() {
        Iterable l10 = super.l();
        C3001A builtInsModule = k();
        Intrinsics.c(builtInsModule, "builtInsModule");
        return CollectionsKt.i0(l10, new g(this.f18403d, builtInsModule));
    }

    @Override // Xj.h
    public final InterfaceC1665d o() {
        return J();
    }
}
