package Bk;

import A.s0;
import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C0720a;
import Qk.C0735p;
import Qk.C0743y;
import Qk.Q;
import Qk.U;
import Qk.c0;
import Qk.e0;
import ak.AbstractC1196o;
import ak.AbstractC1204w;
import ak.C1158B;
import ak.C1195n;
import ak.InterfaceC1160D;
import ak.InterfaceC1165I;
import ak.InterfaceC1168L;
import ak.InterfaceC1173Q;
import ak.InterfaceC1179X;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import ak.InterfaceC1205x;
import ak.InterfaceC1206y;
import androidx.room.I;
import bk.EnumC1532d;
import bk.InterfaceC1529a;
import bk.InterfaceC1530b;
import dk.C3013i;
import dk.J;
import dk.K;
import dk.S;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import vi.C5066c;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class t extends o implements v {

    /* renamed from: d, reason: collision with root package name */
    public final z f2121d;

    /* renamed from: e, reason: collision with root package name */
    public final Lazy f2122e = LazyKt.lazy(new A.D(1, this));

    public t(z zVar) {
        this.f2121d = zVar;
    }

    public static void X(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    public static boolean j0(AbstractC0744z abstractC0744z) {
        if (!za.i.U(abstractC0744z)) {
            return false;
        }
        List t9 = abstractC0744z.t();
        if ((t9 instanceof Collection) && t9.isEmpty()) {
            return true;
        }
        Iterator it = t9.iterator();
        while (it.hasNext()) {
            if (((U) it.next()).c()) {
                return false;
            }
        }
        return true;
    }

    public static final void n(t tVar, InterfaceC1168L interfaceC1168L, StringBuilder sb2) {
        boolean r5 = tVar.r();
        z zVar = tVar.f2121d;
        if (!r5) {
            x xVar = zVar.f2172g;
            Rj.x[] xVarArr = z.f2143W;
            if (!((Boolean) xVar.getValue(zVar, xVarArr[5])).booleanValue()) {
                if (tVar.q().contains(u.ANNOTATIONS)) {
                    tVar.y(sb2, interfaceC1168L, null);
                    dk.r T12 = interfaceC1168L.T1();
                    if (T12 != null) {
                        tVar.y(sb2, T12, EnumC1532d.FIELD);
                    }
                    dk.r B02 = interfaceC1168L.B0();
                    if (B02 != null) {
                        tVar.y(sb2, B02, EnumC1532d.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((E) zVar.f2150G.getValue(zVar, xVarArr[31])) == E.f2089b) {
                        J g8 = interfaceC1168L.g();
                        if (g8 != null) {
                            tVar.y(sb2, g8, EnumC1532d.PROPERTY_GETTER);
                        }
                        K h6 = interfaceC1168L.h();
                        if (h6 != null) {
                            tVar.y(sb2, h6, EnumC1532d.PROPERTY_SETTER);
                            List o02 = h6.o0();
                            Intrinsics.c(o02, "setter.valueParameters");
                            S it = (S) CollectionsKt.r0(o02);
                            Intrinsics.c(it, "it");
                            tVar.y(sb2, it, EnumC1532d.SETTER_PARAMETER);
                        }
                    }
                }
                List U12 = interfaceC1168L.U1();
                Intrinsics.c(U12, "property.contextReceiverParameters");
                tVar.C(sb2, U12);
                C1195n visibility = interfaceC1168L.getVisibility();
                Intrinsics.c(visibility, "property.visibility");
                tVar.h0(visibility, sb2);
                tVar.N(sb2, tVar.q().contains(u.CONST) && interfaceC1168L.b1(), "const");
                tVar.K(interfaceC1168L, sb2);
                tVar.M(interfaceC1168L, sb2);
                tVar.S(interfaceC1168L, sb2);
                tVar.N(sb2, tVar.q().contains(u.LATEINIT) && interfaceC1168L.V1(), "lateinit");
                tVar.J(interfaceC1168L, sb2);
            }
            tVar.e0(interfaceC1168L, sb2, false);
            List typeParameters = interfaceC1168L.getTypeParameters();
            Intrinsics.c(typeParameters, "property.typeParameters");
            tVar.d0(typeParameters, sb2, true);
            tVar.V(interfaceC1168L, sb2);
        }
        tVar.P(interfaceC1168L, sb2, true);
        sb2.append(": ");
        AbstractC0744z type = interfaceC1168L.getType();
        Intrinsics.c(type, "property.type");
        sb2.append(tVar.Y(type));
        tVar.W(interfaceC1168L, sb2);
        tVar.H(interfaceC1168L, sb2);
        List typeParameters2 = interfaceC1168L.getTypeParameters();
        Intrinsics.c(typeParameters2, "property.typeParameters");
        tVar.i0(sb2, typeParameters2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0054 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int v(ak.InterfaceC1205x r6) {
        /*
            boolean r0 = r6 instanceof ak.InterfaceC1186e
            r1 = 4
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L10
            ak.e r6 = (ak.InterfaceC1186e) r6
            int r6 = r6.P1()
            if (r6 != r2) goto L57
            goto L54
        L10:
            ak.j r0 = r6.j()
            boolean r4 = r0 instanceof ak.InterfaceC1186e
            if (r4 == 0) goto L1b
            ak.e r0 = (ak.InterfaceC1186e) r0
            goto L1c
        L1b:
            r0 = 0
        L1c:
            if (r0 != 0) goto L1f
            goto L57
        L1f:
            boolean r4 = r6 instanceof ak.InterfaceC1184c
            if (r4 != 0) goto L24
            goto L57
        L24:
            ak.c r6 = (ak.InterfaceC1184c) r6
            java.util.Collection r4 = r6.k()
            java.lang.String r5 = "this.overriddenDescriptors"
            kotlin.jvm.internal.Intrinsics.c(r4, r5)
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L3c
            int r4 = r0.p()
            if (r4 == r3) goto L3c
            goto L55
        L3c:
            int r0 = r0.P1()
            if (r0 != r2) goto L57
            ak.n r0 = r6.getVisibility()
            ak.n r2 = ak.AbstractC1196o.f20038a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L57
            int r6 = r6.p()
            if (r6 != r1) goto L55
        L54:
            return r1
        L55:
            r6 = 3
            return r6
        L57:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Bk.t.v(ak.x):int");
    }

    public final void A(InterfaceC1189h interfaceC1189h, StringBuilder sb2) {
        List o3 = interfaceC1189h.o();
        Intrinsics.c(o3, "classifier.declaredTypeParameters");
        List parameters = interfaceC1189h.v().getParameters();
        Intrinsics.c(parameters, "classifier.typeConstructor.parameters");
        if (u() && interfaceC1189h.f() && parameters.size() > o3.size()) {
            sb2.append(" /*captured type parameters: ");
            c0(sb2, parameters.subList(o3.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    public final String B(Ek.g gVar) {
        if (gVar instanceof Ek.b) {
            return CollectionsKt.T((Iterable) ((Ek.b) gVar).f4298a, ", ", "{", "}", new p(this, 1), 24);
        }
        if (gVar instanceof Ek.a) {
            return StringsKt.N1(x((InterfaceC1530b) ((Ek.a) gVar).f4298a, null), "@");
        }
        if (!(gVar instanceof Ek.s)) {
            return gVar.toString();
        }
        Ek.r rVar = (Ek.r) ((Ek.s) gVar).f4298a;
        if (rVar instanceof Ek.p) {
            return ((Ek.p) rVar).f4305a + "::class";
        }
        if (!(rVar instanceof Ek.q)) {
            throw new NoWhenBranchMatchedException();
        }
        Ek.f fVar = ((Ek.q) rVar).f4306a;
        String b7 = fVar.f4296a.b().b();
        int i10 = fVar.f4297b;
        for (int i11 = 0; i11 < i10; i11++) {
            b7 = Rh.C.i('>', "kotlin.Array<", b7);
        }
        return j0.f.h(b7, "::class");
    }

    public final void C(StringBuilder sb2, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            dk.u uVar = (dk.u) it.next();
            y(sb2, uVar, EnumC1532d.RECEIVER);
            AbstractC0744z type = uVar.getType();
            Intrinsics.c(type, "contextReceiver.type");
            sb2.append(G(type));
            if (i10 == CollectionsKt.O(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    public final void D(StringBuilder sb2, Qk.F f6) {
        y(sb2, f6, null);
        if (AbstractC0722c.j(f6)) {
            boolean z5 = f6 instanceof Sk.f;
            z zVar = this.f2121d;
            if (z5 && ((Sk.f) f6).f15116d.f15152b && ((Boolean) zVar.f2163T.getValue(zVar, z.f2143W[45])).booleanValue()) {
                Sk.i iVar = Sk.i.f15153a;
                if (z5) {
                    boolean z6 = ((Sk.f) f6).f15116d.f15152b;
                }
                Q x10 = f6.x();
                Intrinsics.b(x10, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(E(((Sk.g) x10).f15122b[0]));
            } else {
                if (!z5 || ((Boolean) zVar.f2165V.getValue(zVar, z.f2143W[47])).booleanValue()) {
                    sb2.append(f6.x().toString());
                } else {
                    sb2.append(((Sk.f) f6).f15120h);
                }
                sb2.append(Z(f6.t()));
            }
        } else {
            Q x11 = f6.x();
            InterfaceC1188g j10 = f6.x().j();
            C5066c a2 = AbstractC1204w.a(f6, j10 instanceof InterfaceC1189h ? (InterfaceC1189h) j10 : null, 0);
            if (a2 == null) {
                sb2.append(a0(x11));
                sb2.append(Z(f6.t()));
            } else {
                U(sb2, a2);
            }
        }
        if (f6.y()) {
            sb2.append("?");
        }
        if (f6 instanceof C0735p) {
            sb2.append(" & Any");
        }
    }

    public final String E(String str) {
        int ordinal = s().ordinal();
        if (ordinal == 0) {
            return str;
        }
        if (ordinal == 1) {
            return A.B.m("<font color=red><b>", str, "</b></font>");
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String F(String lowerRendered, String upperRendered, Xj.h hVar) {
        Intrinsics.d(lowerRendered, "lowerRendered");
        Intrinsics.d(upperRendered, "upperRendered");
        if (com.bumptech.glide.c.Q(lowerRendered, upperRendered)) {
            return kotlin.text.p.m1(upperRendered, "(", false) ? A.B.m("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        String a2 = StringsKt.a2(p().a(hVar.i(Xj.m.f18426B), this), "Collection");
        String K5 = com.bumptech.glide.c.K(lowerRendered, a2.concat("Mutable"), upperRendered, a2, a2.concat("(Mutable)"));
        if (K5 != null) {
            return K5;
        }
        String K9 = com.bumptech.glide.c.K(lowerRendered, a2.concat("MutableMap.MutableEntry"), upperRendered, a2.concat("Map.Entry"), a2.concat("(Mutable)Map.(Mutable)Entry"));
        if (K9 != null) {
            return K9;
        }
        String a22 = StringsKt.a2(p().a(hVar.j("Array"), this), "Array");
        String K10 = com.bumptech.glide.c.K(lowerRendered, a22.concat(o("Array<")), upperRendered, a22.concat(o("Array<out ")), a22.concat(o("Array<(out) ")));
        if (K10 != null) {
            return K10;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    public final String G(AbstractC0744z abstractC0744z) {
        String Y10 = Y(abstractC0744z);
        return ((!j0(abstractC0744z) || c0.f(abstractC0744z)) && !(abstractC0744z instanceof C0735p)) ? Y10 : Rh.C.i(')', "(", Y10);
    }

    public final void H(InterfaceC1179X interfaceC1179X, StringBuilder sb2) {
        Ek.g B12;
        z zVar = this.f2121d;
        if (!((Boolean) zVar.u.getValue(zVar, z.f2143W[19])).booleanValue() || (B12 = interfaceC1179X.B1()) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(o(B(B12)));
    }

    public final String I(String str) {
        int ordinal = s().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            z zVar = this.f2121d;
            if (!((Boolean) zVar.f2164U.getValue(zVar, z.f2143W[46])).booleanValue()) {
                return A.B.m("<b>", str, "</b>");
            }
        }
        return str;
    }

    public final void J(InterfaceC1184c interfaceC1184c, StringBuilder sb2) {
        String str;
        if (q().contains(u.MEMBER_KIND) && u() && interfaceC1184c.l() != 1) {
            sb2.append("/*");
            int l10 = interfaceC1184c.l();
            if (l10 == 1) {
                str = "DECLARATION";
            } else if (l10 == 2) {
                str = "FAKE_OVERRIDE";
            } else if (l10 == 3) {
                str = "DELEGATION";
            } else {
                if (l10 != 4) {
                    throw null;
                }
                str = "SYNTHESIZED";
            }
            sb2.append(Cm.l.K(str));
            sb2.append("*/ ");
        }
    }

    public final void K(InterfaceC1205x interfaceC1205x, StringBuilder sb2) {
        N(sb2, interfaceC1205x.isExternal(), "external");
        boolean z5 = false;
        N(sb2, q().contains(u.EXPECT) && interfaceC1205x.r1(), "expect");
        if (q().contains(u.ACTUAL) && interfaceC1205x.P0()) {
            z5 = true;
        }
        N(sb2, z5, "actual");
    }

    public final void L(int i10, int i11, StringBuilder sb2) {
        String str;
        z zVar = this.f2121d;
        if (((Boolean) zVar.f2179p.getValue(zVar, z.f2143W[14])).booleanValue() || i10 != i11) {
            boolean contains = q().contains(u.MODALITY);
            if (i10 == 1) {
                str = "FINAL";
            } else if (i10 == 2) {
                str = "SEALED";
            } else if (i10 == 3) {
                str = "OPEN";
            } else {
                if (i10 != 4) {
                    throw null;
                }
                str = "ABSTRACT";
            }
            N(sb2, contains, Cm.l.K(str));
        }
    }

    public final void M(InterfaceC1184c interfaceC1184c, StringBuilder sb2) {
        if (Ck.f.s(interfaceC1184c) && interfaceC1184c.p() == 1) {
            return;
        }
        z zVar = this.f2121d;
        if (((C) zVar.f2144A.getValue(zVar, z.f2143W[25])) == C.f2081a && interfaceC1184c.p() == 3 && !interfaceC1184c.k().isEmpty()) {
            return;
        }
        int p10 = interfaceC1184c.p();
        AbstractC3533l.z(p10, "callable.modality");
        L(p10, v(interfaceC1184c), sb2);
    }

    public final void N(StringBuilder sb2, boolean z5, String str) {
        if (z5) {
            sb2.append(I(str));
            sb2.append(" ");
        }
    }

    public final String O(C5435f c5435f, boolean z5) {
        String o3 = o(com.bumptech.glide.c.I(c5435f));
        z zVar = this.f2121d;
        return (((Boolean) zVar.f2164U.getValue(zVar, z.f2143W[46])).booleanValue() && s() == H.f2092b && z5) ? A.B.m("<b>", o3, "</b>") : o3;
    }

    public final void P(InterfaceC1191j interfaceC1191j, StringBuilder sb2, boolean z5) {
        C5435f name = interfaceC1191j.getName();
        Intrinsics.c(name, "descriptor.name");
        sb2.append(O(name, z5));
    }

    public final void Q(StringBuilder sb2, AbstractC0744z abstractC0744z) {
        e0 A9 = abstractC0744z.A();
        C0720a c0720a = A9 instanceof C0720a ? (C0720a) A9 : null;
        if (c0720a == null) {
            R(sb2, abstractC0744z);
            return;
        }
        Qk.F f6 = c0720a.f13015b;
        z zVar = this.f2121d;
        x xVar = zVar.f2160Q;
        Rj.x[] xVarArr = z.f2143W;
        if (((Boolean) xVar.getValue(zVar, xVarArr[41])).booleanValue()) {
            R(sb2, f6);
            return;
        }
        R(sb2, c0720a.f13016c);
        if (((Boolean) zVar.f2159P.getValue(zVar, xVarArr[40])).booleanValue()) {
            H s6 = s();
            F f10 = H.f2092b;
            if (s6 == f10) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* = ");
            R(sb2, f6);
            sb2.append(" */");
            if (s() == f10) {
                sb2.append("</i></font>");
            }
        }
    }

    public final void R(StringBuilder sb2, AbstractC0744z abstractC0744z) {
        C5435f c5435f;
        String o3;
        z zVar = this.f2121d;
        if ((abstractC0744z instanceof Qk.D) && zVar.n()) {
            Pk.i iVar = ((Qk.D) abstractC0744z).f12979d;
            if (iVar.f12495c == Pk.k.f12499a || iVar.f12495c == Pk.k.f12500b) {
                sb2.append("<Not computed yet>");
                return;
            }
        }
        e0 A9 = abstractC0744z.A();
        if (A9 instanceof AbstractC0738t) {
            sb2.append(((AbstractC0738t) A9).G(this, this));
            return;
        }
        if (A9 instanceof Qk.F) {
            Qk.F f6 = (Qk.F) A9;
            if (Intrinsics.areEqual(f6, c0.f13021b) || f6.x() == c0.f13020a.f15114b) {
                sb2.append("???");
                return;
            }
            Q x10 = f6.x();
            if ((x10 instanceof Sk.g) && ((Sk.g) x10).f15121a == Sk.h.UNINFERRED_TYPE_VARIABLE) {
                if (!((Boolean) zVar.f2183t.getValue(zVar, z.f2143W[18])).booleanValue()) {
                    sb2.append("???");
                    return;
                }
                Q x11 = f6.x();
                Intrinsics.b(x11, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(E(((Sk.g) x11).f15122b[0]));
                return;
            }
            if (AbstractC0722c.j(f6)) {
                D(sb2, f6);
                return;
            }
            if (!j0(f6)) {
                D(sb2, f6);
                return;
            }
            int length = sb2.length();
            ((t) this.f2122e.getValue()).y(sb2, f6, null);
            boolean z5 = sb2.length() != length;
            AbstractC0744z P5 = za.i.P(f6);
            List A10 = za.i.A(f6);
            if (!A10.isEmpty()) {
                sb2.append("context(");
                Iterator it = A10.subList(0, CollectionsKt.O(A10)).iterator();
                while (it.hasNext()) {
                    Q(sb2, (AbstractC0744z) it.next());
                    sb2.append(", ");
                }
                Q(sb2, (AbstractC0744z) CollectionsKt.V(A10));
                sb2.append(") ");
            }
            boolean Y10 = za.i.Y(f6);
            boolean y6 = f6.y();
            boolean z6 = y6 || (z5 && P5 != null);
            if (z6) {
                if (Y10) {
                    sb2.insert(length, '(');
                } else {
                    if (z5) {
                        I.o1(StringsKt.H1(sb2));
                        if (sb2.charAt(StringsKt.C1(sb2) - 1) != ')') {
                            sb2.insert(StringsKt.C1(sb2), "()");
                        }
                    }
                    sb2.append("(");
                }
            }
            N(sb2, Y10, "suspend");
            if (P5 != null) {
                boolean z10 = (j0(P5) && !P5.y()) || za.i.Y(P5) || !P5.getAnnotations().isEmpty() || (P5 instanceof C0735p);
                if (z10) {
                    sb2.append("(");
                }
                Q(sb2, P5);
                if (z10) {
                    sb2.append(")");
                }
                sb2.append(".");
            }
            sb2.append("(");
            if (!za.i.U(f6) || f6.getAnnotations().E0(Xj.m.f18465p) == null || f6.t().size() > 1) {
                int i10 = 0;
                for (U typeProjection : za.i.S(f6)) {
                    int i11 = i10 + 1;
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    if (((Boolean) zVar.f2162S.getValue(zVar, z.f2143W[43])).booleanValue()) {
                        AbstractC0744z b7 = typeProjection.b();
                        Intrinsics.c(b7, "typeProjection.type");
                        c5435f = za.i.u(b7);
                    } else {
                        c5435f = null;
                    }
                    if (c5435f != null) {
                        sb2.append(O(c5435f, false));
                        sb2.append(": ");
                    }
                    Intrinsics.d(typeProjection, "typeProjection");
                    StringBuilder sb3 = new StringBuilder();
                    CollectionsKt.S(kotlin.collections.o.h(typeProjection), sb3, ", ", null, null, new p(this, 0), 60);
                    String sb4 = sb3.toString();
                    Intrinsics.c(sb4, "StringBuilder().apply(builderAction).toString()");
                    sb2.append(sb4);
                    i10 = i11;
                }
            } else {
                sb2.append("???");
            }
            sb2.append(") ");
            int ordinal = s().ordinal();
            if (ordinal == 0) {
                o3 = o("->");
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                o3 = "&rarr;";
            }
            sb2.append(o3);
            sb2.append(" ");
            za.i.U(f6);
            AbstractC0744z b8 = ((U) CollectionsKt.V(f6.t())).b();
            Intrinsics.c(b8, "arguments.last().type");
            Q(sb2, b8);
            if (z6) {
                sb2.append(")");
            }
            if (y6) {
                sb2.append("?");
            }
        }
    }

    public final void S(InterfaceC1184c interfaceC1184c, StringBuilder sb2) {
        if (q().contains(u.OVERRIDE) && !interfaceC1184c.k().isEmpty()) {
            z zVar = this.f2121d;
            if (((C) zVar.f2144A.getValue(zVar, z.f2143W[25])) != C.f2082b) {
                N(sb2, true, "override");
                if (u()) {
                    sb2.append("/*");
                    sb2.append(interfaceC1184c.k().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    public final void T(C5432c c5432c, String str, StringBuilder sb2) {
        sb2.append(I(str));
        C5434e i10 = c5432c.i();
        Intrinsics.c(i10, "fqName.toUnsafe()");
        String o3 = o(com.bumptech.glide.c.J(i10.e()));
        if (o3.length() > 0) {
            sb2.append(" ");
            sb2.append(o3);
        }
    }

    public final void U(StringBuilder sb2, C5066c c5066c) {
        C5066c c5066c2 = (C5066c) c5066c.f56858d;
        InterfaceC1189h interfaceC1189h = (InterfaceC1189h) c5066c.f56856b;
        if (c5066c2 != null) {
            U(sb2, c5066c2);
            sb2.append('.');
            C5435f name = interfaceC1189h.getName();
            Intrinsics.c(name, "possiblyInnerType.classifierDescriptor.name");
            sb2.append(O(name, false));
        } else {
            Q v10 = interfaceC1189h.v();
            Intrinsics.c(v10, "possiblyInnerType.classi…escriptor.typeConstructor");
            sb2.append(a0(v10));
        }
        sb2.append(Z((List) c5066c.f56857c));
    }

    public final void V(InterfaceC1184c interfaceC1184c, StringBuilder sb2) {
        dk.u A02 = interfaceC1184c.A0();
        if (A02 != null) {
            y(sb2, A02, EnumC1532d.RECEIVER);
            AbstractC0744z type = A02.getType();
            Intrinsics.c(type, "receiver.type");
            sb2.append(G(type));
            sb2.append(".");
        }
    }

    public final void W(InterfaceC1184c interfaceC1184c, StringBuilder sb2) {
        dk.u A02;
        z zVar = this.f2121d;
        if (((Boolean) zVar.f2148E.getValue(zVar, z.f2143W[29])).booleanValue() && (A02 = interfaceC1184c.A0()) != null) {
            sb2.append(" on ");
            AbstractC0744z type = A02.getType();
            Intrinsics.c(type, "receiver.type");
            sb2.append(Y(type));
        }
    }

    public final String Y(AbstractC0744z type) {
        Intrinsics.d(type, "type");
        StringBuilder sb2 = new StringBuilder();
        z zVar = this.f2121d;
        Q(sb2, (AbstractC0744z) ((Function1) zVar.f2186x.getValue(zVar, z.f2143W[22])).invoke(type));
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public final String Z(List typeArguments) {
        Intrinsics.d(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o("<"));
        CollectionsKt.S(typeArguments, sb2, ", ", null, null, new p(this, 0), 60);
        sb2.append(o(">"));
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    @Override // Bk.v
    public final void a() {
        this.f2121d.a();
    }

    public final String a0(Q typeConstructor) {
        Intrinsics.d(typeConstructor, "typeConstructor");
        InterfaceC1188g klass = typeConstructor.j();
        if (klass instanceof InterfaceC1173Q ? true : klass instanceof InterfaceC1186e ? true : klass instanceof Ok.t) {
            Intrinsics.d(klass, "klass");
            return Sk.i.f(klass) ? klass.v().toString() : p().a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof C0743y ? ((C0743y) typeConstructor).b(s.f2120c) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // Bk.v
    public final void b() {
        this.f2121d.b();
    }

    public final void b0(InterfaceC1173Q interfaceC1173Q, StringBuilder sb2, boolean z5) {
        String str;
        if (z5) {
            sb2.append(o("<"));
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(interfaceC1173Q.getIndex());
            sb2.append("*/ ");
        }
        N(sb2, interfaceC1173Q.R(), "reified");
        int X10 = interfaceC1173Q.X();
        if (X10 == 1) {
            str = "";
        } else if (X10 == 2) {
            str = "in";
        } else {
            if (X10 != 3) {
                throw null;
            }
            str = "out";
        }
        boolean z6 = true;
        N(sb2, str.length() > 0, str);
        y(sb2, interfaceC1173Q, null);
        P(interfaceC1173Q, sb2, z5);
        int size = interfaceC1173Q.getUpperBounds().size();
        if ((size > 1 && !z5) || size == 1) {
            AbstractC0744z abstractC0744z = (AbstractC0744z) interfaceC1173Q.getUpperBounds().iterator().next();
            if (abstractC0744z == null) {
                Xj.h.a(141);
                throw null;
            }
            if (!Xj.h.w(abstractC0744z) || !abstractC0744z.y()) {
                sb2.append(" : ");
                sb2.append(Y(abstractC0744z));
            }
        } else if (z5) {
            for (AbstractC0744z abstractC0744z2 : interfaceC1173Q.getUpperBounds()) {
                if (abstractC0744z2 == null) {
                    Xj.h.a(141);
                    throw null;
                }
                if (!Xj.h.w(abstractC0744z2) || !abstractC0744z2.y()) {
                    if (z6) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(Y(abstractC0744z2));
                    z6 = false;
                }
            }
        }
        if (z5) {
            sb2.append(o(">"));
        }
    }

    @Override // Bk.v
    public final void c() {
        this.f2121d.c();
    }

    public final void c0(StringBuilder sb2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b0((InterfaceC1173Q) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    @Override // Bk.v
    public final void d() {
        this.f2121d.d();
    }

    public final void d0(List list, StringBuilder sb2, boolean z5) {
        z zVar = this.f2121d;
        if (((Boolean) zVar.f2184v.getValue(zVar, z.f2143W[20])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(o("<"));
        c0(sb2, list);
        sb2.append(o(">"));
        if (z5) {
            sb2.append(" ");
        }
    }

    @Override // Bk.v
    public final Set e() {
        return this.f2121d.e();
    }

    public final void e0(InterfaceC1179X interfaceC1179X, StringBuilder sb2, boolean z5) {
        if (z5 || !(interfaceC1179X instanceof S)) {
            sb2.append(I(interfaceC1179X.z0() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // Bk.v
    public final void f() {
        this.f2121d.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f0(dk.S r11, boolean r12, java.lang.StringBuilder r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Bk.t.f0(dk.S, boolean, java.lang.StringBuilder, boolean):void");
    }

    @Override // Bk.v
    public final void g() {
        this.f2121d.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0025, code lost:
    
        if (r9 == false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0(java.util.Collection r8, boolean r9, java.lang.StringBuilder r10) {
        /*
            r7 = this;
            Bk.z r0 = r7.f2121d
            Bk.x r1 = r0.f2147D
            Rj.x[] r2 = Bk.z.f2143W
            r3 = 28
            r2 = r2[r3]
            java.lang.Object r0 = r1.getValue(r0, r2)
            Bk.D r0 = (Bk.D) r0
            int r0 = r0.ordinal()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L27
            if (r0 == r2) goto L25
            r9 = 2
            if (r0 != r9) goto L1f
        L1d:
            r9 = r1
            goto L28
        L1f:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L25:
            if (r9 != 0) goto L1d
        L27:
            r9 = r2
        L28:
            int r0 = r8.size()
            Bk.n r3 = r7.t()
            r3.getClass()
            java.lang.String r3 = "builder"
            kotlin.jvm.internal.Intrinsics.d(r10, r3)
            java.lang.String r3 = "("
            r10.append(r3)
            java.util.Iterator r8 = r8.iterator()
            r3 = r1
        L42:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L71
            int r4 = r3 + 1
            java.lang.Object r5 = r8.next()
            dk.S r5 = (dk.S) r5
            Bk.n r6 = r7.t()
            r6.getClass()
            java.lang.String r6 = "parameter"
            kotlin.jvm.internal.Intrinsics.d(r5, r6)
            r7.f0(r5, r9, r10, r1)
            Bk.n r5 = r7.t()
            r5.getClass()
            int r5 = r0 + (-1)
            if (r3 == r5) goto L6f
            java.lang.String r3 = ", "
            r10.append(r3)
        L6f:
            r3 = r4
            goto L42
        L71:
            Bk.n r8 = r7.t()
            r8.getClass()
            java.lang.String r8 = ")"
            r10.append(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Bk.t.g0(java.util.Collection, boolean, java.lang.StringBuilder):void");
    }

    @Override // Bk.v
    public final void h(Set set) {
        Intrinsics.d(set, "<set-?>");
        this.f2121d.h(set);
    }

    public final boolean h0(C1195n c1195n, StringBuilder sb2) {
        if (!q().contains(u.VISIBILITY)) {
            return false;
        }
        z zVar = this.f2121d;
        x xVar = zVar.n;
        Rj.x[] xVarArr = z.f2143W;
        if (((Boolean) xVar.getValue(zVar, xVarArr[12])).booleanValue()) {
            c1195n = AbstractC1196o.f(c1195n.f20036a.c());
        }
        if (!((Boolean) zVar.f2178o.getValue(zVar, xVarArr[13])).booleanValue() && Intrinsics.areEqual(c1195n, AbstractC1196o.f20047j)) {
            return false;
        }
        sb2.append(I(c1195n.f20036a.b()));
        sb2.append(" ");
        return true;
    }

    @Override // Bk.v
    public final void i(LinkedHashSet linkedHashSet) {
        this.f2121d.i(linkedHashSet);
    }

    public final void i0(StringBuilder sb2, List list) {
        z zVar = this.f2121d;
        if (((Boolean) zVar.f2184v.getValue(zVar, z.f2143W[20])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) it.next();
            List upperBounds = interfaceC1173Q.getUpperBounds();
            Intrinsics.c(upperBounds, "typeParameter.upperBounds");
            for (AbstractC0744z it2 : CollectionsKt.E(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                C5435f name = interfaceC1173Q.getName();
                Intrinsics.c(name, "typeParameter.name");
                sb3.append(O(name, false));
                sb3.append(" : ");
                Intrinsics.c(it2, "it");
                sb3.append(Y(it2));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(I("where"));
        sb2.append(" ");
        CollectionsKt.S(arrayList, sb2, ", ", null, null, null, 124);
    }

    @Override // Bk.v
    public final void j() {
        this.f2121d.j();
    }

    @Override // Bk.v
    public final void k(D d7) {
        this.f2121d.k(d7);
    }

    @Override // Bk.v
    public final void l() {
        this.f2121d.l();
    }

    @Override // Bk.v
    public final void m(InterfaceC0202c interfaceC0202c) {
        this.f2121d.m(interfaceC0202c);
    }

    public final String o(String str) {
        return s().a(str);
    }

    public final InterfaceC0202c p() {
        z zVar = this.f2121d;
        return (InterfaceC0202c) zVar.f2167b.getValue(zVar, z.f2143W[0]);
    }

    public final Set q() {
        z zVar = this.f2121d;
        return (Set) zVar.f2170e.getValue(zVar, z.f2143W[3]);
    }

    public final boolean r() {
        z zVar = this.f2121d;
        return ((Boolean) zVar.f2171f.getValue(zVar, z.f2143W[4])).booleanValue();
    }

    public final H s() {
        z zVar = this.f2121d;
        return (H) zVar.f2146C.getValue(zVar, z.f2143W[27]);
    }

    public final n t() {
        z zVar = this.f2121d;
        return (n) zVar.f2145B.getValue(zVar, z.f2143W[26]);
    }

    public final boolean u() {
        z zVar = this.f2121d;
        return ((Boolean) zVar.f2175j.getValue(zVar, z.f2143W[8])).booleanValue();
    }

    public final String w(InterfaceC1191j declarationDescriptor) {
        InterfaceC1191j j10;
        String str;
        Intrinsics.d(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.F0(new s0(12, this), sb2);
        z zVar = this.f2121d;
        x xVar = zVar.f2168c;
        Rj.x[] xVarArr = z.f2143W;
        if (((Boolean) xVar.getValue(zVar, xVarArr[1])).booleanValue() && !(declarationDescriptor instanceof InterfaceC1160D) && !(declarationDescriptor instanceof InterfaceC1165I) && (j10 = declarationDescriptor.j()) != null && !(j10 instanceof InterfaceC1206y)) {
            sb2.append(" ");
            int ordinal = s().ordinal();
            if (ordinal == 0) {
                str = "defined in";
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            C5434e g8 = Ck.f.g(j10);
            Intrinsics.c(g8, "getFqName(containingDeclaration)");
            sb2.append(g8.f59211a.isEmpty() ? "root package" : o(com.bumptech.glide.c.J(g8.e())));
            if (((Boolean) zVar.f2169d.getValue(zVar, xVarArr[2])).booleanValue() && (j10 instanceof InterfaceC1160D) && (declarationDescriptor instanceof InterfaceC1192k)) {
                ((InterfaceC1192k) declarationDescriptor).b().getClass();
            }
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final String x(InterfaceC1530b annotation, EnumC1532d enumC1532d) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        C3013i i02;
        List o02;
        int collectionSizeOrDefault3;
        z zVar = this.f2121d;
        x xVar = zVar.f2156M;
        Intrinsics.d(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (enumC1532d != null) {
            sb2.append(enumC1532d.f23172a + ':');
        }
        AbstractC0744z type = annotation.getType();
        sb2.append(Y(type));
        Rj.x[] xVarArr = z.f2143W;
        if (((EnumC0200a) xVar.getValue(zVar, xVarArr[37])).f2096a) {
            Map a2 = annotation.a();
            List list = 0;
            list = 0;
            list = 0;
            InterfaceC1186e d7 = ((Boolean) zVar.f2151H.getValue(zVar, xVarArr[32])).booleanValue() ? Gk.e.d(annotation) : null;
            if (d7 != null && (i02 = d7.i0()) != null && (o02 = i02.o0()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : o02) {
                    if (((S) obj).e3()) {
                        arrayList.add(obj);
                    }
                }
                collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
                list = new ArrayList(collectionSizeOrDefault3);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add(((S) it.next()).getName());
                }
            }
            if (list == 0) {
                list = CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                C5435f it2 = (C5435f) obj2;
                Intrinsics.c(it2, "it");
                if (!a2.containsKey(it2)) {
                    arrayList2.add(obj2);
                }
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
            ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((C5435f) it3.next()).b() + " = ...");
            }
            Set<Map.Entry> entrySet = a2.entrySet();
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10);
            ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault2);
            for (Map.Entry entry : entrySet) {
                C5435f c5435f = (C5435f) entry.getKey();
                Ek.g gVar = (Ek.g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(c5435f.b());
                sb3.append(" = ");
                sb3.append(!list.contains(c5435f) ? B(gVar) : "...");
                arrayList4.add(sb3.toString());
            }
            List v02 = CollectionsKt.v0(CollectionsKt.h0(arrayList3, arrayList4));
            if (((EnumC0200a) xVar.getValue(zVar, z.f2143W[37])).f2097b || !v02.isEmpty()) {
                CollectionsKt.S(v02, sb2, ", ", "(", ")", null, 112);
            }
        }
        if (u() && (AbstractC0722c.j(type) || (type.x().j() instanceof C1158B))) {
            sb2.append(" /* annotation class not found */");
        }
        String sb4 = sb2.toString();
        Intrinsics.c(sb4, "StringBuilder().apply(builderAction).toString()");
        return sb4;
    }

    public final void y(StringBuilder sb2, InterfaceC1529a interfaceC1529a, EnumC1532d enumC1532d) {
        if (q().contains(u.ANNOTATIONS)) {
            boolean z5 = interfaceC1529a instanceof AbstractC0744z;
            z zVar = this.f2121d;
            Set e10 = z5 ? zVar.e() : (Set) zVar.f2153J.getValue(zVar, z.f2143W[34]);
            Function1 function1 = (Function1) zVar.f2155L.getValue(zVar, z.f2143W[36]);
            for (InterfaceC1530b interfaceC1530b : interfaceC1529a.getAnnotations()) {
                if (!CollectionsKt.D(e10, interfaceC1530b.c()) && !Intrinsics.areEqual(interfaceC1530b.c(), Xj.m.f18467r) && (function1 == null || ((Boolean) function1.invoke(interfaceC1530b)).booleanValue())) {
                    sb2.append(x(interfaceC1530b, enumC1532d));
                    if (((Boolean) zVar.f2152I.getValue(zVar, z.f2143W[33])).booleanValue()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }
}
