package Rk;

import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.C0735p;
import Qk.C0743y;
import Qk.F;
import Qk.I;
import Qk.P;
import Qk.Q;
import Qk.S;
import Qk.U;
import Qk.V;
import Qk.a0;
import Qk.c0;
import Qk.e0;
import ak.C1202u;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import com.google.android.gms.internal.auth.AbstractC2093y;
import h1.AbstractC3533l;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import mi.AbstractC4307q;
import zk.C5432c;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final D2.a f14589a = new D2.a("KotlinTypeRefiner", 5, false);

    public static boolean A(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            return ((Q) receiver).l();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean B(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof AbstractC0744z) {
            return AbstractC0722c.j((AbstractC0744z) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean C(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            InterfaceC1188g j10 = ((Q) receiver).j();
            InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            return (interfaceC1186e != null ? interfaceC1186e.M0() : null) instanceof C1202u;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean D(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            return receiver instanceof Ek.n;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean E(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            return receiver instanceof C0743y;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean F(Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            return ((F) receiver).y();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean G(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            return Xj.h.H((Q) receiver, Xj.m.f18453b);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean H(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof AbstractC0744z) {
            return c0.f((AbstractC0744z) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean I(Tk.d dVar) {
        if (dVar instanceof AbstractC0744z) {
            return Xj.h.E((AbstractC0744z) dVar);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(dVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, dVar.getClass(), sb2).toString());
    }

    public static boolean J(Tk.b bVar) {
        if (bVar instanceof h) {
            return ((h) bVar).f14595g;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(bVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, bVar.getClass(), sb2).toString());
    }

    public static boolean K(U receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof U) {
            return receiver.c();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void L(Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void M(Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static F N(AbstractC0738t abstractC0738t) {
        if (abstractC0738t instanceof AbstractC0738t) {
            return abstractC0738t.f13054b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(abstractC0738t);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, abstractC0738t.getClass(), sb2).toString());
    }

    public static e0 O(Tk.b bVar) {
        if (bVar instanceof h) {
            return ((h) bVar).f14592d;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(bVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, bVar.getClass(), sb2).toString());
    }

    public static e0 P(Tk.c cVar) {
        if (cVar instanceof e0) {
            return AbstractC0722c.m((e0) cVar, false);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(cVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, cVar.getClass(), sb2).toString());
    }

    public static F Q(C0735p c0735p) {
        if (c0735p instanceof C0735p) {
            return c0735p.f13049b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(c0735p);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, c0735p.getClass(), sb2).toString());
    }

    public static int R(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            return ((Q) receiver).getParameters().size();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static Collection S(b bVar, Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        Q a02 = bVar.a0(receiver);
        if (a02 instanceof Ek.n) {
            return ((Ek.n) a02).f4303a;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static U T(Dk.b receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof i) {
            return ((i) receiver).f14596a;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a U(b bVar, Tk.d dVar) {
        if (dVar instanceof F) {
            AbstractC0744z abstractC0744z = (AbstractC0744z) dVar;
            return new a(bVar, new a0(S.f13009b.f(abstractC0744z.x(), abstractC0744z.t())));
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(dVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, dVar.getClass(), sb2).toString());
    }

    public static Collection V(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            Collection k10 = ((Q) receiver).k();
            Intrinsics.c(k10, "this.supertypes");
            return k10;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static Q W(Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            return ((F) receiver).x();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static i X(Tk.b receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof h) {
            return ((h) receiver).f14591c;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static F Y(AbstractC0738t abstractC0738t) {
        if (abstractC0738t instanceof AbstractC0738t) {
            return abstractC0738t.f13055c;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(abstractC0738t);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, abstractC0738t.getClass(), sb2).toString());
    }

    public static F Z(Tk.d receiver, boolean z5) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            return ((F) receiver).B(z5);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i10) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static Tk.c a0(b bVar, Tk.c cVar) {
        if (cVar instanceof Tk.d) {
            return bVar.b((Tk.d) cVar, true);
        }
        if (!(cVar instanceof AbstractC0738t)) {
            throw new IllegalStateException("sealed");
        }
        AbstractC0738t abstractC0738t = (AbstractC0738t) cVar;
        return bVar.v0(bVar.b(bVar.n(abstractC0738t), true), bVar.b(bVar.r0(abstractC0738t), true));
    }

    public static boolean b(Tk.f c12, Tk.f c2) {
        Intrinsics.d(c12, "c1");
        Intrinsics.d(c2, "c2");
        if (!(c12 instanceof Q)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(c12);
            sb2.append(", ");
            throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, c12.getClass(), sb2).toString());
        }
        if (c2 instanceof Q) {
            return Intrinsics.areEqual(c12, c2);
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(c2);
        sb3.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, c2.getClass(), sb3).toString());
    }

    public static int c(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof AbstractC0744z) {
            return ((AbstractC0744z) receiver).t().size();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static Tk.e d(Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            return (Tk.e) receiver;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static Tk.b e(b bVar, Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            if (receiver instanceof I) {
                return bVar.z0(((I) receiver).f12987b);
            }
            if (receiver instanceof h) {
                return (h) receiver;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static C0735p f(Tk.d receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof F) {
            if (receiver instanceof C0735p) {
                return (C0735p) receiver;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static AbstractC0738t g(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof AbstractC0744z) {
            e0 A9 = ((AbstractC0744z) receiver).A();
            if (A9 instanceof AbstractC0738t) {
                return (AbstractC0738t) A9;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static F h(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof AbstractC0744z) {
            e0 A9 = ((AbstractC0744z) receiver).A();
            if (A9 instanceof F) {
                return (F) A9;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static V i(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof AbstractC0744z) {
            return Ol.l.m((AbstractC0744z) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Qk.F j(Tk.d r13) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Rk.g.j(Tk.d):Qk.F");
    }

    public static int k(Tk.b bVar) {
        if (bVar instanceof h) {
            return ((h) bVar).f14590b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(bVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, bVar.getClass(), sb2).toString());
    }

    public static P l(boolean z5, e eVar, int i10) {
        if ((i10 & 8) != 0) {
            eVar = e.f14587a;
        }
        return new P(z5, true, m.f14606a, eVar, f.f14588a);
    }

    public static e0 m(b bVar, Tk.d lowerBound, Tk.d upperBound) {
        Intrinsics.d(lowerBound, "lowerBound");
        Intrinsics.d(upperBound, "upperBound");
        if (!(lowerBound instanceof F)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(bVar);
            sb2.append(", ");
            throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, bVar.getClass(), sb2).toString());
        }
        if (upperBound instanceof F) {
            return C.a((F) lowerBound, (F) upperBound);
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(bVar);
        sb3.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, bVar.getClass(), sb3).toString());
    }

    public static final String n(Q q5) {
        StringBuilder sb2 = new StringBuilder();
        o(sb2, "type: " + q5);
        o(sb2, "hashCode: " + q5.hashCode());
        o(sb2, "javaClass: " + q5.getClass().getCanonicalName());
        for (InterfaceC1191j j10 = q5.j(); j10 != null; j10 = j10.j()) {
            o(sb2, "fqName: ".concat(Bk.o.f2113a.w(j10)));
            o(sb2, "javaClass: " + j10.getClass().getCanonicalName());
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public static final void o(StringBuilder sb2, String str) {
        Intrinsics.d(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
    }

    public static U p(Tk.c receiver, int i10) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof AbstractC0744z) {
            return (U) ((AbstractC0744z) receiver).t().get(i10);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static InterfaceC1173Q q(Tk.f receiver, int i10) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            Object obj = ((Q) receiver).getParameters().get(i10);
            Intrinsics.c(obj, "this.parameters[index]");
            return (InterfaceC1173Q) obj;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static e0 r(U receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof U) {
            return receiver.b().A();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static InterfaceC1173Q s(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            InterfaceC1188g j10 = ((Q) receiver).j();
            if (j10 instanceof InterfaceC1173Q) {
                return (InterfaceC1173Q) j10;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static int t(U receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof U) {
            int a2 = receiver.a();
            AbstractC3533l.z(a2, "this.projectionKind");
            return AbstractC2093y.l(a2);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean u(Tk.c receiver, C5432c fqName) {
        Intrinsics.d(receiver, "$receiver");
        Intrinsics.d(fqName, "fqName");
        if (receiver instanceof AbstractC0744z) {
            return ((AbstractC0744z) receiver).getAnnotations().y0(fqName);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean v(InterfaceC1173Q interfaceC1173Q, Tk.f fVar) {
        if (fVar == null ? true : fVar instanceof Q) {
            return Ol.l.M(interfaceC1173Q, (Q) fVar, 4);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC1173Q);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, interfaceC1173Q.getClass(), sb2).toString());
    }

    public static boolean w(Tk.d a2, Tk.d b7) {
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        if (!(a2 instanceof F)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(a2);
            sb2.append(", ");
            throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, a2.getClass(), sb2).toString());
        }
        if (b7 instanceof F) {
            return ((F) a2).t() == ((F) b7).t();
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(b7);
        sb3.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, b7.getClass(), sb3).toString());
    }

    public static boolean x(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            return Xj.h.H((Q) receiver, Xj.m.f18451a);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean y(Tk.f receiver) {
        Intrinsics.d(receiver, "$receiver");
        if (receiver instanceof Q) {
            return ((Q) receiver).j() instanceof InterfaceC1186e;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
    }

    public static boolean z(Tk.f fVar) {
        if (fVar instanceof Q) {
            InterfaceC1188g j10 = ((Q) fVar).j();
            InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            return (interfaceC1186e == null || interfaceC1186e.p() != 1 || interfaceC1186e.P1() == 3 || interfaceC1186e.P1() == 4 || interfaceC1186e.P1() == 5) ? false : true;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(fVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, fVar.getClass(), sb2).toString());
    }
}
