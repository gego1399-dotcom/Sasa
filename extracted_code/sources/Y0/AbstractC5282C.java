package y0;

import A.C0043l;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import z0.C5365c;

/* renamed from: y0.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5282C {
    public static final boolean a(C5365c c5365c, C5365c c5365c2, C5365c c5365c3, int i10) {
        float f6;
        float f10;
        boolean b7 = b(i10, c5365c3, c5365c);
        float f11 = c5365c3.f58661b;
        float f12 = c5365c3.f58663d;
        float f13 = c5365c3.f58660a;
        float f14 = c5365c3.f58662c;
        float f15 = c5365c.f58663d;
        float f16 = c5365c.f58661b;
        float f17 = c5365c.f58662c;
        float f18 = c5365c.f58660a;
        if (b7 || !b(i10, c5365c2, c5365c)) {
            return false;
        }
        if (i10 == 3) {
            if (f18 < f14) {
                return true;
            }
        } else if (i10 == 4) {
            if (f17 > f13) {
                return true;
            }
        } else if (i10 == 5) {
            if (f16 < f12) {
                return true;
            }
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f15 > f11) {
                return true;
            }
        }
        if (i10 == 3 || i10 == 4) {
            return true;
        }
        if (i10 == 3) {
            f6 = f18 - c5365c2.f58662c;
        } else if (i10 == 4) {
            f6 = c5365c2.f58660a - f17;
        } else if (i10 == 5) {
            f6 = f16 - c5365c2.f58663d;
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f6 = c5365c2.f58661b - f15;
        }
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        }
        if (i10 == 3) {
            f10 = f18 - f13;
        } else if (i10 == 4) {
            f10 = f14 - f17;
        } else if (i10 == 5) {
            f10 = f16 - f11;
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = f12 - f15;
        }
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        return f6 < f10;
    }

    public static final boolean b(int i10, C5365c c5365c, C5365c c5365c2) {
        if (i10 == 3 || i10 == 4) {
            return c5365c.f58663d > c5365c2.f58661b && c5365c.f58661b < c5365c2.f58663d;
        }
        if (i10 == 5 || i10 == 6) {
            return c5365c.f58662c > c5365c2.f58660a && c5365c.f58660a < c5365c2.f58662c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final void c(x xVar, j0.e eVar) {
        if (!xVar.f54998a.n) {
            P0.a.b("visitChildren called on an unattached node");
        }
        j0.e eVar2 = new j0.e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q = xVar.f54998a;
        AbstractC4836q abstractC4836q2 = abstractC4836q.f55003f;
        if (abstractC4836q2 == null) {
            AbstractC0880o.a(eVar2, abstractC4836q);
        } else {
            eVar2.b(abstractC4836q2);
        }
        while (true) {
            int i10 = eVar2.f49737c;
            if (i10 == 0) {
                return;
            }
            AbstractC4836q abstractC4836q3 = (AbstractC4836q) eVar2.n(i10 - 1);
            if ((abstractC4836q3.f55001d & 1024) == 0) {
                AbstractC0880o.a(eVar2, abstractC4836q3);
            } else {
                while (true) {
                    if (abstractC4836q3 == null) {
                        break;
                    }
                    if ((abstractC4836q3.f55000c & 1024) != 0) {
                        j0.e eVar3 = null;
                        while (abstractC4836q3 != null) {
                            if (abstractC4836q3 instanceof x) {
                                x xVar2 = (x) abstractC4836q3;
                                if (xVar2.n && !AbstractC0880o.g(xVar2).f20949P) {
                                    if (xVar2.L0().f58006a) {
                                        eVar.b(xVar2);
                                    } else {
                                        c(xVar2, eVar);
                                    }
                                }
                            } else if ((abstractC4836q3.f55000c & 1024) != 0 && (abstractC4836q3 instanceof AbstractC0881p)) {
                                int i11 = 0;
                                for (AbstractC4836q abstractC4836q4 = ((AbstractC0881p) abstractC4836q3).f14868p; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
                                    if ((abstractC4836q4.f55000c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            abstractC4836q3 = abstractC4836q4;
                                        } else {
                                            if (eVar3 == null) {
                                                eVar3 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC4836q3 != null) {
                                                eVar3.b(abstractC4836q3);
                                                abstractC4836q3 = null;
                                            }
                                            eVar3.b(abstractC4836q4);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC4836q3 = AbstractC0880o.b(eVar3);
                        }
                    } else {
                        abstractC4836q3 = abstractC4836q3.f55003f;
                    }
                }
            }
        }
    }

    public static final x d(j0.e eVar, C5365c c5365c, int i10) {
        C5365c g8;
        if (i10 == 3) {
            g8 = c5365c.g((c5365c.f58662c - c5365c.f58660a) + 1, BitmapDescriptorFactory.HUE_RED);
        } else if (i10 == 4) {
            g8 = c5365c.g(-((c5365c.f58662c - c5365c.f58660a) + 1), BitmapDescriptorFactory.HUE_RED);
        } else if (i10 == 5) {
            g8 = c5365c.g(BitmapDescriptorFactory.HUE_RED, (c5365c.f58663d - c5365c.f58661b) + 1);
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            g8 = c5365c.g(BitmapDescriptorFactory.HUE_RED, -((c5365c.f58663d - c5365c.f58661b) + 1));
        }
        Object[] objArr = eVar.f49735a;
        int i11 = eVar.f49737c;
        x xVar = null;
        for (int i12 = 0; i12 < i11; i12++) {
            x xVar2 = (x) objArr[i12];
            if (g.h(xVar2)) {
                C5365c d7 = g.d(xVar2);
                if (g(d7, g8, c5365c, i10)) {
                    xVar = xVar2;
                    g8 = d7;
                }
            }
        }
        return xVar;
    }

    public static final boolean e(x xVar, int i10, Function1 function1) {
        C5365c c5365c;
        j0.e eVar = new j0.e(new x[16]);
        c(xVar, eVar);
        int i11 = eVar.f49737c;
        if (i11 <= 1) {
            x xVar2 = (x) (i11 == 0 ? null : eVar.f49735a[0]);
            if (xVar2 != null) {
                return ((Boolean) function1.invoke(xVar2)).booleanValue();
            }
        } else {
            if (i10 == 7) {
                i10 = 4;
            }
            if (i10 == 4 || i10 == 6) {
                C5365c d7 = g.d(xVar);
                float f6 = d7.f58660a;
                float f10 = d7.f58661b;
                c5365c = new C5365c(f6, f10, f6, f10);
            } else {
                if (i10 != 3 && i10 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                C5365c d8 = g.d(xVar);
                float f11 = d8.f58662c;
                float f12 = d8.f58663d;
                c5365c = new C5365c(f11, f12, f11, f12);
            }
            x d10 = d(eVar, c5365c, i10);
            if (d10 != null) {
                return ((Boolean) function1.invoke(d10)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean f(int i10, C0043l c0043l, x xVar, C5365c c5365c) {
        if (j(i10, c0043l, xVar, c5365c)) {
            return true;
        }
        Boolean bool = (Boolean) g.l(xVar, i10, new C5280A(((l) AbstractC0880o.h(xVar).getFocusOwner()).f58001h, xVar, c5365c, i10, c0043l, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean g(C5365c c5365c, C5365c c5365c2, C5365c c5365c3, int i10) {
        if (!h(i10, c5365c, c5365c3)) {
            return false;
        }
        if (h(i10, c5365c2, c5365c3) && !a(c5365c3, c5365c, c5365c2, i10)) {
            return !a(c5365c3, c5365c2, c5365c, i10) && i(i10, c5365c3, c5365c) < i(i10, c5365c3, c5365c2);
        }
        return true;
    }

    public static final boolean h(int i10, C5365c c5365c, C5365c c5365c2) {
        float f6 = c5365c.f58661b;
        float f10 = c5365c.f58663d;
        float f11 = c5365c.f58660a;
        float f12 = c5365c.f58662c;
        if (i10 == 3) {
            float f13 = c5365c2.f58662c;
            float f14 = c5365c2.f58660a;
            return (f13 > f12 || f14 >= f12) && f14 > f11;
        }
        if (i10 == 4) {
            float f15 = c5365c2.f58660a;
            float f16 = c5365c2.f58662c;
            return (f15 < f11 || f16 <= f11) && f16 < f12;
        }
        if (i10 == 5) {
            float f17 = c5365c2.f58663d;
            float f18 = c5365c2.f58661b;
            return (f17 > f10 || f18 >= f10) && f18 > f6;
        }
        if (i10 != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f19 = c5365c2.f58661b;
        float f20 = c5365c2.f58663d;
        return (f19 < f6 || f20 <= f6) && f20 < f10;
    }

    public static final long i(int i10, C5365c c5365c, C5365c c5365c2) {
        float f6;
        float f10;
        float f11 = c5365c2.f58661b;
        float f12 = c5365c2.f58663d;
        float f13 = c5365c2.f58660a;
        float f14 = c5365c2.f58662c;
        if (i10 == 3) {
            f6 = c5365c.f58660a - f14;
        } else if (i10 == 4) {
            f6 = f13 - c5365c.f58662c;
        } else if (i10 == 5) {
            f6 = c5365c.f58661b - f12;
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f6 = f11 - c5365c.f58663d;
        }
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        }
        long j10 = (long) f6;
        if (i10 == 3 || i10 == 4) {
            float f15 = c5365c.f58661b;
            float f16 = 2;
            f10 = (((c5365c.f58663d - f15) / f16) + f15) - (((f12 - f11) / f16) + f11);
        } else {
            if (i10 != 5 && i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f17 = c5365c.f58660a;
            float f18 = 2;
            f10 = (((c5365c.f58662c - f17) / f18) + f17) - (((f14 - f13) / f18) + f13);
        }
        long j11 = (long) f10;
        return (j11 * j11) + (13 * j10 * j10);
    }

    public static final boolean j(int i10, C0043l c0043l, x xVar, C5365c c5365c) {
        x d7;
        j0.e eVar = new j0.e(new x[16]);
        if (!xVar.f54998a.n) {
            P0.a.b("visitChildren called on an unattached node");
        }
        j0.e eVar2 = new j0.e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q = xVar.f54998a;
        AbstractC4836q abstractC4836q2 = abstractC4836q.f55003f;
        if (abstractC4836q2 == null) {
            AbstractC0880o.a(eVar2, abstractC4836q);
        } else {
            eVar2.b(abstractC4836q2);
        }
        while (true) {
            int i11 = eVar2.f49737c;
            if (i11 == 0) {
                break;
            }
            AbstractC4836q abstractC4836q3 = (AbstractC4836q) eVar2.n(i11 - 1);
            if ((abstractC4836q3.f55001d & 1024) == 0) {
                AbstractC0880o.a(eVar2, abstractC4836q3);
            } else {
                while (true) {
                    if (abstractC4836q3 == null) {
                        break;
                    }
                    if ((abstractC4836q3.f55000c & 1024) != 0) {
                        j0.e eVar3 = null;
                        while (abstractC4836q3 != null) {
                            if (abstractC4836q3 instanceof x) {
                                x xVar2 = (x) abstractC4836q3;
                                if (xVar2.n) {
                                    eVar.b(xVar2);
                                }
                            } else if ((abstractC4836q3.f55000c & 1024) != 0 && (abstractC4836q3 instanceof AbstractC0881p)) {
                                int i12 = 0;
                                for (AbstractC4836q abstractC4836q4 = ((AbstractC0881p) abstractC4836q3).f14868p; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
                                    if ((abstractC4836q4.f55000c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            abstractC4836q3 = abstractC4836q4;
                                        } else {
                                            if (eVar3 == null) {
                                                eVar3 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC4836q3 != null) {
                                                eVar3.b(abstractC4836q3);
                                                abstractC4836q3 = null;
                                            }
                                            eVar3.b(abstractC4836q4);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            abstractC4836q3 = AbstractC0880o.b(eVar3);
                        }
                    } else {
                        abstractC4836q3 = abstractC4836q3.f55003f;
                    }
                }
            }
        }
        while (eVar.f49737c != 0 && (d7 = d(eVar, c5365c, i10)) != null) {
            if (d7.L0().f58006a) {
                return ((Boolean) c0043l.invoke(d7)).booleanValue();
            }
            if (f(i10, c0043l, d7, c5365c)) {
                return true;
            }
            eVar.m(d7);
        }
        return false;
    }

    public static final Boolean k(int i10, C0043l c0043l, x xVar, C5365c c5365c) {
        int ordinal = xVar.M0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                x g8 = g.g(xVar);
                if (g8 == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int ordinal2 = g8.M0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean k10 = k(i10, c0043l, g8, c5365c);
                        if (!Intrinsics.areEqual(k10, Boolean.FALSE)) {
                            return k10;
                        }
                        if (c5365c == null) {
                            if (g8.M0() != u.f58023b) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            x c2 = g.c(g8);
                            if (c2 == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            c5365c = g.d(c2);
                        }
                        return Boolean.valueOf(f(i10, c0043l, xVar, c5365c));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (c5365c == null) {
                    c5365c = g.d(g8);
                }
                return Boolean.valueOf(f(i10, c0043l, xVar, c5365c));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return xVar.L0().f58006a ? (Boolean) c0043l.invoke(xVar) : c5365c == null ? Boolean.valueOf(e(xVar, i10, c0043l)) : Boolean.valueOf(j(i10, c0043l, xVar, c5365c));
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return Boolean.valueOf(e(xVar, i10, c0043l));
    }
}
