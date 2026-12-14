package A;

import A0.C0067k;
import A0.C0076u;
import A0.InterfaceC0074s;
import Em.InterfaceC0301f;
import G0.C0394c;
import Mk.C0604d;
import Qk.AbstractC0744z;
import Qk.C0743y;
import S0.J0;
import T0.C0;
import T0.C0935w0;
import T0.D0;
import T0.F0;
import V3.AbstractC0990u;
import V3.C0983m;
import V3.C0985o;
import a1.C1108h;
import a1.C1117q;
import a1.InterfaceC1098A;
import ak.AbstractC1204w;
import ak.InterfaceC1160D;
import ak.InterfaceC1164H;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c5.C1585d;
import ck.InterfaceC1664c;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import dl.C3056n;
import h0.InterfaceC3475b0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import nf.C4430a;
import ok.C4536a;
import pi.AbstractC4599j;
import t0.InterfaceC4835p;
import uk.C4991j;
import wk.AbstractC5122a;
import wk.C5127f;
import wk.InterfaceC5126e;
import xj.C5226j;
import y.AbstractC5271n;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes3.dex */
public final class P extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f64d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(int i10, Object obj) {
        super(1);
        this.f63c = i10;
        this.f64d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [Qk.y] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v21, types: [Qk.y] */
    /* JADX WARN: Type inference failed for: r6v22, types: [Qk.y] */
    /* JADX WARN: Type inference failed for: r6v23 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object it) {
        InterfaceC1160D interfaceC1160D;
        B9.g a2;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Qk.U e10;
        int i10 = this.f63c;
        float f6 = BitmapDescriptorFactory.HUE_RED;
        int i11 = 0;
        int i12 = 1;
        Object obj = this.f64d;
        switch (i10) {
            case 0:
                B.r rVar = (B.r) it;
                float f10 = rVar.f1254b;
                if (f10 < BitmapDescriptorFactory.HUE_RED) {
                    f10 = 0.0f;
                }
                if (f10 > 1.0f) {
                    f10 = 1.0f;
                }
                float f11 = rVar.f1255c;
                if (f11 < -0.5f) {
                    f11 = -0.5f;
                }
                if (f11 > 0.5f) {
                    f11 = 0.5f;
                }
                float f12 = rVar.f1256d;
                float f13 = f12 >= -0.5f ? f12 : -0.5f;
                float f14 = f13 <= 0.5f ? f13 : 0.5f;
                float f15 = rVar.f1253a;
                if (f15 >= BitmapDescriptorFactory.HUE_RED) {
                    f6 = f15;
                }
                return new C0076u(C0076u.a(A0.M.b(f10, f11, f14, f6 <= 1.0f ? f6 : 1.0f, B0.d.f1357x), (B0.c) obj));
            case 1:
                A0.N n = (A0.N) it;
                A0.S s6 = (A0.S) obj;
                n.f(s6.f268o);
                n.g(s6.f269p);
                n.a(s6.f270q);
                n.i(s6.f271r);
                n.e(BitmapDescriptorFactory.HUE_RED);
                float f16 = s6.f272s;
                if (n.f255i != f16) {
                    n.f247a |= 2048;
                    n.f255i = f16;
                }
                n.q(s6.f273t);
                n.j(s6.u);
                n.c(s6.f274v);
                if (!Intrinsics.areEqual(null, null)) {
                    n.f247a |= 131072;
                }
                n.b(s6.f275w);
                n.o(s6.f276x);
                int i13 = s6.f277y;
                if (n.f260p != i13) {
                    n.f247a |= 524288;
                    n.f260p = i13;
                }
                if (!Intrinsics.areEqual(null, null)) {
                    n.f247a |= 262144;
                }
                return Unit.INSTANCE;
            case 2:
                Intrinsics.c(it, "it");
                ((Zk.n) obj).add(it);
                return Unit.INSTANCE;
            case 3:
                C0.d dVar = (C0.d) it;
                D0.c cVar = (D0.c) obj;
                C0067k c0067k = cVar.f3069l;
                if (cVar.n && cVar.f3077w && c0067k != null) {
                    com.google.android.gms.auth.api.signin.internal.i j02 = dVar.j0();
                    long G5 = j02.G();
                    j02.v().k();
                    try {
                        ((com.google.android.gms.auth.api.signin.internal.i) ((s0) j02.f28677b).f200b).v().n(c0067k);
                        cVar.c(dVar);
                    } finally {
                        j02.v().i();
                        j02.O(G5);
                    }
                } else {
                    cVar.c(dVar);
                }
                return Unit.INSTANCE;
            case 4:
                InterfaceC1206y it2 = (InterfaceC1206y) it;
                Intrinsics.d(it2, "it");
                return it2.i().p((Xj.j) obj);
            case 5:
                Intrinsics.d((InterfaceC1206y) it, "it");
                return (AbstractC0744z) obj;
            case 6:
                ((InterfaceC0301f) obj).cancel();
                return Unit.INSTANCE;
            case 7:
                ((F0.a) obj).e((C0.d) it);
                return Unit.INSTANCE;
            case 8:
                G0.E e11 = (G0.E) it;
                C0394c c0394c = (C0394c) obj;
                c0394c.g(e11);
                Function1 function1 = c0394c.f5342i;
                if (function1 != null) {
                    function1.invoke(e11);
                }
                return Unit.INSTANCE;
            case 9:
                Throwable th2 = (Throwable) it;
                M0.N n3 = (M0.N) obj;
                C3056n c3056n = n3.f9960c;
                if (c3056n != null) {
                    c3056n.a(th2);
                }
                n3.f9960c = null;
                return Unit.INSTANCE;
            case 10:
                C5432c fqName = (C5432c) it;
                Intrinsics.d(fqName, "fqName");
                Zj.p pVar = (Zj.p) obj;
                Nk.d c2 = pVar.c(fqName);
                if (c2 == null) {
                    return null;
                }
                Mk.i iVar = pVar.f19383c;
                if (iVar != null) {
                    c2.e3(iVar);
                    return c2;
                }
                Intrinsics.k("components");
                throw null;
            case 11:
                Mk.f key = (Mk.f) it;
                Intrinsics.d(key, "key");
                Mk.g gVar = (Mk.g) obj;
                C5431b c5431b = key.f10366a;
                Mk.i iVar2 = gVar.f10369a;
                Iterator it3 = iVar2.f10382k.iterator();
                while (it3.hasNext()) {
                    InterfaceC1186e b7 = ((InterfaceC1664c) it3.next()).b(c5431b);
                    if (b7 != null) {
                        return b7;
                    }
                }
                if (Mk.g.f10368c.contains(c5431b)) {
                    return null;
                }
                C0604d c0604d = key.f10367b;
                if (c0604d == null && (c0604d = iVar2.f10375d.k(c5431b)) == null) {
                    return null;
                }
                InterfaceC5126e interfaceC5126e = c0604d.f10362a;
                C4991j c4991j = c0604d.f10363b;
                AbstractC5122a abstractC5122a = c0604d.f10364c;
                InterfaceC1170N interfaceC1170N = c0604d.f10365d;
                C5431b f17 = c5431b.f();
                if (f17 != null) {
                    InterfaceC1186e a10 = gVar.a(f17, null);
                    Ok.j jVar = a10 instanceof Ok.j ? (Ok.j) a10 : null;
                    if (jVar == null) {
                        return null;
                    }
                    C5435f i14 = c5431b.i();
                    Intrinsics.c(i14, "classId.shortClassName");
                    if (!jVar.x().m().contains(i14)) {
                        return null;
                    }
                    a2 = jVar.f11509l;
                } else {
                    InterfaceC1164H interfaceC1164H = iVar2.f10377f;
                    C5432c g8 = c5431b.g();
                    Intrinsics.c(g8, "classId.packageFqName");
                    Iterator it4 = AbstractC1204w.i(interfaceC1164H, g8).iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            interfaceC1160D = it4.next();
                            InterfaceC1160D interfaceC1160D2 = (InterfaceC1160D) interfaceC1160D;
                            if (interfaceC1160D2 instanceof Nk.d) {
                                C5435f i15 = c5431b.i();
                                Intrinsics.c(i15, "classId.shortClassName");
                                if (((Ok.p) ((Nk.d) interfaceC1160D2).n0()).m().contains(i15)) {
                                }
                            }
                        } else {
                            interfaceC1160D = 0;
                        }
                    }
                    InterfaceC1160D interfaceC1160D3 = interfaceC1160D;
                    if (interfaceC1160D3 == null) {
                        return null;
                    }
                    uk.X x10 = c4991j.f56301E;
                    Intrinsics.c(x10, "classProto.typeTable");
                    I3.k kVar = new I3.k(x10);
                    C5127f c5127f = C5127f.f57126a;
                    uk.e0 e0Var = c4991j.f56303G;
                    Intrinsics.c(e0Var, "classProto.versionRequirementTable");
                    a2 = iVar2.a(interfaceC1160D3, interfaceC5126e, kVar, AbstractC4599j.h(e0Var), abstractC5122a, null);
                }
                return new Ok.j(a2, c4991j, interfaceC5126e, abstractC5122a, interfaceC1170N);
            case 12:
                Rk.f kotlinTypeRefiner = (Rk.f) it;
                Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
                ?? r6 = (C0743y) obj;
                LinkedHashSet linkedHashSet = r6.f13063b;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it5 = linkedHashSet.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((AbstractC0744z) it5.next()).D(kotlinTypeRefiner));
                    i11 = 1;
                }
                if (i11 != 0) {
                    AbstractC0744z abstractC0744z = r6.f13062a;
                    r4 = abstractC0744z != null ? abstractC0744z.D(kotlinTypeRefiner) : null;
                    arrayList.isEmpty();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                    linkedHashSet2.hashCode();
                    ?? c0743y = new C0743y(linkedHashSet2);
                    c0743y.f13062a = r4;
                    r4 = c0743y;
                }
                if (r4 != null) {
                    r6 = r4;
                }
                return r6.a();
            case 13:
                Qk.T t9 = (Qk.T) it;
                Y.i iVar3 = (Y.i) obj;
                InterfaceC1173Q interfaceC1173Q = t9.f13010a;
                C4536a c4536a = t9.f13011b;
                Set set = c4536a.f53589e;
                if (set != null && set.contains(interfaceC1173Q.c3())) {
                    return iVar3.H0(c4536a);
                }
                Qk.F m = interfaceC1173Q.m();
                Intrinsics.c(m, "typeParameter.defaultType");
                LinkedHashSet<InterfaceC1173Q> linkedHashSet3 = new LinkedHashSet();
                Ol.l.y(m, m, linkedHashSet3, set);
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet3, 10);
                int l10 = kotlin.collections.z.l(collectionSizeOrDefault2);
                if (l10 < 16) {
                    l10 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
                for (InterfaceC1173Q interfaceC1173Q2 : linkedHashSet3) {
                    if (set == null || !set.contains(interfaceC1173Q2)) {
                        Set set2 = c4536a.f53589e;
                        e10 = C4430a.e(interfaceC1173Q2, c4536a, iVar3, iVar3.I0(interfaceC1173Q2, C4536a.a(c4536a, 0, false, set2 != null ? kotlin.collections.G.r(set2, interfaceC1173Q) : kotlin.collections.o.i(interfaceC1173Q), null, 47)));
                    } else {
                        e10 = Qk.c0.l(interfaceC1173Q2, c4536a);
                    }
                    Pair pair = new Pair(interfaceC1173Q2.v(), e10);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                Qk.a0 a0Var = new Qk.a0(new Qk.L(i12, linkedHashMap));
                List upperBounds = interfaceC1173Q.getUpperBounds();
                Intrinsics.c(upperBounds, "typeParameter.upperBounds");
                C5226j V0 = iVar3.V0(a0Var, upperBounds, c4536a);
                if (V0.f57686a.isEmpty()) {
                    return iVar3.H0(c4536a);
                }
                if (V0.f57686a.f57676i == 1) {
                    return (AbstractC0744z) CollectionsKt.q0(V0);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
            case 14:
                ((j0.e) obj).b((InterfaceC4835p) it);
                return Boolean.TRUE;
            case 15:
                return Boolean.valueOf(((AbstractC5271n) obj).a(((C1117q) it).f19672g));
            case 16:
                return Boolean.valueOf(T0.F.b((C1117q) it, (Resources) obj));
            case 17:
                Configuration configuration = new Configuration((Configuration) it);
                h0.C c4 = AndroidCompositionLocals_androidKt.f21098a;
                ((InterfaceC3475b0) obj).setValue(configuration);
                return Unit.INSTANCE;
            case 18:
                return new H9.k(5, (C0935w0) obj);
            case 19:
                if (C0.f15188b.compareAndSet(false, true)) {
                    ((fl.i) obj).n(Unit.INSTANCE);
                }
                return Unit.INSTANCE;
            case 20:
                C0.d dVar2 = (C0.d) it;
                InterfaceC0074s v10 = dVar2.j0().v();
                Function2 function2 = ((D0) obj).f15194d;
                if (function2 != null) {
                    function2.invoke(v10, (D0.c) dVar2.j0().f28678c);
                }
                return Unit.INSTANCE;
            case 21:
                i1.n nVar = (i1.n) it;
                Y.o oVar = nVar.f46621b;
                if (oVar != null) {
                    nVar.a(oVar);
                    nVar.f46621b = null;
                }
                F0 f02 = (F0) obj;
                j0.e eVar = f02.f15249d;
                Object[] objArr = eVar.f49735a;
                int i16 = eVar.f49737c;
                while (true) {
                    if (i11 >= i16) {
                        i11 = -1;
                    } else if (!Intrinsics.areEqual((J0) objArr[i11], nVar)) {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    eVar.n(i11);
                }
                if (eVar.f49737c == 0) {
                    f02.f15247b.invoke();
                }
                return Unit.INSTANCE;
            case 22:
                C0983m backStackEntry = (C0983m) it;
                V3.Y y6 = (V3.Y) obj;
                Intrinsics.d(backStackEntry, "backStackEntry");
                V3.E e12 = backStackEntry.f16670b;
                if (e12 == null) {
                    e12 = null;
                }
                if (e12 == null) {
                    return null;
                }
                backStackEntry.a();
                V3.E c10 = y6.c(e12);
                if (c10 == null) {
                    return null;
                }
                if (Intrinsics.areEqual(c10, e12)) {
                    return backStackEntry;
                }
                C0985o b8 = y6.b();
                Bundle f18 = c10.f(backStackEntry.a());
                AbstractC0990u abstractC0990u = b8.f16689h;
                return V2.f.j(abstractC0990u.f16712a, c10, f18, abstractC0990u.g(), abstractC0990u.f16725p);
            case 23:
                Intrinsics.d((String) it, "it");
                return Integer.valueOf(((AtomicInteger) ((io.sentry.internal.debugmeta.b) obj).f49153c).getAndIncrement());
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                if (((Throwable) it) != null) {
                    ((CancellationSignal) obj).cancel();
                }
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                a1.x.c((InterfaceC1098A) it, ((C1108h) obj).f19627a);
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                ((List) it).add((Float) ((L.D) obj).invoke());
                return true;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                Map.Entry entry = (Map.Entry) it;
                Intrinsics.d(entry, "entry");
                View view = (View) entry.getValue();
                WeakHashMap weakHashMap = R1.W.f13115a;
                return Boolean.valueOf(CollectionsKt.D((Collection) obj, view.getTransitionName()));
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                InterfaceC1206y module = (InterfaceC1206y) it;
                Intrinsics.d(module, "module");
                return module.i().h(((Xj.h) obj).t());
            default:
                ((C1585d) obj).f23562k = true;
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(V3.Y y6, V3.O o3) {
        super(1);
        this.f63c = 22;
        this.f64d = y6;
    }
}
