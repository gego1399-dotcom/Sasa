package Uj;

import Ak.AbstractC0105b;
import Ak.C0113j;
import Ak.C0119p;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import dk.AbstractC3017m;
import gk.C3401A;
import java.lang.reflect.Method;
import jk.AbstractC3959A;
import kotlin.jvm.internal.Intrinsics;
import qd.AbstractC4660e;
import r2.AbstractC4687a;
import uk.C4993l;
import uk.C5005y;
import x8.AbstractC5192a;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes.dex */
public abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C5431b f16405a = C5431b.j(new C5432c("java.lang.Void"));

    /* JADX WARN: Multi-variable type inference failed */
    public static C0954k a(InterfaceC1201t interfaceC1201t) {
        String F5 = Ol.l.F(interfaceC1201t);
        if (F5 == null) {
            if (interfaceC1201t instanceof dk.J) {
                String b7 = Gk.e.k(interfaceC1201t).getName().b();
                Intrinsics.c(b7, "descriptor.propertyIfAccessor.name.asString()");
                F5 = AbstractC3959A.a(b7);
            } else if (interfaceC1201t instanceof dk.K) {
                String b8 = Gk.e.k(interfaceC1201t).getName().b();
                Intrinsics.c(b8, "descriptor.propertyIfAccessor.name.asString()");
                F5 = AbstractC3959A.b(b8);
            } else {
                F5 = ((AbstractC3017m) interfaceC1201t).getName().b();
                Intrinsics.c(F5, "descriptor.name.asString()");
            }
        }
        return new C0954k(new yk.e(F5, AbstractC4660e.d(interfaceC1201t, 1)));
    }

    public static Hf.c b(InterfaceC1168L possiblyOverriddenProperty) {
        Intrinsics.d(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        InterfaceC1168L c32 = ((InterfaceC1168L) Ck.f.t(possiblyOverriddenProperty)).c3();
        Intrinsics.c(c32, "unwrapFakeOverride(possi…rriddenProperty).original");
        if (c32 instanceof Ok.r) {
            Ok.r rVar = (Ok.r) c32;
            uk.G l32 = rVar.l3();
            C0119p propertySignature = xk.k.f57762d;
            Intrinsics.c(propertySignature, "propertySignature");
            xk.e eVar = (xk.e) AbstractC4687a.f(l32, propertySignature);
            if (eVar != null) {
                return new C0957n(c32, l32, eVar, rVar.p0(), rVar.j0());
            }
        } else if (c32 instanceof lk.f) {
            InterfaceC1170N b7 = ((lk.f) c32).b();
            fk.g gVar = b7 instanceof fk.g ? (fk.g) b7 : null;
            gk.v a2 = gVar != null ? gVar.a() : null;
            if (a2 instanceof gk.x) {
                return new C0955l(((gk.x) a2).f());
            }
            if (!(a2 instanceof C3401A)) {
                throw new r0("Incorrect resolution sequence for Java field " + c32 + " (source = " + a2 + ')');
            }
            Method f6 = ((C3401A) a2).f();
            dk.K h6 = c32.h();
            InterfaceC1170N b8 = h6 != null ? h6.b() : null;
            fk.g gVar2 = b8 instanceof fk.g ? (fk.g) b8 : null;
            gk.v a10 = gVar2 != null ? gVar2.a() : null;
            C3401A c3401a = a10 instanceof C3401A ? (C3401A) a10 : null;
            return new C0956m(f6, c3401a != null ? c3401a.f() : null);
        }
        dk.J g8 = c32.g();
        Intrinsics.checkNotNull(g8);
        C0954k a11 = a(g8);
        dk.K h10 = c32.h();
        return new C0958o(a11, h10 != null ? a(h10) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Cm.l c(InterfaceC1201t possiblySubstitutedFunction) {
        Method f6;
        Intrinsics.d(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC1201t c32 = ((InterfaceC1201t) Ck.f.t(possiblySubstitutedFunction)).c3();
        Intrinsics.c(c32, "unwrapFakeOverride(possi…titutedFunction).original");
        if (c32 instanceof Ok.b) {
            Ok.b bVar = (Ok.b) c32;
            AbstractC0105b j12 = bVar.j1();
            if (j12 instanceof C5005y) {
                C0113j c0113j = yk.h.f58562a;
                yk.e d7 = yk.h.d((C5005y) j12, bVar.p0(), bVar.j0());
                if (d7 != null) {
                    return new C0954k(d7);
                }
            }
            if (j12 instanceof C4993l) {
                C0113j c0113j2 = yk.h.f58562a;
                yk.e a2 = yk.h.a((C4993l) j12, bVar.p0(), bVar.j0());
                if (a2 != null) {
                    InterfaceC1191j j10 = possiblySubstitutedFunction.j();
                    Intrinsics.c(j10, "possiblySubstitutedFunction.containingDeclaration");
                    return Ck.h.b(j10) ? new C0954k(a2) : new C0953j(a2);
                }
            }
            return a(c32);
        }
        if (c32 instanceof lk.e) {
            InterfaceC1170N b7 = ((lk.e) c32).b();
            fk.g gVar = b7 instanceof fk.g ? (fk.g) b7 : null;
            gk.v a10 = gVar != null ? gVar.a() : null;
            C3401A c3401a = a10 instanceof C3401A ? (C3401A) a10 : null;
            if (c3401a != null && (f6 = c3401a.f()) != null) {
                return new C0952i(f6);
            }
            throw new r0("Incorrect resolution sequence for Java method " + c32);
        }
        if (!(c32 instanceof lk.b)) {
            if (!Ck.n.o(c32) && !Ck.n.p(c32)) {
                C5435f name = ((AbstractC3017m) c32).getName();
                C5435f c5435f = Zj.a.f19331e;
                if (!Intrinsics.areEqual(name, AbstractC5192a.x()) || !c32.o0().isEmpty()) {
                    throw new r0("Unknown origin of " + c32 + " (" + c32.getClass() + ')');
                }
            }
            return a(c32);
        }
        InterfaceC1170N b8 = ((lk.b) c32).b();
        fk.g gVar2 = b8 instanceof fk.g ? (fk.g) b8 : null;
        Object a11 = gVar2 != null ? gVar2.a() : null;
        if (a11 instanceof gk.u) {
            return new C0951h(((gk.u) a11).f());
        }
        if (a11 instanceof gk.r) {
            gk.r rVar = (gk.r) a11;
            if (rVar.g()) {
                return new C0950g(rVar.b());
            }
        }
        throw new r0("Incorrect resolution sequence for Java constructor " + c32 + " (" + a11 + ')');
    }
}
