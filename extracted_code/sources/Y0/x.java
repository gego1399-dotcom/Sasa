package y0;

import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.C0871h0;
import S0.F0;
import S0.InterfaceC0878m;
import S0.o0;
import T0.AbstractC0931u0;
import android.os.Trace;
import androidx.compose.ui.node.LayoutNode;
import h0.H0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class x extends AbstractC4836q implements InterfaceC0878m, v, o0, R0.e {

    /* renamed from: o, reason: collision with root package name */
    public final Function2 f58029o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f58030p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f58031q;

    /* renamed from: r, reason: collision with root package name */
    public final int f58032r;

    public x(int i10, int i11, Function2 function2) {
        i10 = (i11 & 1) != 0 ? 1 : i10;
        this.f58029o = (i11 & 2) != 0 ? null : function2;
        this.f58032r = i10;
    }

    @Override // S0.o0
    public final void D() {
        N0();
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        int ordinal = M0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        l lVar = (l) AbstractC0880o.h(this).getFocusOwner();
        lVar.c(8, true, false);
        lVar.f57997d.a();
    }

    @Override // t0.AbstractC4836q
    public final void E0() {
        if (M0().a()) {
            ((l) AbstractC0880o.h(this).getFocusOwner()).c(8, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [j0.e] */
    public final void K0(u uVar, u uVar2) {
        C0871h0 c0871h0;
        Function2 function2;
        l lVar = (l) AbstractC0880o.h(this).getFocusOwner();
        x xVar = lVar.f58001h;
        if (!Intrinsics.areEqual(uVar, uVar2) && (function2 = this.f58029o) != null) {
            function2.invoke(uVar, uVar2);
        }
        AbstractC4836q abstractC4836q = this.f54998a;
        if (!abstractC4836q.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q2 = this.f54998a;
        LayoutNode g8 = AbstractC0880o.g(this);
        while (g8 != null) {
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 5120) != 0) {
                while (abstractC4836q2 != null) {
                    int i10 = abstractC4836q2.f55000c;
                    if ((i10 & 5120) != 0) {
                        if (abstractC4836q2 != abstractC4836q && (i10 & 1024) != 0) {
                            return;
                        }
                        if ((i10 & 4096) != 0) {
                            AbstractC0881p abstractC0881p = abstractC4836q2;
                            ?? r6 = 0;
                            while (abstractC0881p != 0) {
                                if (abstractC0881p instanceof InterfaceC5287e) {
                                    InterfaceC5287e interfaceC5287e = (InterfaceC5287e) abstractC0881p;
                                    if (xVar == lVar.f58001h) {
                                        interfaceC5287e.U(uVar2);
                                    }
                                } else if ((abstractC0881p.f55000c & 4096) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                                    int i11 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r6 = r6;
                                    while (abstractC4836q3 != null) {
                                        if ((abstractC4836q3.f55000c & 4096) != 0) {
                                            i11++;
                                            r6 = r6;
                                            if (i11 == 1) {
                                                abstractC0881p = abstractC4836q3;
                                            } else {
                                                if (r6 == 0) {
                                                    r6 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r6.b(abstractC0881p);
                                                    abstractC0881p = 0;
                                                }
                                                r6.b(abstractC4836q3);
                                            }
                                        }
                                        abstractC4836q3 = abstractC4836q3.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r6 = r6;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                abstractC0881p = AbstractC0880o.b(r6);
                            }
                        }
                    }
                    abstractC4836q2 = abstractC4836q2.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [j0.e] */
    public final o L0() {
        boolean z5;
        C0871h0 c0871h0;
        o oVar = new o();
        oVar.f58006a = true;
        q qVar = q.f58017b;
        oVar.f58007b = qVar;
        oVar.f58008c = qVar;
        oVar.f58009d = qVar;
        oVar.f58010e = qVar;
        oVar.f58011f = qVar;
        oVar.f58012g = qVar;
        oVar.f58013h = qVar;
        oVar.f58014i = qVar;
        oVar.f58015j = n.f58002d;
        oVar.f58016k = n.f58003e;
        int i10 = this.f58032r;
        if (i10 == 1) {
            z5 = true;
        } else if (i10 == 0) {
            z5 = !(((J0.a) ((H0) ((J0.c) ((J0.b) AbstractC0882q.e(this, AbstractC0931u0.m))).f8132a).getValue()).f8131a == 1);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Unknown Focusability");
            }
            z5 = false;
        }
        oVar.f58006a = z5;
        AbstractC4836q abstractC4836q = this.f54998a;
        if (!abstractC4836q.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q2 = this.f54998a;
        LayoutNode g8 = AbstractC0880o.g(this);
        loop0: while (g8 != null) {
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 3072) != 0) {
                while (abstractC4836q2 != null) {
                    int i11 = abstractC4836q2.f55000c;
                    if ((i11 & 3072) != 0) {
                        if (abstractC4836q2 != abstractC4836q && (i11 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i11 & 2048) != 0) {
                            AbstractC0881p abstractC0881p = abstractC4836q2;
                            ?? r82 = 0;
                            while (abstractC0881p != 0) {
                                if (abstractC0881p instanceof p) {
                                    ((p) abstractC0881p).h0(oVar);
                                } else if ((abstractC0881p.f55000c & 2048) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                                    int i12 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r82 = r82;
                                    while (abstractC4836q3 != null) {
                                        if ((abstractC4836q3.f55000c & 2048) != 0) {
                                            i12++;
                                            r82 = r82;
                                            if (i12 == 1) {
                                                abstractC0881p = abstractC4836q3;
                                            } else {
                                                if (r82 == 0) {
                                                    r82 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r82.b(abstractC0881p);
                                                    abstractC0881p = 0;
                                                }
                                                r82.b(abstractC4836q3);
                                            }
                                        }
                                        abstractC4836q3 = abstractC4836q3.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r82 = r82;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                abstractC0881p = AbstractC0880o.b(r82);
                            }
                        }
                    }
                    abstractC4836q2 = abstractC4836q2.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
        return oVar;
    }

    public final u M0() {
        l lVar;
        x xVar;
        C0871h0 c0871h0;
        if (this.n && (xVar = (lVar = (l) AbstractC0880o.h(this).getFocusOwner()).f58001h) != null) {
            if (this == xVar) {
                lVar.getClass();
                return u.f58022a;
            }
            if (xVar.n) {
                if (!xVar.f54998a.n) {
                    P0.a.b("visitAncestors called on an unattached node");
                }
                AbstractC4836q abstractC4836q = xVar.f54998a.f55002e;
                LayoutNode g8 = AbstractC0880o.g(xVar);
                while (g8 != null) {
                    if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 1024) != 0) {
                        while (abstractC4836q != null) {
                            if ((abstractC4836q.f55000c & 1024) != 0) {
                                AbstractC4836q abstractC4836q2 = abstractC4836q;
                                j0.e eVar = null;
                                while (abstractC4836q2 != null) {
                                    if (abstractC4836q2 instanceof x) {
                                        if (this == ((x) abstractC4836q2)) {
                                            return u.f58023b;
                                        }
                                    } else if ((abstractC4836q2.f55000c & 1024) != 0 && (abstractC4836q2 instanceof AbstractC0881p)) {
                                        int i10 = 0;
                                        for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q2).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                                            if ((abstractC4836q3.f55000c & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    abstractC4836q2 = abstractC4836q3;
                                                } else {
                                                    if (eVar == null) {
                                                        eVar = new j0.e(new AbstractC4836q[16]);
                                                    }
                                                    if (abstractC4836q2 != null) {
                                                        eVar.b(abstractC4836q2);
                                                        abstractC4836q2 = null;
                                                    }
                                                    eVar.b(abstractC4836q3);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    abstractC4836q2 = AbstractC0880o.b(eVar);
                                }
                            }
                            abstractC4836q = abstractC4836q.f55002e;
                        }
                    }
                    g8 = g8.v();
                    abstractC4836q = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
                }
            }
            return u.f58025d;
        }
        return u.f58025d;
    }

    public final void N0() {
        int ordinal = M0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AbstractC0882q.p(this, new w(objectRef, this));
        Object obj = objectRef.f50892a;
        if (obj == null) {
            Intrinsics.k("focusProperties");
            throw null;
        }
        if (((m) obj).c()) {
            return;
        }
        ((l) AbstractC0880o.h(this).getFocusOwner()).c(8, true, true);
    }

    public final boolean O0(int i10) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean z5 = false;
            if (!L0().f58006a) {
                Trace.endSection();
                return false;
            }
            int ordinal = y.d(this, i10).ordinal();
            if (ordinal == 0) {
                z5 = y.e(this);
            } else if (ordinal != 1) {
                if (ordinal == 2) {
                    z5 = true;
                } else if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return z5;
        } finally {
            Trace.endSection();
        }
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
