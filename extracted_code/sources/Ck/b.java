package Ck;

import A.AbstractC0032a;
import A.InterfaceC0049s;
import A0.InterfaceC0074s;
import I.AbstractC0467j;
import I.C0463f;
import I.b0;
import I.g0;
import I.i0;
import I.k0;
import Q0.B;
import S0.C0872i;
import S0.C0873i0;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import S0.N;
import T0.R0;
import V3.C0983m;
import V3.E;
import a1.AbstractC1115o;
import a1.C1117q;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.M;
import e0.AbstractC3144w;
import e0.E1;
import f0.C3242j;
import f0.C3245m;
import h0.AbstractC3508t;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import h0.w0;
import i0.C3627b;
import i0.C3634i;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.t;
import p0.C4557b;
import q0.InterfaceC4620c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4828i;
import t0.C4834o;
import t0.InterfaceC4837r;
import u1.C4896b;
import u1.C4898d;
import u1.C4900f;
import u1.r;

/* loaded from: classes4.dex */
public final class b extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2766c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        super(2);
        this.f2766c = i10;
        this.f2767d = obj;
        this.f2768e = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2766c) {
            case 0:
                break;
            case 1:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    Boolean bool = (Boolean) ((H0) ((B) this.f2767d).f12538g).getValue();
                    boolean booleanValue = bool.booleanValue();
                    Function2 function2 = (Function2) this.f2768e;
                    c3507s.Y(bool);
                    boolean g8 = c3507s.g(booleanValue);
                    if (booleanValue) {
                        function2.invoke(c3507s, 0);
                    } else {
                        if (c3507s.f45939l != 0) {
                            AbstractC3508t.c("No nodes can be emitted before calling dactivateToEndGroup");
                        }
                        if (!c3507s.f45925S) {
                            if (g8) {
                                w0 w0Var = c3507s.f45913G;
                                int i10 = w0Var.f45972g;
                                int i11 = w0Var.f45973h;
                                C3627b c3627b = c3507s.f45919M;
                                c3627b.getClass();
                                c3627b.d(false);
                                c3627b.f46530b.f46528a.V(C3634i.f46548d);
                                AbstractC3508t.a(i10, i11, c3507s.f45944s);
                                c3507s.f45913G.t();
                            } else {
                                c3507s.P();
                            }
                        }
                    }
                    if (c3507s.f45949y && c3507s.f45913G.f45974i == c3507s.f45950z) {
                        c3507s.f45950z = -1;
                        c3507s.f45949y = false;
                    }
                    c3507s.p(false);
                } else {
                    c3507s.Q();
                }
                break;
            case 2:
                InterfaceC0074s interfaceC0074s = (InterfaceC0074s) obj;
                D0.c cVar = (D0.c) obj2;
                NodeCoordinator nodeCoordinator = (NodeCoordinator) this.f2767d;
                LayoutNode layoutNode = nodeCoordinator.f20990p;
                if (layoutNode.K()) {
                    nodeCoordinator.f20985F = interfaceC0074s;
                    nodeCoordinator.f20984E = cVar;
                    N.a(layoutNode).getSnapshotObserver().a(nodeCoordinator, NodeCoordinator.f20974L, (C0873i0) this.f2768e);
                    nodeCoordinator.f20988I = false;
                } else {
                    nodeCoordinator.f20988I = true;
                }
                break;
            case 3:
                ((Number) obj2).intValue();
                AndroidCompositionLocals_androidKt.a((AndroidComposeView) this.f2767d, (Function2) this.f2768e, (InterfaceC3500o) obj, C3474b.t(1));
                break;
            case 4:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.z()) {
                        c3507s2.Q();
                        break;
                    }
                }
                ((W3.n) this.f2767d).f17496k.invoke((C0983m) this.f2768e, interfaceC3500o2, 0);
            case 5:
                ((Number) obj2).intValue();
                K0.c.d((List) this.f2767d, (Collection) this.f2768e, (InterfaceC3500o) obj, C3474b.t(1));
                break;
            case 6:
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s3 = (C3507s) interfaceC3500o3;
                    if (c3507s3.z()) {
                        c3507s3.Q();
                        break;
                    }
                }
                Mj.a.j((InterfaceC4620c) this.f2767d, (C4557b) this.f2768e, interfaceC3500o3, 0);
            case 7:
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj;
                int intValue2 = ((Number) obj2).intValue();
                C0983m c0983m = (C0983m) this.f2767d;
                if ((intValue2 & 3) == 2) {
                    C3507s c3507s4 = (C3507s) interfaceC3500o4;
                    if (c3507s4.z()) {
                        c3507s4.Q();
                        break;
                    }
                }
                E e10 = c0983m.f16670b;
                Intrinsics.b(e10, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                ((W3.h) e10).f17478j.invoke((InterfaceC0049s) this.f2768e, c0983m, interfaceC3500o4, 0);
            case 8:
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s5 = (C3507s) interfaceC3500o5;
                    if (c3507s5.z()) {
                        c3507s5.Q();
                        break;
                    }
                }
                InterfaceC4837r d7 = androidx.compose.foundation.layout.b.d(androidx.compose.foundation.layout.c.a(C4834o.f54997a, AbstractC3144w.f43782b, AbstractC3144w.f43783c), (b0) this.f2767d);
                C0463f c0463f = AbstractC0467j.f6829e;
                C4828i c4828i = C4822c.f54981k;
                C4557b c4557b = (C4557b) this.f2768e;
                i0 a2 = g0.a(c0463f, c4828i, interfaceC3500o5, 54);
                int l10 = C3474b.l(interfaceC3500o5);
                C3507s c3507s6 = (C3507s) interfaceC3500o5;
                InterfaceC3489i0 l11 = c3507s6.l();
                InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o5, d7);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s6.Z();
                if (c3507s6.f45925S) {
                    c3507s6.k(c0874j);
                } else {
                    c3507s6.j0();
                }
                C3474b.q(interfaceC3500o5, a2, C0876k.f14849f);
                C3474b.q(interfaceC3500o5, l11, C0876k.f14848e);
                C0872i c0872i = C0876k.f14850g;
                if (c3507s6.f45925S || !Intrinsics.areEqual(c3507s6.K(), Integer.valueOf(l10))) {
                    AbstractC0032a.k(l10, c3507s6, l10, c0872i);
                }
                C3474b.q(interfaceC3500o5, c2, C0876k.f14847d);
                c4557b.invoke(k0.f6833a, interfaceC3500o5, 6);
                c3507s6.p(true);
                break;
            case 9:
                ((Number) obj2).intValue();
                E1.a((M) this.f2767d, (C4557b) this.f2768e, (InterfaceC3500o) obj, C3474b.t(49));
                break;
            case 10:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                C3245m c3245m = ((C3242j) this.f2767d).f44352a;
                c3245m.f44367j.g(floatValue);
                c3245m.f44368k.g(floatValue2);
                ((t) this.f2768e).f50899a = floatValue;
                break;
            case 11:
                InterfaceC3500o interfaceC3500o6 = (InterfaceC3500o) obj;
                int intValue3 = ((Number) obj2).intValue();
                r rVar = (r) this.f2767d;
                C3507s c3507s7 = (C3507s) interfaceC3500o6;
                if (c3507s7.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    Object K5 = c3507s7.K();
                    W w6 = C3498n.f45850a;
                    if (K5 == w6) {
                        K5 = C4896b.f55307g;
                        c3507s7.g0(K5);
                    }
                    InterfaceC4837r a10 = AbstractC1115o.a(C4834o.f54997a, false, (Function1) K5);
                    boolean h6 = c3507s7.h(rVar);
                    Object K9 = c3507s7.K();
                    if (h6 || K9 == w6) {
                        K9 = new C4900f(rVar, 1);
                        c3507s7.g0(K9);
                    }
                    InterfaceC4837r c4 = pj.c.c(androidx.compose.ui.layout.a.e(a10, (Function1) K9), rVar.getCanCalculatePosition() ? 1.0f : BitmapDescriptorFactory.HUE_RED);
                    Function2 function22 = (Function2) ((InterfaceC3475b0) this.f2768e).getValue();
                    Object K10 = c3507s7.K();
                    if (K10 == w6) {
                        K10 = C4898d.f55316c;
                        c3507s7.g0(K10);
                    }
                    Q0.M m = (Q0.M) K10;
                    int hashCode = Long.hashCode(c3507s7.f45926T);
                    InterfaceC3489i0 l12 = c3507s7.l();
                    InterfaceC4837r c10 = AbstractC4820a.c(c3507s7, c4);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j2 = C0876k.f14845b;
                    c3507s7.Z();
                    if (c3507s7.f45925S) {
                        c3507s7.k(c0874j2);
                    } else {
                        c3507s7.j0();
                    }
                    C3474b.q(c3507s7, m, C0876k.f14849f);
                    C3474b.q(c3507s7, l12, C0876k.f14848e);
                    C0872i c0872i2 = C0876k.f14850g;
                    if (c3507s7.f45925S || !Intrinsics.areEqual(c3507s7.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s7, hashCode, c0872i2);
                    }
                    C3474b.q(c3507s7, c10, C0876k.f14847d);
                    function22.invoke(c3507s7, 0);
                    c3507s7.p(true);
                } else {
                    c3507s7.Q();
                }
                break;
            default:
                int intValue4 = ((Number) obj).intValue();
                C1117q c1117q = (C1117q) obj2;
                v0.c cVar2 = (v0.c) this.f2768e;
                if (!((R0) this.f2767d).f15312b.b(c1117q.f19672g)) {
                    cVar2.j(intValue4, c1117q);
                    cVar2.f56562h.n(Unit.INSTANCE);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Object obj2, int i10, int i11) {
        super(2);
        this.f2766c = i11;
        this.f2767d = obj;
        this.f2768e = obj2;
    }
}
