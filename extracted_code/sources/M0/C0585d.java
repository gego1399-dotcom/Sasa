package M0;

import B.V0;
import Qk.AbstractC0744z;
import Qk.U;
import Qk.a0;
import Qk.e0;
import S0.C0866f;
import S0.C0888x;
import S0.T;
import S0.X;
import T0.AbstractC0891a;
import T0.Q0;
import T0.Y0;
import T0.b1;
import Uj.C0949f;
import Uj.m0;
import Uj.n0;
import Uj.o0;
import Uj.r0;
import Uj.y0;
import V3.C0983m;
import V3.C0985o;
import a1.C1109i;
import a1.C1117q;
import a1.C1118r;
import ak.AbstractC1204w;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import android.view.KeyEvent;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import bk.InterfaceC1536h;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import com.shakebugs.shake.internal.C2752j;
import com.shakebugs.shake.internal.domain.models.ActivityEvent;
import com.shakebugs.shake.internal.domain.models.ConsoleLogEvent;
import com.shakebugs.shake.internal.domain.models.LogEvent;
import com.shakebugs.shake.internal.domain.models.NotificationEventResource;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import com.shakebugs.shake.internal.x5;
import com.shakebugs.shake.internal.z4;
import dk.C3001A;
import dk.C3013i;
import dk.C3015k;
import e0.C3149y0;
import e0.t1;
import e0.u1;
import f0.C3242j;
import f0.C3245m;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import mk.InterfaceC4331e;
import t0.AbstractC4836q;
import uk.C5000t;
import uk.Q;
import wk.InterfaceC5126e;
import z0.C5365c;
import zk.C5435f;

/* renamed from: M0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0585d extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9978c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9980e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0585d(int i10, Object obj, Object obj2) {
        super(0);
        this.f9978c = i10;
        this.f9979d = obj;
        this.f9980e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v58, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        boolean dispatchKeyEvent;
        C1117q c1117q;
        LayoutNode layoutNode;
        int collectionSizeOrDefault2;
        Rj.B A9;
        C5365c c5365c;
        int collectionSizeOrDefault3;
        int i10 = this.f9978c;
        int i11 = 5;
        int i12 = 0;
        Object[] objArr = 0;
        Object obj = this.f9979d;
        Object obj2 = this.f9980e;
        switch (i10) {
            case 0:
                ((C0586e) obj).d((AbstractC4836q) obj2);
                return Unit.INSTANCE;
            case 1:
                B9.g gVar = ((Mk.C) obj).f10353a;
                return ((Mk.i) gVar.f1728b).f10376e.q((Q) obj2, (InterfaceC5126e) gVar.f1729c);
            case 2:
                Ok.j jVar = (Ok.j) obj;
                return CollectionsKt.G0(((Mk.i) jVar.f11509l.f1728b).f10376e.j(jVar.f11517w, (C5000t) obj2));
            case 3:
                Tk.c type = (Tk.c) ((Qk.D) obj2).f12978c.invoke();
                ((Rk.f) obj).getClass();
                Intrinsics.d(type, "type");
                return (AbstractC0744z) type;
            case 4:
                List list = (List) ((Rk.i) obj).f14600e.getValue();
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                List list2 = list;
                Rk.f fVar = (Rk.f) obj2;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e0) it.next()).D(fVar));
                }
                return arrayList;
            case 5:
                X x10 = (X) obj;
                S0.O o3 = x10.f14720f;
                o3.f14684h = 0;
                j0.e A10 = o3.f14677a.A();
                Object[] objArr2 = A10.f49735a;
                int i13 = A10.f49737c;
                for (int i14 = 0; i14 < i13; i14++) {
                    X x11 = ((LayoutNode) objArr2[i14]).f20939F.f14691q;
                    Intrinsics.checkNotNull(x11);
                    x11.f14722h = x11.f14723i;
                    x11.f14723i = Integer.MAX_VALUE;
                    if (x11.f14724j == S0.I.f14658b) {
                        x11.f14724j = S0.I.f14659c;
                    }
                }
                x10.N(C0866f.f14789g);
                C0888x c0888x = x10.C().f21002S;
                if (c0888x != null) {
                    boolean z5 = c0888x.f21012k;
                    List<LayoutNode> children$ui_release = o3.f14677a.getChildren$ui_release();
                    int size = children$ui_release.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        T N02 = children$ui_release.get(i15).getOuterCoordinator$ui_release().N0();
                        if (N02 != null) {
                            N02.f21012k = z5;
                        }
                    }
                }
                ((T) obj2).v0().b();
                if (x10.C().f21002S != null) {
                    List<LayoutNode> children$ui_release2 = o3.f14677a.getChildren$ui_release();
                    int size2 = children$ui_release2.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        T N03 = children$ui_release2.get(i16).getOuterCoordinator$ui_release().N0();
                        if (N03 != null) {
                            N03.f21012k = false;
                        }
                    }
                }
                j0.e A11 = o3.f14677a.A();
                Object[] objArr3 = A11.f49735a;
                int i17 = A11.f49737c;
                while (i12 < i17) {
                    X x12 = ((LayoutNode) objArr3[i12]).f20939F.f14691q;
                    Intrinsics.checkNotNull(x12);
                    int i18 = x12.f14722h;
                    int i19 = x12.f14723i;
                    if (i18 != i19 && i19 == Integer.MAX_VALUE) {
                        x12.h0(true);
                    }
                    i12++;
                }
                x10.N(C0866f.f14790h);
                return Unit.INSTANCE;
            case 6:
                dispatchKeyEvent = super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj2);
                return Boolean.valueOf(dispatchKeyEvent);
            case 7:
                T0.E e10 = (T0.E) obj2;
                Q0 q02 = (Q0) obj;
                C1109i c1109i = q02.f15309e;
                C1109i c1109i2 = q02.f15310f;
                Float f6 = q02.f15307c;
                Float f10 = q02.f15308d;
                float floatValue = (c1109i == null || f6 == null) ? 0.0f : ((Number) c1109i.f19628a.invoke()).floatValue() - f6.floatValue();
                float floatValue2 = (c1109i2 == null || f10 == null) ? 0.0f : ((Number) c1109i2.f19628a.invoke()).floatValue() - f10.floatValue();
                if (floatValue != BitmapDescriptorFactory.HUE_RED || floatValue2 != BitmapDescriptorFactory.HUE_RED) {
                    int C9 = e10.C(q02.f15305a);
                    C1118r c1118r = (C1118r) e10.u().b(e10.n);
                    if (c1118r != null) {
                        try {
                            S1.f fVar2 = e10.f15236p;
                            if (fVar2 != null) {
                                fVar2.f14924a.setBoundsInScreen(e10.l(c1118r));
                                Unit unit = Unit.INSTANCE;
                            }
                        } catch (IllegalStateException unused) {
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                    C1118r c1118r2 = (C1118r) e10.u().b(e10.f15235o);
                    if (c1118r2 != null) {
                        try {
                            S1.f fVar3 = e10.f15237q;
                            if (fVar3 != null) {
                                fVar3.f14924a.setBoundsInScreen(e10.l(c1118r2));
                                Unit unit3 = Unit.INSTANCE;
                            }
                        } catch (IllegalStateException unused2) {
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                    e10.f15226d.invalidate();
                    C1118r c1118r3 = (C1118r) e10.u().b(C9);
                    if (c1118r3 != null && (c1117q = c1118r3.f19673a) != null && (layoutNode = c1117q.f19668c) != null) {
                        if (c1109i != null) {
                            e10.f15239s.h(C9, c1109i);
                        }
                        if (c1109i2 != null) {
                            e10.f15240t.h(C9, c1109i2);
                        }
                        e10.y(layoutNode);
                    }
                }
                if (c1109i != null) {
                    q02.f15307c = (Float) c1109i.f19628a.invoke();
                }
                if (c1109i2 != null) {
                    q02.f15308d = (Float) c1109i2.f19628a.invoke();
                }
                return Unit.INSTANCE;
            case 8:
                ((AbstractC0891a) obj).removeOnAttachStateChangeListener((Y0) obj2);
                return Unit.INSTANCE;
            case 9:
                ((androidx.lifecycle.r) obj).c((b1) obj2);
                return Unit.INSTANCE;
            case 10:
                Uj.H h6 = (Uj.H) obj;
                Uj.F f11 = h6.f16253f;
                String name = (String) obj2;
                String signature = h6.f16254g;
                f11.getClass();
                Intrinsics.d(name, "name");
                Intrinsics.d(signature, "signature");
                Collection G02 = Intrinsics.areEqual(name, "<init>") ? CollectionsKt.G0(f11.k()) : f11.l(C5435f.e(name));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : G02) {
                    if (Intrinsics.areEqual(y0.c((InterfaceC1201t) obj3).k(), signature)) {
                        arrayList2.add(obj3);
                    }
                }
                if (arrayList2.size() == 1) {
                    return (InterfaceC1201t) CollectionsKt.r0(arrayList2);
                }
                String T7 = CollectionsKt.T(G02, "\n", null, null, C0949f.f16311f, 30);
                StringBuilder p10 = j0.f.p("Function '", name, "' (JVM signature: ", signature, ") not resolved in ");
                p10.append(f11);
                p10.append(':');
                p10.append(T7.length() == 0 ? " no members found" : "\n".concat(T7));
                throw new r0(p10.toString());
            case 11:
                n0 n0Var = (n0) obj;
                List t9 = n0Var.f16355a.t();
                if (t9.isEmpty()) {
                    return CollectionsKt.emptyList();
                }
                Lazy a2 = LazyKt.a(kotlin.j.f50883a, new m0(n0Var, i12));
                List list3 = t9;
                Function0 function0 = (Function0) obj2;
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
                for (Object obj4 : list3) {
                    int i20 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    U u = (U) obj4;
                    if (u.c()) {
                        A9 = Rj.B.f14555c;
                    } else {
                        AbstractC0744z b7 = u.b();
                        Intrinsics.c(b7, "typeProjection.type");
                        n0 n0Var2 = new n0(b7, function0 == null ? null : new Mk.o(n0Var, i12, a2));
                        int d7 = AbstractC3328c.d(u.a());
                        if (d7 == 0) {
                            Rj.B b8 = Rj.B.f14555c;
                            A9 = AbstractC2083t.A(n0Var2);
                        } else if (d7 == 1) {
                            A9 = new Rj.B(Rj.C.f14559b, n0Var2);
                        } else {
                            if (d7 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            A9 = new Rj.B(Rj.C.f14560c, n0Var2);
                        }
                    }
                    arrayList3.add(A9);
                    i12 = i20;
                }
                return arrayList3;
            case 12:
                ((C0985o) obj).d((C0983m) obj2);
                return Unit.INSTANCE;
            case 13:
                StringBuilder sb2 = new StringBuilder();
                sb2.append('@');
                sb2.append(((Class) obj).getCanonicalName());
                CollectionsKt.S(((Map) obj2).entrySet(), sb2, ", ", "(", ")", Vj.c.f17070c, 48);
                String sb3 = sb2.toString();
                Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
                return sb3;
            case 14:
                ((W3.o) obj).e((C0983m) obj2, false);
                return Unit.INSTANCE;
            case 15:
                Function0 function02 = (Function0) obj;
                if (function02 != null && (c5365c = (C5365c) function02.invoke()) != null) {
                    return c5365c;
                }
                NodeCoordinator nodeCoordinator = (NodeCoordinator) obj2;
                if (!nodeCoordinator.P0().n) {
                    nodeCoordinator = null;
                }
                if (nodeCoordinator != null) {
                    return q1.o.b(0L, q1.s.k(nodeCoordinator.f12599c));
                }
                return null;
            case 16:
                Zj.g gVar2 = (Zj.g) obj;
                Function1 function1 = gVar2.f19356b;
                C3001A c3001a = gVar2.f19355a;
                Pk.l lVar = (Pk.l) obj2;
                C3015k c3015k = new C3015k((InterfaceC1191j) function1.invoke(c3001a), Zj.g.f19353g, 4, 2, kotlin.collections.o.h(c3001a.f42745d.e()), lVar);
                c3015k.t(new Zj.a(lVar, c3015k), kotlin.collections.u.f50854a, null);
                return c3015k;
            case 17:
                Zj.i iVar = (Zj.i) obj;
                C3001A builtInsModule = iVar.k();
                Intrinsics.c(builtInsModule, "builtInsModule");
                return new Zj.o(builtInsModule, (Pk.l) obj2, new o0(i11, iVar));
            case 18:
                Zj.o oVar = (Zj.o) obj;
                C3001A c3001a2 = oVar.g().f19358a;
                Zj.g.f19350d.getClass();
                return AbstractC1204w.f(c3001a2, Zj.g.f19354h, new V0((Pk.l) obj2, oVar.g().f19358a)).m();
            case 19:
                nk.j jVar2 = (nk.j) obj;
                Km.f fVar4 = jVar2.f53242j;
                C4327a c4327a = (C4327a) fVar4.f9360b;
                Km.f fVar5 = new Km.f(new C4327a(c4327a.f52081a, c4327a.f52082b, c4327a.f52083c, c4327a.f52084d, c4327a.f52085e, c4327a.f52086f, c4327a.f52088h, c4327a.f52089i, c4327a.f52090j, c4327a.f52091k, c4327a.f52092l, c4327a.m, c4327a.n, c4327a.f52093o, c4327a.f52094p, c4327a.f52095q, c4327a.f52096r, c4327a.f52097s, c4327a.f52098t, c4327a.u, c4327a.f52099v, c4327a.f52100w), (InterfaceC4331e) fVar4.f9361c, (Lazy) fVar4.f9362d);
                InterfaceC1191j containingDeclaration = jVar2.j();
                Intrinsics.c(containingDeclaration, "containingDeclaration");
                return new nk.j(fVar5, containingDeclaration, jVar2.f53240h, (InterfaceC1186e) obj2);
            case 20:
                ((C2752j) obj).b((SystemEvent) obj2);
                return Unit.INSTANCE;
            case 21:
                ((C2752j) obj).b((LogEvent) obj2);
                return Unit.INSTANCE;
            case 22:
                ((C2752j) obj).b((ConsoleLogEvent) obj2);
                return Unit.INSTANCE;
            case 23:
                ((C2752j) obj).b((ActivityEvent) obj2);
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                ((C2752j) obj).b((TouchEvent) obj2);
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                ((C2752j) obj).b((NotificationEventResource) obj2);
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                ((z4) obj).a((x5) obj2);
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                dk.O o10 = (dk.O) obj;
                Pk.o oVar2 = o10.f42805D;
                Ok.t tVar = o10.f42806E;
                C3013i c3013i = (C3013i) obj2;
                InterfaceC1536h annotations = c3013i.getAnnotations();
                C3013i c3013i2 = (C3013i) obj2;
                int l10 = c3013i2.l();
                AbstractC3533l.z(l10, "underlyingConstructorDescriptor.kind");
                Ok.t tVar2 = o10.f42806E;
                InterfaceC1170N b10 = tVar2.b();
                Intrinsics.c(b10, "typeAliasDescriptor.source");
                dk.O o11 = new dk.O(oVar2, tVar, c3013i, o10, annotations, l10, b10);
                dk.O.f42804G.getClass();
                a0 d8 = tVar2.d3() == null ? null : a0.d(tVar2.e3());
                if (d8 == null) {
                    return null;
                }
                dk.u uVar = c3013i2.f42891j;
                dk.u c2 = uVar != null ? uVar.c(d8) : null;
                List U12 = c3013i2.U1();
                Intrinsics.c(U12, "underlyingConstructorDes…contextReceiverParameters");
                List list4 = U12;
                collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault3);
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((dk.u) it2.next()).c(d8));
                }
                List o12 = tVar2.o();
                List o02 = o10.o0();
                AbstractC0744z abstractC0744z = o10.f42888g;
                Intrinsics.checkNotNull(abstractC0744z);
                o11.i3(null, c2, arrayList4, o12, o02, abstractC0744z, 1, tVar2.f11552e);
                return o11;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                t1 t1Var = (t1) obj;
                if (((Boolean) t1Var.f43756b.f44361d.invoke(u1.f43766c)).booleanValue()) {
                    dl.J.x((dl.G) obj2, null, null, new C3149y0(t1Var, objArr == true ? 1 : 0, i11), 3);
                }
                return Boolean.TRUE;
            default:
                C3245m c3245m = (C3245m) obj;
                C3242j c3242j = c3245m.n;
                float c4 = c3245m.d().c(obj2);
                if (!Float.isNaN(c4)) {
                    C3245m c3245m2 = c3242j.f44352a;
                    c3245m2.f44367j.g(c4);
                    c3245m2.f44368k.g(BitmapDescriptorFactory.HUE_RED);
                    c3245m.i(null);
                }
                c3245m.h(obj2);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0585d(C0985o c0985o, C0983m c0983m, boolean z5) {
        super(0);
        this.f9978c = 12;
        this.f9979d = c0985o;
        this.f9980e = c0983m;
    }
}
