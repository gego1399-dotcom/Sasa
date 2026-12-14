package Ck;

import Qk.AbstractC0744z;
import Qk.F;
import ak.AbstractC1177V;
import ak.C1202u;
import ak.C1207z;
import ak.InterfaceC1168L;
import ak.InterfaceC1179X;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import dk.J;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class h {
    static {
        C5431b.j(new C5432c("kotlin.jvm.JvmInline"));
    }

    public static final boolean a(InterfaceC1184c interfaceC1184c) {
        Intrinsics.d(interfaceC1184c, "<this>");
        if (!(interfaceC1184c instanceof J)) {
            return false;
        }
        InterfaceC1168L correspondingProperty = ((J) interfaceC1184c).d3();
        Intrinsics.c(correspondingProperty, "correspondingProperty");
        return d(correspondingProperty);
    }

    public static final boolean b(InterfaceC1191j interfaceC1191j) {
        Intrinsics.d(interfaceC1191j, "<this>");
        return (interfaceC1191j instanceof InterfaceC1186e) && (((InterfaceC1186e) interfaceC1191j).M0() instanceof C1202u);
    }

    public static final boolean c(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        InterfaceC1188g j10 = abstractC0744z.x().j();
        if (j10 != null) {
            return b(j10);
        }
        return false;
    }

    public static final boolean d(InterfaceC1179X interfaceC1179X) {
        if (interfaceC1179X.A0() != null) {
            return false;
        }
        InterfaceC1191j j10 = interfaceC1179X.j();
        C5435f c5435f = null;
        InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
        if (interfaceC1186e != null) {
            int i10 = Gk.e.f5788a;
            AbstractC1177V M02 = interfaceC1186e.M0();
            C1202u c1202u = M02 instanceof C1202u ? (C1202u) M02 : null;
            if (c1202u != null) {
                c5435f = c1202u.f20054a;
            }
        }
        return Intrinsics.areEqual(c5435f, interfaceC1179X.getName());
    }

    public static final boolean e(InterfaceC1191j interfaceC1191j) {
        if (b(interfaceC1191j)) {
            return true;
        }
        return (interfaceC1191j instanceof InterfaceC1186e) && (((InterfaceC1186e) interfaceC1191j).M0() instanceof C1207z);
    }

    public static final F f(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        InterfaceC1188g j10 = abstractC0744z.x().j();
        InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
        if (interfaceC1186e != null) {
            int i10 = Gk.e.f5788a;
            AbstractC1177V M02 = interfaceC1186e.M0();
            C1202u c1202u = M02 instanceof C1202u ? (C1202u) M02 : null;
            if (c1202u != null) {
                return (F) c1202u.f20055b;
            }
        }
        return null;
    }
}
