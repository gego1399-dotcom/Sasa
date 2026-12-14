package defpackage;

import Cm.l;
import Rj.J;
import Sh.t;
import a.AbstractC1046a;
import a4.C1123a;
import ai.e;
import bh.C1523a;
import bh.C1524b;
import bh.EnumC1525c;
import ci.A0;
import ci.B0;
import ci.C0;
import ci.C1613a0;
import ci.C1615b0;
import ci.C1617c0;
import ci.C1619d0;
import ci.C1621e0;
import ci.C1625g0;
import ci.C1627h0;
import ci.C1629i0;
import ci.C1631j0;
import ci.C1633k0;
import ci.C1635l0;
import ci.C1637m0;
import ci.C1639n0;
import ci.C1641o0;
import ci.C1643p0;
import ci.C1646r0;
import ci.C1648s0;
import ci.C1652u0;
import ci.D0;
import ci.E0;
import ci.EnumC1623f0;
import ci.EnumC1645q0;
import ci.EnumC1650t0;
import ci.EnumC1654v0;
import ci.G0;
import ci.H0;
import ci.I0;
import ci.J0;
import ci.K;
import ci.K0;
import ci.L;
import ci.L0;
import ci.M;
import ci.N;
import ci.O;
import ci.P;
import ci.S;
import ci.T;
import ci.U;
import ci.V;
import ci.W;
import ci.X;
import ci.Y;
import ci.Z;
import ci.w0;
import ci.x0;
import ci.y0;
import ci.z0;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import ei.C3217a;
import ei.u;
import ei.v;
import ii.C3766a;
import io.sentry.config.a;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import ji.C3954d;
import ji.C3955e;
import ji.C3956f;
import ji.C3957g;
import ji.p;
import ji.r;
import ji.x;
import kc.d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import mi.EnumC4260C;
import mi.EnumC4261D;
import mi.EnumC4293j;
import mi.EnumC4312t;
import mi.F0;
import mi.g1;
import pi.AbstractC4599j;
import pj.AbstractC4600a;
import pj.c;
import q1.AbstractC4635g;
import q1.o;
import q1.q;
import q1.s;
import q1.w;
import q1.z;
import q7.b;
import q8.AbstractC4648a;
import qd.AbstractC4660e;
import qj.AbstractC4667a;
import r0.j;
import r2.AbstractC4687a;
import r3.AbstractC4694c;
import ug.B;
import ug.C;
import ug.C4925A;
import ug.C4926a;
import ug.C4928b;
import ug.C4935g;
import ug.C4937i;
import ug.C4945q;
import ug.C4947t;
import ug.C4950w;
import ug.C4952y;
import ug.C4953z;
import ug.D;
import ug.E;
import ug.EnumC4930c;
import ug.EnumC4932d;
import ug.EnumC4933e;
import ug.EnumC4934f;
import ug.EnumC4936h;
import ug.EnumC4938j;
import ug.EnumC4939k;
import ug.EnumC4940l;
import ug.EnumC4941m;
import ug.EnumC4942n;
import ug.EnumC4944p;
import ug.EnumC4949v;
import ug.EnumC4951x;
import ug.Q;
import x8.AbstractC5192a;
import y4.C5316i;
import za.i;

/* loaded from: classes.dex */
public class g extends t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44859a;

    public /* synthetic */ g(int i10) {
        this.f44859a = i10;
    }

    private final Object a(byte b7, ByteBuffer byteBuffer) {
        if (b7 == -127) {
            Long l10 = (Long) readValue(byteBuffer);
            if (l10 != null) {
                int longValue = (int) l10.longValue();
                EnumC4941m.f55707b.getClass();
                for (EnumC4941m enumC4941m : EnumC4941m.values()) {
                    if (enumC4941m.f55713a == longValue) {
                        return enumC4941m;
                    }
                }
                return null;
            }
        } else if (b7 == -126) {
            Long l11 = (Long) readValue(byteBuffer);
            if (l11 != null) {
                int longValue2 = (int) l11.longValue();
                EnumC4936h.f55660b.getClass();
                for (EnumC4936h enumC4936h : EnumC4936h.values()) {
                    if (enumC4936h.f55666a == longValue2) {
                        return enumC4936h;
                    }
                }
                return null;
            }
        } else if (b7 == -125) {
            Long l12 = (Long) readValue(byteBuffer);
            if (l12 != null) {
                int longValue3 = (int) l12.longValue();
                EnumC4939k.f55693b.getClass();
                for (EnumC4939k enumC4939k : EnumC4939k.values()) {
                    if (enumC4939k.f55699a == longValue3) {
                        return enumC4939k;
                    }
                }
                return null;
            }
        } else if (b7 == -124) {
            Long l13 = (Long) readValue(byteBuffer);
            if (l13 != null) {
                int longValue4 = (int) l13.longValue();
                EnumC4940l.f55701b.getClass();
                for (EnumC4940l enumC4940l : EnumC4940l.values()) {
                    if (enumC4940l.f55703a == longValue4) {
                        return enumC4940l;
                    }
                }
                return null;
            }
        } else if (b7 == -123) {
            Long l14 = (Long) readValue(byteBuffer);
            if (l14 != null) {
                int longValue5 = (int) l14.longValue();
                EnumC4942n.f55718b.getClass();
                for (EnumC4942n enumC4942n : EnumC4942n.values()) {
                    if (enumC4942n.f55722a == longValue5) {
                        return enumC4942n;
                    }
                }
                return null;
            }
        } else if (b7 == -122) {
            Long l15 = (Long) readValue(byteBuffer);
            if (l15 != null) {
                int longValue6 = (int) l15.longValue();
                EnumC4938j.f55688b.getClass();
                for (EnumC4938j enumC4938j : EnumC4938j.values()) {
                    if (enumC4938j.f55690a == longValue6) {
                        return enumC4938j;
                    }
                }
                return null;
            }
        } else if (b7 == -121) {
            Long l16 = (Long) readValue(byteBuffer);
            if (l16 != null) {
                int longValue7 = (int) l16.longValue();
                EnumC4933e.f55640b.getClass();
                for (EnumC4933e enumC4933e : EnumC4933e.values()) {
                    if (enumC4933e.f55642a == longValue7) {
                        return enumC4933e;
                    }
                }
                return null;
            }
        } else if (b7 == -120) {
            Long l17 = (Long) readValue(byteBuffer);
            if (l17 != null) {
                int longValue8 = (int) l17.longValue();
                EnumC4930c.f55626b.getClass();
                for (EnumC4930c enumC4930c : EnumC4930c.values()) {
                    if (enumC4930c.f55628a == longValue8) {
                        return enumC4930c;
                    }
                }
                return null;
            }
        } else if (b7 == -119) {
            Long l18 = (Long) readValue(byteBuffer);
            if (l18 != null) {
                int longValue9 = (int) l18.longValue();
                EnumC4932d.f55633b.getClass();
                for (EnumC4932d enumC4932d : EnumC4932d.values()) {
                    if (enumC4932d.f55635a == longValue9) {
                        return enumC4932d;
                    }
                }
                return null;
            }
        } else if (b7 == -118) {
            Long l19 = (Long) readValue(byteBuffer);
            if (l19 != null) {
                int longValue10 = (int) l19.longValue();
                EnumC4934f.f55649b.getClass();
                for (EnumC4934f enumC4934f : EnumC4934f.values()) {
                    if (enumC4934f.f55651a == longValue10) {
                        return enumC4934f;
                    }
                }
                return null;
            }
        } else if (b7 == -117) {
            Long l20 = (Long) readValue(byteBuffer);
            if (l20 != null) {
                int longValue11 = (int) l20.longValue();
                EnumC4944p.f55729b.getClass();
                for (EnumC4944p enumC4944p : EnumC4944p.values()) {
                    if (enumC4944p.f55739a == longValue11) {
                        return enumC4944p;
                    }
                }
                return null;
            }
        } else if (b7 == -116) {
            Long l21 = (Long) readValue(byteBuffer);
            if (l21 != null) {
                int longValue12 = (int) l21.longValue();
                C.f55513b.getClass();
                for (C c2 : C.values()) {
                    if (c2.f55519a == longValue12) {
                        return c2;
                    }
                }
                return null;
            }
        } else if (b7 == -115) {
            Long l22 = (Long) readValue(byteBuffer);
            if (l22 != null) {
                int longValue13 = (int) l22.longValue();
                EnumC4951x.f55822b.getClass();
                for (EnumC4951x enumC4951x : EnumC4951x.values()) {
                    if (enumC4951x.f55824a == longValue13) {
                        return enumC4951x;
                    }
                }
                return null;
            }
        } else if (b7 == -114) {
            Long l23 = (Long) readValue(byteBuffer);
            if (l23 != null) {
                int longValue14 = (int) l23.longValue();
                EnumC4949v.f55774b.getClass();
                for (EnumC4949v enumC4949v : EnumC4949v.values()) {
                    if (enumC4949v.f55781a == longValue14) {
                        return enumC4949v;
                    }
                }
            }
        } else if (b7 == -113) {
            Long l24 = (Long) readValue(byteBuffer);
            if (l24 != null) {
                int longValue15 = (int) l24.longValue();
                Q.f55571b.getClass();
                for (Q q5 : Q.values()) {
                    if (q5.f55593a == longValue15) {
                        return q5;
                    }
                }
                return null;
            }
        } else if (b7 == -112) {
            Object readValue = readValue(byteBuffer);
            List list = readValue instanceof List ? (List) readValue : null;
            if (list != null) {
                return AbstractC4687a.e(list);
            }
        } else if (b7 == -111) {
            Object readValue2 = readValue(byteBuffer);
            List list2 = readValue2 instanceof List ? (List) readValue2 : null;
            if (list2 != null) {
                return AbstractC4694c.f(list2);
            }
        } else if (b7 == -110) {
            Object readValue3 = readValue(byteBuffer);
            List list3 = readValue3 instanceof List ? (List) readValue3 : null;
            if (list3 != null) {
                return AbstractC4667a.c(list3);
            }
        } else if (b7 == -109) {
            Object readValue4 = readValue(byteBuffer);
            List list4 = readValue4 instanceof List ? (List) readValue4 : null;
            if (list4 != null) {
                return j.g(list4);
            }
        } else if (b7 == -108) {
            Object readValue5 = readValue(byteBuffer);
            List list5 = readValue5 instanceof List ? (List) readValue5 : null;
            if (list5 != null) {
                return q.f(list5);
            }
        } else if (b7 == -107) {
            Object readValue6 = readValue(byteBuffer);
            List list6 = readValue6 instanceof List ? (List) readValue6 : null;
            if (list6 != null) {
                return q1.j.f(list6);
            }
        } else if (b7 == -106) {
            Object readValue7 = readValue(byteBuffer);
            List list7 = readValue7 instanceof List ? (List) readValue7 : null;
            if (list7 != null) {
                return AbstractC4600a.f(list7);
            }
        } else if (b7 == -105) {
            Object readValue8 = readValue(byteBuffer);
            List list8 = readValue8 instanceof List ? (List) readValue8 : null;
            if (list8 != null) {
                return c.e(list8);
            }
        } else if (b7 == -104) {
            Object readValue9 = readValue(byteBuffer);
            List list9 = readValue9 instanceof List ? (List) readValue9 : null;
            if (list9 != null) {
                return w.c(list9);
            }
        } else if (b7 == -103) {
            Object readValue10 = readValue(byteBuffer);
            List list10 = readValue10 instanceof List ? (List) readValue10 : null;
            if (list10 != null) {
                return AbstractC4599j.i(list10);
            }
        } else if (b7 == -102) {
            Object readValue11 = readValue(byteBuffer);
            List list11 = readValue11 instanceof List ? (List) readValue11 : null;
            if (list11 != null) {
                return o.f(list11);
            }
        } else if (b7 == -101) {
            Object readValue12 = readValue(byteBuffer);
            List list12 = readValue12 instanceof List ? (List) readValue12 : null;
            if (list12 != null) {
                return AbstractC4635g.c(list12);
            }
        } else if (b7 == -100) {
            Object readValue13 = readValue(byteBuffer);
            List list13 = readValue13 instanceof List ? (List) readValue13 : null;
            if (list13 != null) {
                return s.d(list13);
            }
        } else if (b7 == -99) {
            Object readValue14 = readValue(byteBuffer);
            List list14 = readValue14 instanceof List ? (List) readValue14 : null;
            if (list14 != null) {
                return z.d(list14);
            }
        } else if (b7 == -98) {
            Object readValue15 = readValue(byteBuffer);
            List list15 = readValue15 instanceof List ? (List) readValue15 : null;
            if (list15 != null) {
                return AbstractC4648a.d(list15);
            }
        } else if (b7 == -97) {
            Object readValue16 = readValue(byteBuffer);
            List list16 = readValue16 instanceof List ? (List) readValue16 : null;
            if (list16 != null) {
                return q8.c.c(list16);
            }
        } else if (b7 == -96) {
            Object readValue17 = readValue(byteBuffer);
            List list17 = readValue17 instanceof List ? (List) readValue17 : null;
            if (list17 != null) {
                return b.c(list17);
            }
        } else if (b7 == -95) {
            Object readValue18 = readValue(byteBuffer);
            List list18 = readValue18 instanceof List ? (List) readValue18 : null;
            if (list18 != null) {
                return q7.c.c(list18);
            }
        } else if (b7 == -94) {
            Object readValue19 = readValue(byteBuffer);
            List list19 = readValue19 instanceof List ? (List) readValue19 : null;
            if (list19 != null) {
                return C5316i.e(list19);
            }
        } else {
            if (b7 != -93) {
                return super.readValueOfType(b7, byteBuffer);
            }
            Object readValue20 = readValue(byteBuffer);
            List list20 = readValue20 instanceof List ? (List) readValue20 : null;
            if (list20 != null) {
                return AbstractC4660e.g(list20);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v74, types: [ei.c[]] */
    /* JADX WARN: Type inference failed for: r10v75, types: [ei.v[]] */
    /* JADX WARN: Type inference failed for: r10v76, types: [ei.t[]] */
    /* JADX WARN: Type inference failed for: r10v94, types: [ji.p[]] */
    /* JADX WARN: Type inference failed for: r10v95, types: [ji.r[]] */
    /* JADX WARN: Type inference failed for: r2v13, types: [ji.f] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ji.p] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [ji.r] */
    /* JADX WARN: Type inference failed for: r2v6, types: [ei.c] */
    /* JADX WARN: Type inference failed for: r2v7, types: [ei.v] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [ei.t] */
    @Override // Sh.t
    public Object readValueOfType(byte b7, ByteBuffer byteBuffer) {
        Object obj;
        Object c3956f;
        switch (this.f44859a) {
            case 0:
                if (b7 == -127) {
                    Object readValue = readValue(byteBuffer);
                    List list = readValue instanceof List ? (List) readValue : null;
                    if (list != null) {
                        return im.c.q(list);
                    }
                    return null;
                }
                if (b7 != -126) {
                    return super.readValueOfType(b7, byteBuffer);
                }
                Object readValue2 = readValue(byteBuffer);
                List list2 = readValue2 instanceof List ? (List) readValue2 : null;
                if (list2 != null) {
                    return AbstractC1046a.y(list2);
                }
                return null;
            case 1:
                if (b7 != -127) {
                    return super.readValueOfType(b7, byteBuffer);
                }
                Object readValue3 = readValue(byteBuffer);
                List list3 = readValue3 instanceof List ? (List) readValue3 : null;
                if (list3 != null) {
                    return k.u(list3);
                }
                return null;
            case 2:
            default:
                return super.readValueOfType(b7, byteBuffer);
            case 3:
                if (b7 == -127) {
                    Object readValue4 = readValue(byteBuffer);
                    List list4 = readValue4 instanceof List ? (List) readValue4 : null;
                    if (list4 != null) {
                        return AbstractC2205j0.q(list4);
                    }
                    return null;
                }
                if (b7 == -126) {
                    Object readValue5 = readValue(byteBuffer);
                    List list5 = readValue5 instanceof List ? (List) readValue5 : null;
                    if (list5 != null) {
                        return AbstractC2093y.v(list5);
                    }
                    return null;
                }
                if (b7 == -125) {
                    Object readValue6 = readValue(byteBuffer);
                    List list6 = readValue6 instanceof List ? (List) readValue6 : null;
                    if (list6 != null) {
                        return im.c.r(list6);
                    }
                    return null;
                }
                if (b7 == -124) {
                    Object readValue7 = readValue(byteBuffer);
                    List list7 = readValue7 instanceof List ? (List) readValue7 : null;
                    if (list7 != null) {
                        return a.D(list7);
                    }
                    return null;
                }
                if (b7 == -123) {
                    Object readValue8 = readValue(byteBuffer);
                    List list8 = readValue8 instanceof List ? (List) readValue8 : null;
                    if (list8 != null) {
                        return i.v(list8);
                    }
                    return null;
                }
                if (b7 == -122) {
                    Object readValue9 = readValue(byteBuffer);
                    List list9 = readValue9 instanceof List ? (List) readValue9 : null;
                    if (list9 != null) {
                        return AbstractC5192a.r(list9);
                    }
                    return null;
                }
                if (b7 == -121) {
                    Object readValue10 = readValue(byteBuffer);
                    List list10 = readValue10 instanceof List ? (List) readValue10 : null;
                    if (list10 != null) {
                        return kotlin.jvm.internal.j.B(list10);
                    }
                    return null;
                }
                if (b7 != -120) {
                    return super.readValueOfType(b7, byteBuffer);
                }
                Object readValue11 = readValue(byteBuffer);
                List list11 = readValue11 instanceof List ? (List) readValue11 : null;
                if (list11 != null) {
                    return k.v(list11);
                }
                return null;
            case 4:
                if (b7 == -127) {
                    Long l10 = (Long) readValue(byteBuffer);
                    if (l10 == null) {
                        return null;
                    }
                    int longValue = (int) l10.longValue();
                    EnumC1525c.f23129b.getClass();
                    for (EnumC1525c enumC1525c : EnumC1525c.values()) {
                        if (enumC1525c.f23135a == longValue) {
                            return enumC1525c;
                        }
                    }
                    return null;
                }
                if (b7 != -126) {
                    if (b7 != -125) {
                        return super.readValueOfType(b7, byteBuffer);
                    }
                    Object readValue12 = readValue(byteBuffer);
                    List list12 = readValue12 instanceof List ? (List) readValue12 : null;
                    if (list12 != null) {
                        return AbstractC5192a.s(list12);
                    }
                    return null;
                }
                Object readValue13 = readValue(byteBuffer);
                List list13 = readValue13 instanceof List ? (List) readValue13 : null;
                if (list13 == null) {
                    return null;
                }
                Object obj2 = list13.get(0);
                Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
                long longValue2 = ((Long) obj2).longValue();
                Object obj3 = list13.get(1);
                Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                return new C1523a(longValue2, ((Long) obj3).longValue(), (String) list13.get(2), (String) list13.get(3));
            case 5:
                if (b7 == -127) {
                    Long l11 = (Long) readValue(byteBuffer);
                    if (l11 == null) {
                        return null;
                    }
                    long longValue3 = l11.longValue();
                    EnumC1654v0.f24051b.getClass();
                    return C1123a.k((int) longValue3);
                }
                if (b7 == -126) {
                    Long l12 = (Long) readValue(byteBuffer);
                    if (l12 == null) {
                        return null;
                    }
                    long longValue4 = l12.longValue();
                    G0.f23784b.getClass();
                    return y0.k((int) longValue4);
                }
                if (b7 == -125) {
                    Long l13 = (Long) readValue(byteBuffer);
                    if (l13 == null) {
                        return null;
                    }
                    long longValue5 = l13.longValue();
                    z0.f24097b.getClass();
                    return y0.g((int) longValue5);
                }
                if (b7 == -124) {
                    Long l14 = (Long) readValue(byteBuffer);
                    if (l14 == null) {
                        return null;
                    }
                    long longValue6 = l14.longValue();
                    EnumC1645q0.f24010b.getClass();
                    return C1123a.i((int) longValue6);
                }
                if (b7 == -123) {
                    Long l15 = (Long) readValue(byteBuffer);
                    if (l15 == null) {
                        return null;
                    }
                    long longValue7 = l15.longValue();
                    EnumC1623f0.f23903b.getClass();
                    return C1123a.h((int) longValue7);
                }
                if (b7 == -122) {
                    Long l16 = (Long) readValue(byteBuffer);
                    if (l16 == null) {
                        return null;
                    }
                    long longValue8 = l16.longValue();
                    C0.f23747b.getClass();
                    return y0.j((int) longValue8);
                }
                if (b7 == -121) {
                    Long l17 = (Long) readValue(byteBuffer);
                    if (l17 == null) {
                        return null;
                    }
                    long longValue9 = l17.longValue();
                    A0.f23739b.getClass();
                    return y0.i((int) longValue9);
                }
                if (b7 == -120) {
                    Long l18 = (Long) readValue(byteBuffer);
                    if (l18 == null) {
                        return null;
                    }
                    long longValue10 = l18.longValue();
                    EnumC1650t0.f24027b.getClass();
                    return C1123a.j((int) longValue10);
                }
                if (b7 == -119) {
                    Object readValue14 = readValue(byteBuffer);
                    List list14 = readValue14 instanceof List ? (List) readValue14 : null;
                    if (list14 != null) {
                        return d.v(list14);
                    }
                    return null;
                }
                if (b7 == -118) {
                    Object readValue15 = readValue(byteBuffer);
                    List list15 = readValue15 instanceof List ? (List) readValue15 : null;
                    if (list15 != null) {
                        return k.w(list15);
                    }
                    return null;
                }
                if (b7 == -117) {
                    Object readValue16 = readValue(byteBuffer);
                    List list16 = readValue16 instanceof List ? (List) readValue16 : null;
                    if (list16 != null) {
                        return AbstractC5192a.t(list16);
                    }
                    return null;
                }
                if (b7 == -116) {
                    Object readValue17 = readValue(byteBuffer);
                    List list17 = readValue17 instanceof List ? (List) readValue17 : null;
                    if (list17 != null) {
                        return i.w(list17);
                    }
                    return null;
                }
                if (b7 == -115) {
                    Object readValue18 = readValue(byteBuffer);
                    List list18 = readValue18 instanceof List ? (List) readValue18 : null;
                    if (list18 != null) {
                        return l.w(list18);
                    }
                    return null;
                }
                if (b7 == -114) {
                    Object readValue19 = readValue(byteBuffer);
                    List list19 = readValue19 instanceof List ? (List) readValue19 : null;
                    if (list19 != null) {
                        return Hf.c.A(list19);
                    }
                    return null;
                }
                if (b7 == -113) {
                    Object readValue20 = readValue(byteBuffer);
                    List list20 = readValue20 instanceof List ? (List) readValue20 : null;
                    if (list20 != null) {
                        return K0.c.z(list20);
                    }
                    return null;
                }
                if (b7 == -112) {
                    Object readValue21 = readValue(byteBuffer);
                    List list21 = readValue21 instanceof List ? (List) readValue21 : null;
                    if (list21 != null) {
                        return Ol.d.v(list21);
                    }
                    return null;
                }
                if (b7 == -111) {
                    Object readValue22 = readValue(byteBuffer);
                    List list22 = readValue22 instanceof List ? (List) readValue22 : null;
                    if (list22 != null) {
                        return Mj.a.z(list22);
                    }
                    return null;
                }
                if (b7 == -110) {
                    Object readValue23 = readValue(byteBuffer);
                    List list23 = readValue23 instanceof List ? (List) readValue23 : null;
                    if (list23 != null) {
                        return Ol.l.B(list23);
                    }
                    return null;
                }
                if (b7 == -109) {
                    Object readValue24 = readValue(byteBuffer);
                    List list24 = readValue24 instanceof List ? (List) readValue24 : null;
                    if (list24 != null) {
                        return J.t(list24);
                    }
                    return null;
                }
                if (b7 == -108) {
                    Object readValue25 = readValue(byteBuffer);
                    List list25 = readValue25 instanceof List ? (List) readValue25 : null;
                    if (list25 != null) {
                        return AbstractC2093y.x(list25);
                    }
                    return null;
                }
                if (b7 == -107) {
                    Object readValue26 = readValue(byteBuffer);
                    List list26 = readValue26 instanceof List ? (List) readValue26 : null;
                    if (list26 != null) {
                        return AbstractC2205j0.s(list26);
                    }
                    return null;
                }
                if (b7 == -106) {
                    Object readValue27 = readValue(byteBuffer);
                    List list27 = readValue27 instanceof List ? (List) readValue27 : null;
                    if (list27 != null) {
                        return Ol.l.C(list27);
                    }
                    return null;
                }
                if (b7 == -105) {
                    Object readValue28 = readValue(byteBuffer);
                    List list28 = readValue28 instanceof List ? (List) readValue28 : null;
                    if (list28 != null) {
                        return AbstractC1046a.z(list28);
                    }
                    return null;
                }
                if (b7 == -104) {
                    Object readValue29 = readValue(byteBuffer);
                    List list29 = readValue29 instanceof List ? (List) readValue29 : null;
                    if (list29 != null) {
                        return com.bumptech.glide.c.s(list29);
                    }
                    return null;
                }
                if (b7 == -103) {
                    Object readValue30 = readValue(byteBuffer);
                    List list30 = readValue30 instanceof List ? (List) readValue30 : null;
                    if (list30 != null) {
                        return android.support.v4.media.session.a.s(list30);
                    }
                    return null;
                }
                if (b7 == -102) {
                    Object readValue31 = readValue(byteBuffer);
                    List list31 = readValue31 instanceof List ? (List) readValue31 : null;
                    if (list31 != null) {
                        return im.c.t(list31);
                    }
                    return null;
                }
                if (b7 == -101) {
                    Object readValue32 = readValue(byteBuffer);
                    List list32 = readValue32 instanceof List ? (List) readValue32 : null;
                    if (list32 != null) {
                        return k.x(list32);
                    }
                    return null;
                }
                if (b7 == -100) {
                    Object readValue33 = readValue(byteBuffer);
                    List list33 = readValue33 instanceof List ? (List) readValue33 : null;
                    if (list33 != null) {
                        return l.x(list33);
                    }
                    return null;
                }
                if (b7 == -99) {
                    Object readValue34 = readValue(byteBuffer);
                    List list34 = readValue34 instanceof List ? (List) readValue34 : null;
                    if (list34 != null) {
                        return Hf.c.B(list34);
                    }
                    return null;
                }
                if (b7 == -98) {
                    Object readValue35 = readValue(byteBuffer);
                    List list35 = readValue35 instanceof List ? (List) readValue35 : null;
                    if (list35 != null) {
                        return Qb.a.n(list35);
                    }
                    return null;
                }
                if (b7 == -97) {
                    Object readValue36 = readValue(byteBuffer);
                    List list36 = readValue36 instanceof List ? (List) readValue36 : null;
                    if (list36 != null) {
                        return AbstractC5192a.u(list36);
                    }
                    return null;
                }
                if (b7 == -96) {
                    Object readValue37 = readValue(byteBuffer);
                    List list37 = readValue37 instanceof List ? (List) readValue37 : null;
                    if (list37 != null) {
                        return K0.c.A(list37);
                    }
                    return null;
                }
                if (b7 == -95) {
                    Object readValue38 = readValue(byteBuffer);
                    List list38 = readValue38 instanceof List ? (List) readValue38 : null;
                    if (list38 != null) {
                        return Ol.d.w(list38);
                    }
                    return null;
                }
                if (b7 == -94) {
                    Object readValue39 = readValue(byteBuffer);
                    List list39 = readValue39 instanceof List ? (List) readValue39 : null;
                    if (list39 != null) {
                        return com.bumptech.glide.d.v(list39);
                    }
                    return null;
                }
                if (b7 == -93) {
                    Object readValue40 = readValue(byteBuffer);
                    List list40 = readValue40 instanceof List ? (List) readValue40 : null;
                    if (list40 != null) {
                        return a.F(list40);
                    }
                    return null;
                }
                if (b7 == -92) {
                    Object readValue41 = readValue(byteBuffer);
                    List list41 = readValue41 instanceof List ? (List) readValue41 : null;
                    if (list41 != null) {
                        return jc.g.u(list41);
                    }
                    return null;
                }
                if (b7 == -91) {
                    Object readValue42 = readValue(byteBuffer);
                    List list42 = readValue42 instanceof List ? (List) readValue42 : null;
                    if (list42 != null) {
                        return Zl.b.t(list42);
                    }
                    return null;
                }
                if (b7 == -90) {
                    Object readValue43 = readValue(byteBuffer);
                    List list43 = readValue43 instanceof List ? (List) readValue43 : null;
                    if (list43 != null) {
                        return AbstractC2083t.t(list43);
                    }
                    return null;
                }
                if (b7 == -89) {
                    Object readValue44 = readValue(byteBuffer);
                    List list44 = readValue44 instanceof List ? (List) readValue44 : null;
                    if (list44 != null) {
                        return kotlin.jvm.internal.j.C(list44);
                    }
                    return null;
                }
                if (b7 == -88) {
                    Object readValue45 = readValue(byteBuffer);
                    List list45 = readValue45 instanceof List ? (List) readValue45 : null;
                    if (list45 != null) {
                        return kotlin.jvm.internal.j.D(list45);
                    }
                    return null;
                }
                if (b7 == -87) {
                    Object readValue46 = readValue(byteBuffer);
                    List list46 = readValue46 instanceof List ? (List) readValue46 : null;
                    if (list46 != null) {
                        return d.w(list46);
                    }
                    return null;
                }
                if (b7 == -86) {
                    Object readValue47 = readValue(byteBuffer);
                    List list47 = readValue47 instanceof List ? (List) readValue47 : null;
                    if (list47 != null) {
                        return i.x(list47);
                    }
                    return null;
                }
                if (b7 == -85) {
                    Object readValue48 = readValue(byteBuffer);
                    List list48 = readValue48 instanceof List ? (List) readValue48 : null;
                    if (list48 != null) {
                        return Mj.a.A(list48);
                    }
                    return null;
                }
                if (b7 == -84) {
                    Object readValue49 = readValue(byteBuffer);
                    List list49 = readValue49 instanceof List ? (List) readValue49 : null;
                    if (list49 != null) {
                        return Qb.a.o(list49);
                    }
                    return null;
                }
                if (b7 == -83) {
                    Object readValue50 = readValue(byteBuffer);
                    List list50 = readValue50 instanceof List ? (List) readValue50 : null;
                    if (list50 != null) {
                        return com.bumptech.glide.c.r(list50);
                    }
                    return null;
                }
                if (b7 == -82) {
                    Object readValue51 = readValue(byteBuffer);
                    List list51 = readValue51 instanceof List ? (List) readValue51 : null;
                    if (list51 != null) {
                        return a.E(list51);
                    }
                    return null;
                }
                if (b7 == -81) {
                    Object readValue52 = readValue(byteBuffer);
                    List list52 = readValue52 instanceof List ? (List) readValue52 : null;
                    if (list52 != null) {
                        return AbstractC2205j0.r(list52);
                    }
                    return null;
                }
                if (b7 == -80) {
                    Object readValue53 = readValue(byteBuffer);
                    List list53 = readValue53 instanceof List ? (List) readValue53 : null;
                    if (list53 != null) {
                        return com.bumptech.glide.d.u(list53);
                    }
                    return null;
                }
                if (b7 == -79) {
                    Object readValue54 = readValue(byteBuffer);
                    List list54 = readValue54 instanceof List ? (List) readValue54 : null;
                    if (list54 != null) {
                        return AbstractC2083t.s(list54);
                    }
                    return null;
                }
                if (b7 == -78) {
                    Object readValue55 = readValue(byteBuffer);
                    List list55 = readValue55 instanceof List ? (List) readValue55 : null;
                    if (list55 != null) {
                        return AbstractC2093y.w(list55);
                    }
                    return null;
                }
                if (b7 == -77) {
                    Object readValue56 = readValue(byteBuffer);
                    List list56 = readValue56 instanceof List ? (List) readValue56 : null;
                    if (list56 != null) {
                        return im.c.s(list56);
                    }
                    return null;
                }
                if (b7 != -76) {
                    return super.readValueOfType(b7, byteBuffer);
                }
                Object readValue57 = readValue(byteBuffer);
                List list57 = readValue57 instanceof List ? (List) readValue57 : null;
                if (list57 != null) {
                    return jc.g.t(list57);
                }
                return null;
            case 6:
                if (b7 == -127) {
                    Long l19 = (Long) readValue(byteBuffer);
                    if (l19 == null) {
                        return null;
                    }
                    int longValue11 = (int) l19.longValue();
                    ei.t.f44173b.getClass();
                    ?? values = ei.t.values();
                    int length = values.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        obj = values[i10];
                        if (obj.f44175a == longValue11) {
                            return obj;
                        }
                    }
                    return null;
                }
                if (b7 == -126) {
                    Long l20 = (Long) readValue(byteBuffer);
                    if (l20 == null) {
                        return null;
                    }
                    int longValue12 = (int) l20.longValue();
                    v.f44178b.getClass();
                    ?? values2 = v.values();
                    int length2 = values2.length;
                    for (int i11 = 0; i11 < length2; i11++) {
                        obj = values2[i11];
                        if (obj.f44180a == longValue12) {
                            return obj;
                        }
                    }
                    return null;
                }
                if (b7 == -125) {
                    Long l21 = (Long) readValue(byteBuffer);
                    if (l21 == null) {
                        return null;
                    }
                    int longValue13 = (int) l21.longValue();
                    ei.c.f44126b.getClass();
                    ?? values3 = ei.c.values();
                    int length3 = values3.length;
                    for (int i12 = 0; i12 < length3; i12++) {
                        obj = values3[i12];
                        if (obj.f44130a == longValue13) {
                            return obj;
                        }
                    }
                    return null;
                }
                if (b7 == -124) {
                    Object readValue58 = readValue(byteBuffer);
                    List list58 = readValue58 instanceof List ? (List) readValue58 : null;
                    if (list58 != null) {
                        return Zl.b.u(list58);
                    }
                    return null;
                }
                if (b7 == -123) {
                    Object readValue59 = readValue(byteBuffer);
                    List list59 = readValue59 instanceof List ? (List) readValue59 : null;
                    if (list59 != null) {
                        return AbstractC1046a.A(list59);
                    }
                    return null;
                }
                if (b7 == -122) {
                    Object readValue60 = readValue(byteBuffer);
                    List list60 = readValue60 instanceof List ? (List) readValue60 : null;
                    if (list60 != null) {
                        return android.support.v4.media.session.a.t(list60);
                    }
                    return null;
                }
                if (b7 == -121) {
                    Object readValue61 = readValue(byteBuffer);
                    List list61 = readValue61 instanceof List ? (List) readValue61 : null;
                    if (list61 != null) {
                        return AbstractC2083t.u(list61);
                    }
                    return null;
                }
                if (b7 == -120) {
                    Object readValue62 = readValue(byteBuffer);
                    List list62 = readValue62 instanceof List ? (List) readValue62 : null;
                    if (list62 != null) {
                        return com.bumptech.glide.d.w(list62);
                    }
                    return null;
                }
                if (b7 == -119) {
                    Object readValue63 = readValue(byteBuffer);
                    List list63 = readValue63 instanceof List ? (List) readValue63 : null;
                    if (list63 != null) {
                        return Qb.a.p(list63);
                    }
                    return null;
                }
                if (b7 != -118) {
                    return super.readValueOfType(b7, byteBuffer);
                }
                Object readValue64 = readValue(byteBuffer);
                List list64 = readValue64 instanceof List ? (List) readValue64 : null;
                if (list64 != null) {
                    return J.u(list64);
                }
                return null;
            case 7:
                if (b7 == -127) {
                    Object readValue65 = readValue(byteBuffer);
                    List list65 = readValue65 instanceof List ? (List) readValue65 : null;
                    if (list65 != null) {
                        return i.y(list65);
                    }
                    return null;
                }
                if (b7 != -126) {
                    return super.readValueOfType(b7, byteBuffer);
                }
                Object readValue66 = readValue(byteBuffer);
                List list66 = readValue66 instanceof List ? (List) readValue66 : null;
                if (list66 != null) {
                    return k.y(list66);
                }
                return null;
            case 8:
                if (b7 == -127) {
                    Long l22 = (Long) readValue(byteBuffer);
                    if (l22 == null) {
                        return null;
                    }
                    int longValue14 = (int) l22.longValue();
                    r.f50134b.getClass();
                    ?? values4 = r.values();
                    int length4 = values4.length;
                    for (int i13 = 0; i13 < length4; i13++) {
                        c3956f = values4[i13];
                        if (c3956f.f50136a == longValue14) {
                            return c3956f;
                        }
                    }
                    return null;
                }
                if (b7 == -126) {
                    Long l23 = (Long) readValue(byteBuffer);
                    if (l23 == null) {
                        return null;
                    }
                    int longValue15 = (int) l23.longValue();
                    p.f50126b.getClass();
                    ?? values5 = p.values();
                    int length5 = values5.length;
                    for (int i14 = 0; i14 < length5; i14++) {
                        c3956f = values5[i14];
                        if (c3956f.f50133a != longValue15) {
                        }
                    }
                    return null;
                }
                if (b7 == -125) {
                    Object readValue67 = readValue(byteBuffer);
                    List list67 = readValue67 instanceof List ? (List) readValue67 : null;
                    if (list67 != null) {
                        return jc.g.v(list67);
                    }
                    return null;
                }
                if (b7 == -124) {
                    Object readValue68 = readValue(byteBuffer);
                    List list68 = readValue68 instanceof List ? (List) readValue68 : null;
                    if (list68 != null) {
                        return l.y(list68);
                    }
                    return null;
                }
                if (b7 == -123) {
                    Object readValue69 = readValue(byteBuffer);
                    List list69 = readValue69 instanceof List ? (List) readValue69 : null;
                    if (list69 != null) {
                        return d.x(list69);
                    }
                    return null;
                }
                if (b7 == -122) {
                    Object readValue70 = readValue(byteBuffer);
                    List list70 = readValue70 instanceof List ? (List) readValue70 : null;
                    if (list70 != null) {
                        return AbstractC2205j0.t(list70);
                    }
                    return null;
                }
                if (b7 == -121) {
                    Object readValue71 = readValue(byteBuffer);
                    List list71 = readValue71 instanceof List ? (List) readValue71 : null;
                    if (list71 != null) {
                        return AbstractC5192a.v(list71);
                    }
                    return null;
                }
                if (b7 != -120) {
                    if (b7 == -119) {
                        Object readValue72 = readValue(byteBuffer);
                        List list72 = readValue72 instanceof List ? (List) readValue72 : null;
                        if (list72 == null) {
                            return null;
                        }
                        Object obj4 = list72.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                        long longValue16 = ((Long) obj4).longValue();
                        Object obj5 = list72.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                        return new x(longValue16, ((Long) obj5).longValue());
                    }
                    if (b7 == -118) {
                        Object readValue73 = readValue(byteBuffer);
                        List list73 = readValue73 instanceof List ? (List) readValue73 : null;
                        if (list73 != null) {
                            return i.z(list73);
                        }
                        return null;
                    }
                    if (b7 == -117) {
                        Object readValue74 = readValue(byteBuffer);
                        List list74 = readValue74 instanceof List ? (List) readValue74 : null;
                        if (list74 != null) {
                            return im.c.u(list74);
                        }
                        return null;
                    }
                    if (b7 == -116) {
                        Object readValue75 = readValue(byteBuffer);
                        List list75 = readValue75 instanceof List ? (List) readValue75 : null;
                        if (list75 != null) {
                            return a.G(list75);
                        }
                        return null;
                    }
                    if (b7 != -115) {
                        return super.readValueOfType(b7, byteBuffer);
                    }
                    Object readValue76 = readValue(byteBuffer);
                    List list76 = readValue76 instanceof List ? (List) readValue76 : null;
                    if (list76 != null) {
                        return k.z(list76);
                    }
                    return null;
                }
                Object readValue77 = readValue(byteBuffer);
                List list77 = readValue77 instanceof List ? (List) readValue77 : null;
                if (list77 == null) {
                    return null;
                }
                Object obj6 = list77.get(0);
                Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                r rVar = (r) list77.get(1);
                Object obj7 = list77.get(2);
                Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                c3956f = new C3956f((String) obj6, rVar, (Map) obj7, (String) list77.get(3));
                return c3956f;
            case 9:
                if (b7 == -127) {
                    Long l24 = (Long) readValue(byteBuffer);
                    if (l24 != null) {
                        int longValue17 = (int) l24.longValue();
                        EnumC4312t.f52060b.getClass();
                        for (EnumC4312t enumC4312t : EnumC4312t.values()) {
                            if (enumC4312t.f52066a == longValue17) {
                                return enumC4312t;
                            }
                        }
                    }
                } else if (b7 == -126) {
                    Long l25 = (Long) readValue(byteBuffer);
                    if (l25 != null) {
                        int longValue18 = (int) l25.longValue();
                        EnumC4293j.f52034b.getClass();
                        for (EnumC4293j enumC4293j : EnumC4293j.values()) {
                            if (enumC4293j.f52042a == longValue18) {
                                return enumC4293j;
                            }
                        }
                        return null;
                    }
                } else if (b7 == -125) {
                    Long l26 = (Long) readValue(byteBuffer);
                    if (l26 != null) {
                        int longValue19 = (int) l26.longValue();
                        EnumC4261D.f51921b.getClass();
                        for (EnumC4261D enumC4261D : EnumC4261D.values()) {
                            if (enumC4261D.f51924a == longValue19) {
                                return enumC4261D;
                            }
                        }
                        return null;
                    }
                } else if (b7 == -124) {
                    Long l27 = (Long) readValue(byteBuffer);
                    if (l27 != null) {
                        int longValue20 = (int) l27.longValue();
                        F0.f51925b.getClass();
                        for (F0 f02 : F0.values()) {
                            if (f02.f51934a == longValue20) {
                                return f02;
                            }
                        }
                        return null;
                    }
                } else if (b7 == -123) {
                    Long l28 = (Long) readValue(byteBuffer);
                    if (l28 != null) {
                        int longValue21 = (int) l28.longValue();
                        EnumC4260C.f51918b.getClass();
                        for (EnumC4260C enumC4260C : EnumC4260C.values()) {
                            if (enumC4260C.f51920a == longValue21) {
                                return enumC4260C;
                            }
                        }
                        return null;
                    }
                } else {
                    if (b7 != -122) {
                        return super.readValueOfType(b7, byteBuffer);
                    }
                    Long l29 = (Long) readValue(byteBuffer);
                    if (l29 != null) {
                        int longValue22 = (int) l29.longValue();
                        g1.f52027b.getClass();
                        for (g1 g1Var : g1.values()) {
                            if (g1Var.f52029a == longValue22) {
                                return g1Var;
                            }
                        }
                        return null;
                    }
                }
                return null;
            case 10:
                return a(b7, byteBuffer);
        }
    }

    @Override // Sh.t
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        switch (this.f44859a) {
            case 0:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof b)) {
                    if (!(obj instanceof a)) {
                        super.writeValue(stream, obj);
                        break;
                    } else {
                        stream.write(130);
                        writeValue(stream, ((a) obj).a());
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, ((b) obj).b());
                    break;
                }
            case 1:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof Xh.a)) {
                    super.writeValue(stream, obj);
                    break;
                } else {
                    stream.write(129);
                    Xh.a aVar = (Xh.a) obj;
                    writeValue(stream, CollectionsKt.listOf(aVar.f18359a, aVar.f18360b));
                    break;
                }
            case 2:
                Intrinsics.d(stream, "stream");
                super.writeValue(stream, obj);
                break;
            case 3:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof ai.c)) {
                    if (!(obj instanceof ai.b)) {
                        if (!(obj instanceof ai.d)) {
                            if (!(obj instanceof e)) {
                                if (!(obj instanceof ai.t)) {
                                    if (!(obj instanceof ai.s)) {
                                        if (!(obj instanceof ai.q)) {
                                            if (!(obj instanceof ai.r)) {
                                                super.writeValue(stream, obj);
                                                break;
                                            } else {
                                                stream.write(136);
                                                writeValue(stream, ((ai.r) obj).a());
                                                break;
                                            }
                                        } else {
                                            stream.write(135);
                                            writeValue(stream, ((ai.q) obj).d());
                                            break;
                                        }
                                    } else {
                                        stream.write(134);
                                        writeValue(stream, ((ai.s) obj).c());
                                        break;
                                    }
                                } else {
                                    stream.write(133);
                                    writeValue(stream, ((ai.t) obj).c());
                                    break;
                                }
                            } else {
                                stream.write(132);
                                writeValue(stream, ((e) obj).d());
                                break;
                            }
                        } else {
                            stream.write(131);
                            writeValue(stream, ((ai.d) obj).a());
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, ((ai.b) obj).d());
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, ((ai.c) obj).f());
                    break;
                }
            case 4:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof EnumC1525c)) {
                    if (!(obj instanceof C1523a)) {
                        if (!(obj instanceof C1524b)) {
                            super.writeValue(stream, obj);
                            break;
                        } else {
                            stream.write(131);
                            writeValue(stream, ((C1524b) obj).a());
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, ((C1523a) obj).a());
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, Integer.valueOf(((EnumC1525c) obj).f23135a));
                    break;
                }
            case 5:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof EnumC1654v0)) {
                    if (!(obj instanceof G0)) {
                        if (!(obj instanceof z0)) {
                            if (!(obj instanceof EnumC1645q0)) {
                                if (!(obj instanceof EnumC1623f0)) {
                                    if (!(obj instanceof C0)) {
                                        if (!(obj instanceof A0)) {
                                            if (!(obj instanceof EnumC1650t0)) {
                                                if (!(obj instanceof T)) {
                                                    if (!(obj instanceof V)) {
                                                        if (!(obj instanceof W)) {
                                                            if (!(obj instanceof X)) {
                                                                if (!(obj instanceof Y)) {
                                                                    if (!(obj instanceof Z)) {
                                                                        if (!(obj instanceof C1613a0)) {
                                                                            if (!(obj instanceof C1617c0)) {
                                                                                if (!(obj instanceof C1615b0)) {
                                                                                    if (!(obj instanceof C1619d0)) {
                                                                                        if (!(obj instanceof C1625g0)) {
                                                                                            if (!(obj instanceof C1639n0)) {
                                                                                                if (!(obj instanceof C1641o0)) {
                                                                                                    if (!(obj instanceof K0)) {
                                                                                                        if (!(obj instanceof C1629i0)) {
                                                                                                            if (!(obj instanceof C1633k0)) {
                                                                                                                if (!(obj instanceof C1631j0)) {
                                                                                                                    if (!(obj instanceof C1643p0)) {
                                                                                                                        if (!(obj instanceof x0)) {
                                                                                                                            if (!(obj instanceof E0)) {
                                                                                                                                if (!(obj instanceof ci.F0)) {
                                                                                                                                    if (!(obj instanceof C1621e0)) {
                                                                                                                                        if (!(obj instanceof B0)) {
                                                                                                                                            if (!(obj instanceof H0)) {
                                                                                                                                                if (!(obj instanceof J0)) {
                                                                                                                                                    if (!(obj instanceof C1635l0)) {
                                                                                                                                                        if (!(obj instanceof C1646r0)) {
                                                                                                                                                            if (!(obj instanceof C1648s0)) {
                                                                                                                                                                if (!(obj instanceof C1627h0)) {
                                                                                                                                                                    if (!(obj instanceof C1637m0)) {
                                                                                                                                                                        if (!(obj instanceof U)) {
                                                                                                                                                                            if (!(obj instanceof w0)) {
                                                                                                                                                                                if (!(obj instanceof C1652u0)) {
                                                                                                                                                                                    if (!(obj instanceof D0)) {
                                                                                                                                                                                        if (!(obj instanceof I0)) {
                                                                                                                                                                                            if (!(obj instanceof L0)) {
                                                                                                                                                                                                if (!(obj instanceof K)) {
                                                                                                                                                                                                    if (!(obj instanceof ci.Q)) {
                                                                                                                                                                                                        if (!(obj instanceof O)) {
                                                                                                                                                                                                            if (!(obj instanceof L)) {
                                                                                                                                                                                                                if (!(obj instanceof M)) {
                                                                                                                                                                                                                    if (!(obj instanceof N)) {
                                                                                                                                                                                                                        if (!(obj instanceof P)) {
                                                                                                                                                                                                                            if (!(obj instanceof S)) {
                                                                                                                                                                                                                                super.writeValue(stream, obj);
                                                                                                                                                                                                                                break;
                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                stream.write(180);
                                                                                                                                                                                                                                writeValue(stream, ((S) obj).a());
                                                                                                                                                                                                                                break;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                            stream.write(179);
                                                                                                                                                                                                                            writeValue(stream, ((P) obj).a());
                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                        stream.write(178);
                                                                                                                                                                                                                        writeValue(stream, ((N) obj).a());
                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    stream.write(177);
                                                                                                                                                                                                                    writeValue(stream, ((M) obj).a());
                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                stream.write(176);
                                                                                                                                                                                                                writeValue(stream, ((L) obj).a());
                                                                                                                                                                                                                break;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            stream.write(175);
                                                                                                                                                                                                            writeValue(stream, ((O) obj).a());
                                                                                                                                                                                                            break;
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        stream.write(174);
                                                                                                                                                                                                        writeValue(stream, ((ci.Q) obj).a());
                                                                                                                                                                                                        break;
                                                                                                                                                                                                    }
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    stream.write(173);
                                                                                                                                                                                                    writeValue(stream, ((K) obj).a());
                                                                                                                                                                                                    break;
                                                                                                                                                                                                }
                                                                                                                                                                                            } else {
                                                                                                                                                                                                stream.write(172);
                                                                                                                                                                                                writeValue(stream, ((L0) obj).a());
                                                                                                                                                                                                break;
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            stream.write(171);
                                                                                                                                                                                            writeValue(stream, ((I0) obj).a());
                                                                                                                                                                                            break;
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        stream.write(170);
                                                                                                                                                                                        writeValue(stream, ((D0) obj).a());
                                                                                                                                                                                        break;
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    stream.write(169);
                                                                                                                                                                                    writeValue(stream, ((C1652u0) obj).c());
                                                                                                                                                                                    break;
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                stream.write(168);
                                                                                                                                                                                writeValue(stream, ((w0) obj).k());
                                                                                                                                                                                break;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            stream.write(167);
                                                                                                                                                                            writeValue(stream, ((U) obj).a());
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        stream.write(166);
                                                                                                                                                                        writeValue(stream, ((C1637m0) obj).a());
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    stream.write(165);
                                                                                                                                                                    writeValue(stream, ((C1627h0) obj).a());
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                stream.write(164);
                                                                                                                                                                writeValue(stream, ((C1648s0) obj).a());
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            stream.write(163);
                                                                                                                                                            writeValue(stream, ((C1646r0) obj).a());
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        stream.write(162);
                                                                                                                                                        writeValue(stream, ((C1635l0) obj).a());
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    stream.write(161);
                                                                                                                                                    writeValue(stream, ((J0) obj).a());
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                stream.write(160);
                                                                                                                                                writeValue(stream, ((H0) obj).a());
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            stream.write(159);
                                                                                                                                            writeValue(stream, ((B0) obj).a());
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        stream.write(158);
                                                                                                                                        writeValue(stream, ((C1621e0) obj).a());
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    stream.write(157);
                                                                                                                                    writeValue(stream, ((ci.F0) obj).a());
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                stream.write(156);
                                                                                                                                writeValue(stream, ((E0) obj).a());
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            stream.write(155);
                                                                                                                            writeValue(stream, ((x0) obj).a());
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        stream.write(154);
                                                                                                                        writeValue(stream, ((C1643p0) obj).a());
                                                                                                                        break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    stream.write(153);
                                                                                                                    writeValue(stream, ((C1631j0) obj).a());
                                                                                                                    break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                stream.write(152);
                                                                                                                writeValue(stream, ((C1633k0) obj).a());
                                                                                                                break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            stream.write(151);
                                                                                                            writeValue(stream, ((C1629i0) obj).a());
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        stream.write(150);
                                                                                                        writeValue(stream, ((K0) obj).a());
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    stream.write(149);
                                                                                                    writeValue(stream, ((C1641o0) obj).a());
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                stream.write(148);
                                                                                                writeValue(stream, ((C1639n0) obj).a());
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            stream.write(147);
                                                                                            writeValue(stream, ((C1625g0) obj).a());
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        stream.write(146);
                                                                                        writeValue(stream, ((C1619d0) obj).a());
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    stream.write(145);
                                                                                    writeValue(stream, ((C1615b0) obj).a());
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                stream.write(144);
                                                                                writeValue(stream, ((C1617c0) obj).a());
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            stream.write(143);
                                                                            writeValue(stream, ((C1613a0) obj).a());
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        stream.write(142);
                                                                        writeValue(stream, ((Z) obj).a());
                                                                        break;
                                                                    }
                                                                } else {
                                                                    stream.write(141);
                                                                    writeValue(stream, ((Y) obj).a());
                                                                    break;
                                                                }
                                                            } else {
                                                                stream.write(140);
                                                                writeValue(stream, ((X) obj).a());
                                                                break;
                                                            }
                                                        } else {
                                                            stream.write(139);
                                                            writeValue(stream, ((W) obj).a());
                                                            break;
                                                        }
                                                    } else {
                                                        stream.write(138);
                                                        writeValue(stream, ((V) obj).a());
                                                        break;
                                                    }
                                                } else {
                                                    stream.write(137);
                                                    writeValue(stream, ((T) obj).a());
                                                    break;
                                                }
                                            } else {
                                                stream.write(136);
                                                writeValue(stream, Long.valueOf(((EnumC1650t0) obj).a()));
                                                break;
                                            }
                                        } else {
                                            stream.write(135);
                                            writeValue(stream, Long.valueOf(((A0) obj).a()));
                                            break;
                                        }
                                    } else {
                                        stream.write(134);
                                        writeValue(stream, Long.valueOf(((C0) obj).a()));
                                        break;
                                    }
                                } else {
                                    stream.write(133);
                                    writeValue(stream, Long.valueOf(((EnumC1623f0) obj).a()));
                                    break;
                                }
                            } else {
                                stream.write(132);
                                writeValue(stream, Long.valueOf(((EnumC1645q0) obj).a()));
                                break;
                            }
                        } else {
                            stream.write(131);
                            writeValue(stream, Long.valueOf(((z0) obj).a()));
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, Long.valueOf(((G0) obj).a()));
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, Long.valueOf(((EnumC1654v0) obj).a()));
                    break;
                }
            case 6:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof ei.t)) {
                    if (!(obj instanceof v)) {
                        if (!(obj instanceof ei.c)) {
                            if (!(obj instanceof ei.e)) {
                                if (!(obj instanceof ei.q)) {
                                    if (!(obj instanceof ei.r)) {
                                        if (!(obj instanceof ei.w)) {
                                            if (!(obj instanceof u)) {
                                                if (!(obj instanceof C3217a)) {
                                                    if (!(obj instanceof ei.b)) {
                                                        super.writeValue(stream, obj);
                                                        break;
                                                    } else {
                                                        stream.write(138);
                                                        writeValue(stream, ((ei.b) obj).a());
                                                        break;
                                                    }
                                                } else {
                                                    stream.write(137);
                                                    writeValue(stream, ((C3217a) obj).a());
                                                    break;
                                                }
                                            } else {
                                                stream.write(136);
                                                writeValue(stream, ((u) obj).c());
                                                break;
                                            }
                                        } else {
                                            stream.write(135);
                                            writeValue(stream, ((ei.w) obj).b());
                                            break;
                                        }
                                    } else {
                                        stream.write(134);
                                        writeValue(stream, ((ei.r) obj).b());
                                        break;
                                    }
                                } else {
                                    stream.write(133);
                                    writeValue(stream, ((ei.q) obj).d());
                                    break;
                                }
                            } else {
                                stream.write(132);
                                writeValue(stream, ((ei.e) obj).c());
                                break;
                            }
                        } else {
                            stream.write(131);
                            writeValue(stream, Long.valueOf(((ei.c) obj).a()));
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, Long.valueOf(((v) obj).a()));
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, Long.valueOf(((ei.t) obj).a()));
                    break;
                }
            case 7:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof ii.j)) {
                    if (!(obj instanceof C3766a)) {
                        super.writeValue(stream, obj);
                        break;
                    } else {
                        stream.write(130);
                        writeValue(stream, ((C3766a) obj).b());
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, ((ii.j) obj).d());
                    break;
                }
            case 8:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof r)) {
                    if (!(obj instanceof p)) {
                        if (!(obj instanceof ji.j)) {
                            if (!(obj instanceof ji.u)) {
                                if (!(obj instanceof ji.k)) {
                                    if (!(obj instanceof C3954d)) {
                                        if (!(obj instanceof ji.s)) {
                                            if (!(obj instanceof C3956f)) {
                                                if (!(obj instanceof x)) {
                                                    if (!(obj instanceof ji.t)) {
                                                        if (!(obj instanceof C3955e)) {
                                                            if (!(obj instanceof C3957g)) {
                                                                if (!(obj instanceof ji.o)) {
                                                                    super.writeValue(stream, obj);
                                                                    break;
                                                                } else {
                                                                    stream.write(141);
                                                                    writeValue(stream, ((ji.o) obj).a());
                                                                    break;
                                                                }
                                                            } else {
                                                                stream.write(140);
                                                                writeValue(stream, ((C3957g) obj).a());
                                                                break;
                                                            }
                                                        } else {
                                                            stream.write(139);
                                                            writeValue(stream, ((C3955e) obj).a());
                                                            break;
                                                        }
                                                    } else {
                                                        stream.write(138);
                                                        writeValue(stream, ((ji.t) obj).a());
                                                        break;
                                                    }
                                                } else {
                                                    stream.write(137);
                                                    writeValue(stream, ((x) obj).a());
                                                    break;
                                                }
                                            } else {
                                                stream.write(136);
                                                writeValue(stream, ((C3956f) obj).a());
                                                break;
                                            }
                                        } else {
                                            stream.write(135);
                                            writeValue(stream, ((ji.s) obj).b());
                                            break;
                                        }
                                    } else {
                                        stream.write(134);
                                        writeValue(stream, ((C3954d) obj).a());
                                        break;
                                    }
                                } else {
                                    stream.write(133);
                                    writeValue(stream, ((ji.k) obj).a());
                                    break;
                                }
                            } else {
                                stream.write(132);
                                writeValue(stream, ((ji.u) obj).a());
                                break;
                            }
                        } else {
                            stream.write(131);
                            writeValue(stream, ((ji.j) obj).a());
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, Long.valueOf(((p) obj).a()));
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, Long.valueOf(((r) obj).a()));
                    break;
                }
            case 9:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof EnumC4312t)) {
                    if (!(obj instanceof EnumC4293j)) {
                        if (!(obj instanceof EnumC4261D)) {
                            if (!(obj instanceof F0)) {
                                if (!(obj instanceof EnumC4260C)) {
                                    if (!(obj instanceof g1)) {
                                        super.writeValue(stream, obj);
                                        break;
                                    } else {
                                        stream.write(134);
                                        writeValue(stream, Long.valueOf(((g1) obj).a()));
                                        break;
                                    }
                                } else {
                                    stream.write(133);
                                    writeValue(stream, Long.valueOf(((EnumC4260C) obj).a()));
                                    break;
                                }
                            } else {
                                stream.write(132);
                                writeValue(stream, Long.valueOf(((F0) obj).a()));
                                break;
                            }
                        } else {
                            stream.write(131);
                            writeValue(stream, Long.valueOf(((EnumC4261D) obj).a()));
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, Long.valueOf(((EnumC4293j) obj).a()));
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, Long.valueOf(((EnumC4312t) obj).a()));
                    break;
                }
            default:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof EnumC4941m)) {
                    if (!(obj instanceof EnumC4936h)) {
                        if (!(obj instanceof EnumC4939k)) {
                            if (!(obj instanceof EnumC4940l)) {
                                if (!(obj instanceof EnumC4942n)) {
                                    if (!(obj instanceof EnumC4938j)) {
                                        if (!(obj instanceof EnumC4933e)) {
                                            if (!(obj instanceof EnumC4930c)) {
                                                if (!(obj instanceof EnumC4932d)) {
                                                    if (!(obj instanceof EnumC4934f)) {
                                                        if (!(obj instanceof EnumC4944p)) {
                                                            if (!(obj instanceof C)) {
                                                                if (!(obj instanceof EnumC4951x)) {
                                                                    if (!(obj instanceof EnumC4949v)) {
                                                                        if (!(obj instanceof Q)) {
                                                                            if (!(obj instanceof ug.w0)) {
                                                                                if (!(obj instanceof ug.x0)) {
                                                                                    if (!(obj instanceof ug.O)) {
                                                                                        if (!(obj instanceof ug.P)) {
                                                                                            if (!(obj instanceof C4937i)) {
                                                                                                if (!(obj instanceof C4928b)) {
                                                                                                    if (!(obj instanceof ug.z0)) {
                                                                                                        if (!(obj instanceof ug.A0)) {
                                                                                                            if (!(obj instanceof C4947t)) {
                                                                                                                if (!(obj instanceof ug.y0)) {
                                                                                                                    if (!(obj instanceof C4935g)) {
                                                                                                                        if (!(obj instanceof C4926a)) {
                                                                                                                            if (!(obj instanceof C4945q)) {
                                                                                                                                if (!(obj instanceof C4950w)) {
                                                                                                                                    if (!(obj instanceof C4925A)) {
                                                                                                                                        if (!(obj instanceof D)) {
                                                                                                                                            if (!(obj instanceof C4952y)) {
                                                                                                                                                if (!(obj instanceof C4953z)) {
                                                                                                                                                    if (!(obj instanceof B)) {
                                                                                                                                                        if (!(obj instanceof E)) {
                                                                                                                                                            super.writeValue(stream, obj);
                                                                                                                                                            break;
                                                                                                                                                        } else {
                                                                                                                                                            stream.write(163);
                                                                                                                                                            writeValue(stream, ((E) obj).d());
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        stream.write(162);
                                                                                                                                                        writeValue(stream, ((B) obj).d());
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    stream.write(161);
                                                                                                                                                    writeValue(stream, ((C4953z) obj).a());
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                stream.write(160);
                                                                                                                                                writeValue(stream, ((C4952y) obj).a());
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            stream.write(159);
                                                                                                                                            writeValue(stream, ((D) obj).a());
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        stream.write(158);
                                                                                                                                        writeValue(stream, ((C4925A) obj).a());
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    stream.write(157);
                                                                                                                                    writeValue(stream, ((C4950w) obj).a());
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                stream.write(156);
                                                                                                                                writeValue(stream, ((C4945q) obj).b());
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            stream.write(155);
                                                                                                                            writeValue(stream, ((C4926a) obj).b());
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        stream.write(154);
                                                                                                                        writeValue(stream, ((C4935g) obj).a());
                                                                                                                        break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    stream.write(153);
                                                                                                                    writeValue(stream, ((ug.y0) obj).c());
                                                                                                                    break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                stream.write(152);
                                                                                                                writeValue(stream, ((C4947t) obj).d());
                                                                                                                break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            stream.write(151);
                                                                                                            writeValue(stream, ((ug.A0) obj).d());
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        stream.write(150);
                                                                                                        writeValue(stream, ((ug.z0) obj).b());
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    stream.write(149);
                                                                                                    writeValue(stream, ((C4928b) obj).g());
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                stream.write(148);
                                                                                                writeValue(stream, ((C4937i) obj).a());
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            stream.write(147);
                                                                                            writeValue(stream, ((ug.P) obj).a());
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        stream.write(146);
                                                                                        writeValue(stream, ((ug.O) obj).a());
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    stream.write(145);
                                                                                    writeValue(stream, ((ug.x0) obj).a());
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                stream.write(144);
                                                                                writeValue(stream, ((ug.w0) obj).a());
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            stream.write(143);
                                                                            writeValue(stream, Long.valueOf(((Q) obj).a()));
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        stream.write(142);
                                                                        writeValue(stream, Long.valueOf(((EnumC4949v) obj).f55781a));
                                                                        break;
                                                                    }
                                                                } else {
                                                                    stream.write(141);
                                                                    writeValue(stream, Long.valueOf(((EnumC4951x) obj).a()));
                                                                    break;
                                                                }
                                                            } else {
                                                                stream.write(140);
                                                                writeValue(stream, Long.valueOf(((C) obj).a()));
                                                                break;
                                                            }
                                                        } else {
                                                            stream.write(139);
                                                            writeValue(stream, Long.valueOf(((EnumC4944p) obj).a()));
                                                            break;
                                                        }
                                                    } else {
                                                        stream.write(138);
                                                        writeValue(stream, Long.valueOf(((EnumC4934f) obj).a()));
                                                        break;
                                                    }
                                                } else {
                                                    stream.write(137);
                                                    writeValue(stream, Long.valueOf(((EnumC4932d) obj).a()));
                                                    break;
                                                }
                                            } else {
                                                stream.write(136);
                                                writeValue(stream, Long.valueOf(((EnumC4930c) obj).a()));
                                                break;
                                            }
                                        } else {
                                            stream.write(135);
                                            writeValue(stream, Long.valueOf(((EnumC4933e) obj).a()));
                                            break;
                                        }
                                    } else {
                                        stream.write(134);
                                        writeValue(stream, Long.valueOf(((EnumC4938j) obj).a()));
                                        break;
                                    }
                                } else {
                                    stream.write(133);
                                    writeValue(stream, Long.valueOf(((EnumC4942n) obj).a()));
                                    break;
                                }
                            } else {
                                stream.write(132);
                                writeValue(stream, Long.valueOf(((EnumC4940l) obj).a()));
                                break;
                            }
                        } else {
                            stream.write(131);
                            writeValue(stream, Long.valueOf(((EnumC4939k) obj).a()));
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, Long.valueOf(((EnumC4936h) obj).a()));
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, Long.valueOf(((EnumC4941m) obj).a()));
                    break;
                }
        }
    }
}
