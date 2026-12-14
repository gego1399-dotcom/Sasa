package y0;

import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.C0871h0;
import S0.F0;
import Uj.o0;
import androidx.compose.ui.node.LayoutNode;
import kotlin.NoWhenBranchMatchedException;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public abstract class y {
    public static final boolean a(x xVar, boolean z5) {
        int ordinal = xVar.M0().ordinal();
        if (ordinal == 0) {
            ((l) AbstractC0880o.h(xVar).getFocusOwner()).h(null);
            xVar.K0(u.f58022a, u.f58025d);
            return true;
        }
        if (ordinal == 1) {
            x g8 = g.g(xVar);
            if (!(g8 != null ? a(g8, z5) : true)) {
                return false;
            }
            xVar.K0(u.f58023b, u.f58025d);
            return true;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (z5) {
            ((l) AbstractC0880o.h(xVar).getFocusOwner()).h(null);
            xVar.K0(u.f58024c, u.f58025d);
        }
        return z5;
    }

    public static final EnumC5284b b(x xVar, int i10) {
        int ordinal = xVar.M0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                x g8 = g.g(xVar);
                if (g8 == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                EnumC5284b b7 = b(g8, i10);
                EnumC5284b enumC5284b = EnumC5284b.f57977a;
                if (b7 == enumC5284b) {
                    b7 = null;
                }
                if (b7 != null) {
                    return b7;
                }
                if (xVar.f58030p) {
                    return enumC5284b;
                }
                xVar.f58030p = true;
                try {
                    o L02 = xVar.L0();
                    C5283a c5283a = new C5283a(i10);
                    j focusOwner = AbstractC0880o.h(xVar).getFocusOwner();
                    x xVar2 = ((l) focusOwner).f58001h;
                    L02.f58016k.invoke(c5283a);
                    x xVar3 = ((l) focusOwner).f58001h;
                    if (!c5283a.f57976b) {
                        return (xVar2 == xVar3 || xVar3 == null) ? enumC5284b : q.f58019d == q.f58018c ? EnumC5284b.f57978b : EnumC5284b.f57979c;
                    }
                    q qVar = q.f58017b;
                    return EnumC5284b.f57978b;
                } finally {
                    xVar.f58030p = false;
                }
            }
            if (ordinal == 2) {
                return EnumC5284b.f57978b;
            }
            if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return EnumC5284b.f57977a;
    }

    public static final EnumC5284b c(x xVar, int i10) {
        if (!xVar.f58031q) {
            xVar.f58031q = true;
            try {
                o L02 = xVar.L0();
                C5283a c5283a = new C5283a(i10);
                j focusOwner = AbstractC0880o.h(xVar).getFocusOwner();
                x xVar2 = ((l) focusOwner).f58001h;
                L02.f58015j.invoke(c5283a);
                x xVar3 = ((l) focusOwner).f58001h;
                if (c5283a.f57976b) {
                    q qVar = q.f58017b;
                    return EnumC5284b.f57978b;
                }
                if (xVar2 != xVar3 && xVar3 != null) {
                    return q.f58019d == q.f58018c ? EnumC5284b.f57978b : EnumC5284b.f57979c;
                }
            } finally {
                xVar.f58031q = false;
            }
        }
        return EnumC5284b.f57977a;
    }

    public static final EnumC5284b d(x xVar, int i10) {
        AbstractC4836q abstractC4836q;
        C0871h0 c0871h0;
        int ordinal = xVar.M0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                x g8 = g.g(xVar);
                if (g8 != null) {
                    return b(g8, i10);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!xVar.f54998a.n) {
                    P0.a.b("visitAncestors called on an unattached node");
                }
                AbstractC4836q abstractC4836q2 = xVar.f54998a.f55002e;
                LayoutNode g9 = AbstractC0880o.g(xVar);
                loop0: while (true) {
                    if (g9 == null) {
                        abstractC4836q = null;
                        break;
                    }
                    if ((((AbstractC4836q) g9.f20938E.f14820g).f55001d & 1024) != 0) {
                        while (abstractC4836q2 != null) {
                            if ((abstractC4836q2.f55000c & 1024) != 0) {
                                abstractC4836q = abstractC4836q2;
                                j0.e eVar = null;
                                while (abstractC4836q != null) {
                                    if (abstractC4836q instanceof x) {
                                        break loop0;
                                    }
                                    if ((abstractC4836q.f55000c & 1024) != 0 && (abstractC4836q instanceof AbstractC0881p)) {
                                        int i11 = 0;
                                        for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                                            if ((abstractC4836q3.f55000c & 1024) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    abstractC4836q = abstractC4836q3;
                                                } else {
                                                    if (eVar == null) {
                                                        eVar = new j0.e(new AbstractC4836q[16]);
                                                    }
                                                    if (abstractC4836q != null) {
                                                        eVar.b(abstractC4836q);
                                                        abstractC4836q = null;
                                                    }
                                                    eVar.b(abstractC4836q3);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    abstractC4836q = AbstractC0880o.b(eVar);
                                }
                            }
                            abstractC4836q2 = abstractC4836q2.f55002e;
                        }
                    }
                    g9 = g9.v();
                    abstractC4836q2 = (g9 == null || (c0871h0 = g9.f20938E) == null) ? null : (F0) c0871h0.f14819f;
                }
                x xVar2 = (x) abstractC4836q;
                if (xVar2 == null) {
                    return EnumC5284b.f57977a;
                }
                int ordinal2 = xVar2.M0().ordinal();
                if (ordinal2 == 0) {
                    return c(xVar2, i10);
                }
                if (ordinal2 == 1) {
                    return d(xVar2, i10);
                }
                if (ordinal2 == 2) {
                    return EnumC5284b.f57978b;
                }
                if (ordinal2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                EnumC5284b d7 = d(xVar2, i10);
                EnumC5284b enumC5284b = d7 != EnumC5284b.f57977a ? d7 : null;
                return enumC5284b == null ? c(xVar2, i10) : enumC5284b;
            }
        }
        return EnumC5284b.f57977a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean e(x xVar) {
        j0.e eVar;
        C0871h0 c0871h0;
        char c2;
        C0871h0 c0871h02;
        l lVar = (l) AbstractC0880o.h(xVar).getFocusOwner();
        x xVar2 = lVar.f58001h;
        u M02 = xVar.M0();
        if (xVar2 == xVar) {
            xVar.K0(M02, M02);
            return true;
        }
        int i10 = 0;
        if (xVar2 == null && !((l) AbstractC0880o.h(xVar).getFocusOwner()).f57994a.B()) {
            return false;
        }
        char c4 = 16;
        if (xVar2 != null) {
            eVar = new j0.e(new x[16]);
            if (!xVar2.f54998a.n) {
                P0.a.b("visitAncestors called on an unattached node");
            }
            AbstractC4836q abstractC4836q = xVar2.f54998a.f55002e;
            LayoutNode g8 = AbstractC0880o.g(xVar2);
            while (g8 != null) {
                if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 1024) != 0) {
                    while (abstractC4836q != null) {
                        if ((abstractC4836q.f55000c & 1024) != 0) {
                            AbstractC4836q abstractC4836q2 = abstractC4836q;
                            j0.e eVar2 = null;
                            while (abstractC4836q2 != null) {
                                if (abstractC4836q2 instanceof x) {
                                    eVar.b((x) abstractC4836q2);
                                } else if ((abstractC4836q2.f55000c & 1024) != 0 && (abstractC4836q2 instanceof AbstractC0881p)) {
                                    int i11 = 0;
                                    for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q2).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                                        if ((abstractC4836q3.f55000c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                abstractC4836q2 = abstractC4836q3;
                                            } else {
                                                if (eVar2 == null) {
                                                    eVar2 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC4836q2 != null) {
                                                    eVar2.b(abstractC4836q2);
                                                    abstractC4836q2 = null;
                                                }
                                                eVar2.b(abstractC4836q3);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                abstractC4836q2 = AbstractC0880o.b(eVar2);
                            }
                        }
                        abstractC4836q = abstractC4836q.f55002e;
                    }
                }
                g8 = g8.v();
                abstractC4836q = (g8 == null || (c0871h02 = g8.f20938E) == null) ? null : (F0) c0871h02.f14819f;
            }
        } else {
            eVar = null;
        }
        x[] xVarArr = new x[16];
        if (!xVar.f54998a.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q4 = xVar.f54998a.f55002e;
        LayoutNode g9 = AbstractC0880o.g(xVar);
        int i12 = 1;
        int i13 = 0;
        while (g9 != null) {
            if ((((AbstractC4836q) g9.f20938E.f14820g).f55001d & 1024) != 0) {
                while (abstractC4836q4 != null) {
                    if ((abstractC4836q4.f55000c & 1024) != 0) {
                        AbstractC4836q abstractC4836q5 = abstractC4836q4;
                        j0.e eVar3 = null;
                        while (abstractC4836q5 != null) {
                            if (abstractC4836q5 instanceof x) {
                                x xVar3 = (x) abstractC4836q5;
                                Boolean valueOf = eVar != null ? Boolean.valueOf(eVar.m(xVar3)) : null;
                                if (valueOf == null || !valueOf.booleanValue()) {
                                    int i14 = i13 + 1;
                                    if (xVarArr.length < i14) {
                                        int length = xVarArr.length;
                                        ?? r42 = new Object[Math.max(i14, length * 2)];
                                        System.arraycopy(xVarArr, i10, r42, i10, length);
                                        xVarArr = r42;
                                    }
                                    xVarArr[i13] = xVar3;
                                    i13 = i14;
                                }
                                if (xVar3 == xVar2) {
                                    i12 = i10;
                                }
                            } else if ((abstractC4836q5.f55000c & 1024) != 0 && (abstractC4836q5 instanceof AbstractC0881p)) {
                                int i15 = i10;
                                for (AbstractC4836q abstractC4836q6 = ((AbstractC0881p) abstractC4836q5).f14868p; abstractC4836q6 != null; abstractC4836q6 = abstractC4836q6.f55003f) {
                                    if ((abstractC4836q6.f55000c & 1024) != 0) {
                                        i15++;
                                        if (i15 == 1) {
                                            abstractC4836q5 = abstractC4836q6;
                                        } else {
                                            if (eVar3 == null) {
                                                eVar3 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC4836q5 != null) {
                                                eVar3.b(abstractC4836q5);
                                                abstractC4836q5 = null;
                                            }
                                            eVar3.b(abstractC4836q6);
                                        }
                                    }
                                }
                                c2 = 16;
                                if (i15 == 1) {
                                    c4 = 16;
                                    i10 = 0;
                                }
                                abstractC4836q5 = AbstractC0880o.b(eVar3);
                                c4 = c2;
                                i10 = 0;
                            }
                            c2 = 16;
                            abstractC4836q5 = AbstractC0880o.b(eVar3);
                            c4 = c2;
                            i10 = 0;
                        }
                    }
                    abstractC4836q4 = abstractC4836q4.f55002e;
                    c4 = c4;
                    i10 = 0;
                }
            }
            char c10 = c4;
            g9 = g9.v();
            abstractC4836q4 = (g9 == null || (c0871h0 = g9.f20938E) == null) ? null : (F0) c0871h0.f14819f;
            c4 = c10;
            i10 = 0;
        }
        if (i12 == 0 || xVar2 == null || a(xVar2, false)) {
            AbstractC0882q.p(xVar, new o0(25, xVar));
            int ordinal = xVar.M0().ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                ((l) AbstractC0880o.h(xVar).getFocusOwner()).h(xVar);
            }
            if (eVar != null) {
                int i16 = eVar.f49737c - 1;
                Object[] objArr = eVar.f49735a;
                if (i16 < objArr.length) {
                    while (i16 >= 0) {
                        x xVar4 = (x) objArr[i16];
                        if (lVar.f58001h != xVar) {
                            break;
                        }
                        xVar4.K0(u.f58023b, u.f58025d);
                        i16--;
                    }
                }
            }
            int i17 = i13 - 1;
            if (i17 < xVarArr.length) {
                while (i17 >= 0) {
                    x xVar5 = xVarArr[i17];
                    if (lVar.f58001h != xVar) {
                        break;
                    }
                    xVar5.K0(xVar5 == xVar2 ? u.f58022a : u.f58025d, u.f58023b);
                    i17--;
                }
            }
            if (lVar.f58001h == xVar) {
                xVar.K0(M02, u.f58022a);
                if (lVar.f58001h != xVar) {
                    break;
                }
                return true;
            }
        }
        return false;
    }
}
