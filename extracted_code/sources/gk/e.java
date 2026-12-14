package Gk;

import Ck.f;
import Rk.g;
import Xj.h;
import Zk.q;
import ak.InterfaceC1160D;
import ak.InterfaceC1167K;
import ak.InterfaceC1168L;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import ak.InterfaceC1206y;
import bk.InterfaceC1530b;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import dk.AbstractC3003C;
import dk.G;
import dk.S;
import kotlin.collections.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5788a = 0;

    static {
        C5435f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE);
    }

    public static final boolean a(S s6) {
        Boolean e10 = q.e(o.h(s6), a.f5782b, b.f5784a);
        Intrinsics.c(e10, "ifAny(\n        listOf(th…eclaresDefaultValue\n    )");
        return e10.booleanValue();
    }

    public static InterfaceC1184c b(InterfaceC1184c interfaceC1184c, Function1 predicate) {
        Intrinsics.d(interfaceC1184c, "<this>");
        Intrinsics.d(predicate, "predicate");
        return (InterfaceC1184c) q.c(o.h(interfaceC1184c), new a(1), new c(new Ref.ObjectRef(), predicate));
    }

    public static final C5432c c(InterfaceC1192k interfaceC1192k) {
        Intrinsics.d(interfaceC1192k, "<this>");
        C5434e h6 = h(interfaceC1192k);
        if (!h6.d()) {
            h6 = null;
        }
        if (h6 != null) {
            return h6.g();
        }
        return null;
    }

    public static final InterfaceC1186e d(InterfaceC1530b interfaceC1530b) {
        Intrinsics.d(interfaceC1530b, "<this>");
        InterfaceC1188g j10 = interfaceC1530b.getType().x().j();
        if (j10 instanceof InterfaceC1186e) {
            return (InterfaceC1186e) j10;
        }
        return null;
    }

    public static final h e(InterfaceC1191j interfaceC1191j) {
        Intrinsics.d(interfaceC1191j, "<this>");
        return j(interfaceC1191j).i();
    }

    public static final C5431b f(InterfaceC1188g interfaceC1188g) {
        InterfaceC1191j j10;
        C5431b f6;
        if (interfaceC1188g == null || (j10 = interfaceC1188g.j()) == null) {
            return null;
        }
        if (j10 instanceof InterfaceC1160D) {
            return new C5431b(((AbstractC3003C) ((InterfaceC1160D) j10)).f42759e, interfaceC1188g.getName());
        }
        if (!(j10 instanceof InterfaceC1189h) || (f6 = f((InterfaceC1188g) j10)) == null) {
            return null;
        }
        return f6.d(interfaceC1188g.getName());
    }

    public static final C5432c g(InterfaceC1191j interfaceC1191j) {
        Intrinsics.d(interfaceC1191j, "<this>");
        C5432c h6 = f.h(interfaceC1191j);
        return h6 != null ? h6 : f.g(interfaceC1191j.j()).b(interfaceC1191j.getName()).g();
    }

    public static final C5434e h(InterfaceC1191j interfaceC1191j) {
        Intrinsics.d(interfaceC1191j, "<this>");
        C5434e g8 = f.g(interfaceC1191j);
        Intrinsics.c(g8, "getFqName(this)");
        return g8;
    }

    public static final void i(InterfaceC1206y interfaceC1206y) {
        Intrinsics.d(interfaceC1206y, "<this>");
        if (interfaceC1206y.e2(g.f14589a) != null) {
            throw new ClassCastException();
        }
    }

    public static final InterfaceC1206y j(InterfaceC1191j interfaceC1191j) {
        Intrinsics.d(interfaceC1191j, "<this>");
        InterfaceC1206y d7 = f.d(interfaceC1191j);
        Intrinsics.c(d7, "getContainingModule(this)");
        return d7;
    }

    public static final InterfaceC1184c k(InterfaceC1184c interfaceC1184c) {
        Intrinsics.d(interfaceC1184c, "<this>");
        if (!(interfaceC1184c instanceof InterfaceC1167K)) {
            return interfaceC1184c;
        }
        InterfaceC1168L correspondingProperty = ((G) ((InterfaceC1167K) interfaceC1184c)).d3();
        Intrinsics.c(correspondingProperty, "correspondingProperty");
        return correspondingProperty;
    }
}
