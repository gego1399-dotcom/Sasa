package H9;

import A0.Q;
import A0.T;
import G.j;
import I.c0;
import Kj.n;
import O.f;
import O.g;
import P.AbstractC0668l;
import P.Y;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.M;
import e0.N0;
import e0.y1;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import i1.C3643F;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.h;
import t0.InterfaceC4837r;
import y0.q;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6211a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f6212b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f6213c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f6215e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6216f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f6217g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function2 f6218h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f6219i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f6220j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ M f6221k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f6222l;
    public final /* synthetic */ Object m;

    public /* synthetic */ c(String str, Function2 function2, Function1 function1, int i10, boolean z5, List list, boolean z6, y1 y1Var, M m, Q q5, List list2, InterfaceC4837r interfaceC4837r, int i11) {
        this.f6216f = str;
        this.f6218h = function2;
        this.f6217g = function1;
        this.f6214d = i10;
        this.f6220j = z5;
        this.f6213c = list;
        this.f6222l = z6;
        this.f6215e = y1Var;
        this.f6221k = m;
        this.m = q5;
        this.f6219i = list2;
        this.f6212b = interfaceC4837r;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        T t9;
        switch (this.f6211a) {
            case 0:
                ((Integer) obj2).getClass();
                android.support.v4.media.session.a.b(this.f6216f, this.f6218h, this.f6217g, this.f6214d, this.f6220j, this.f6213c, this.f6222l, this.f6215e, this.f6221k, (Q) this.m, this.f6219i, this.f6212b, (InterfaceC3500o) obj, C3474b.t(7));
                break;
            default:
                final G.j jVar = (G.j) this.m;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    float f6 = 48;
                    InterfaceC4837r l10 = androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.c.b(this.f6212b, f6), 12, f6);
                    if (1.0f <= 0.0d) {
                        J.a.a("invalid weight; must be greater than zero");
                    }
                    InterfaceC4837r d7 = l10.d(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false));
                    List list = this.f6213c;
                    int i10 = this.f6214d;
                    InterfaceC4837r a2 = androidx.compose.ui.focus.a.a(d7, (q) list.get(i10));
                    Y y6 = new Y(3, 0, 123);
                    final y1 y1Var = this.f6215e;
                    final boolean z5 = this.f6222l;
                    T t10 = new T(z5 ? y1Var.f43837j : y1Var.f43836i);
                    Function1 function1 = this.f6217g;
                    boolean f10 = c3507s.f(function1) | c3507s.h(list);
                    Function2 function2 = this.f6218h;
                    boolean f11 = f10 | c3507s.f(function2) | c3507s.d(i10);
                    List list2 = this.f6219i;
                    boolean h6 = f11 | c3507s.h(list2);
                    Object K5 = c3507s.K();
                    if (h6 || K5 == C3498n.f45850a) {
                        t9 = t10;
                        d dVar = new d(function1, list, function2, i10, list2, 1);
                        c3507s.g0(dVar);
                        K5 = dVar;
                    } else {
                        t9 = t10;
                    }
                    Function1 function12 = (Function1) K5;
                    final String str = this.f6216f;
                    final boolean z6 = this.f6220j;
                    AbstractC0668l.a(str, function12, a2, z6, this.f6221k, y6, null, true, 0, 0, null, null, null, t9, p0.h.d(-57079678, new n() { // from class: i9.b
                        @Override // Kj.n
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            Function2 innerTextField = (Function2) obj3;
                            InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj4;
                            int intValue2 = ((Integer) obj5).intValue();
                            Intrinsics.d(innerTextField, "innerTextField");
                            if ((intValue2 & 6) == 0) {
                                intValue2 |= ((C3507s) interfaceC3500o2).h(innerTextField) ? 4 : 2;
                            }
                            C3507s c3507s2 = (C3507s) interfaceC3500o2;
                            if (c3507s2.N(intValue2 & 1, (intValue2 & 19) != 18)) {
                                N0 n02 = N0.f43364a;
                                float f12 = 0;
                                c0 c0Var = new c0(f12, f12, f12, f12);
                                final boolean z10 = z6;
                                final boolean z11 = z5;
                                final j jVar2 = jVar;
                                final y1 y1Var2 = y1Var;
                                n02.b(str, innerTextField, z10, true, C3643F.f46578a, jVar2, z11, null, null, null, null, y1Var2, c0Var, h.d(977868309, new Function2() { // from class: i9.c
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj6, Object obj7) {
                                        InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj6;
                                        int intValue3 = ((Integer) obj7).intValue();
                                        C3507s c3507s3 = (C3507s) interfaceC3500o3;
                                        if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                                            N0 n03 = N0.f43364a;
                                            f fVar = g.f11000a;
                                            O.e eVar = new O.e(8);
                                            n03.a(z10, z11, jVar2, null, y1Var2, new f(eVar, eVar, eVar, eVar), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, c3507s3, 100663680, 200);
                                        } else {
                                            c3507s3.Q();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, c3507s2), c3507s2, ((intValue2 << 3) & 112) | 918776832, 14355894, 0);
                            } else {
                                c3507s2.Q();
                            }
                            return Unit.INSTANCE;
                        }
                    }, c3507s), c3507s, 102236160, 16016);
                } else {
                    c3507s.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ c(InterfaceC4837r interfaceC4837r, List list, int i10, y1 y1Var, String str, Function1 function1, Function2 function2, List list2, boolean z5, M m, boolean z6, G.j jVar) {
        this.f6212b = interfaceC4837r;
        this.f6213c = list;
        this.f6214d = i10;
        this.f6215e = y1Var;
        this.f6216f = str;
        this.f6217g = function1;
        this.f6218h = function2;
        this.f6219i = list2;
        this.f6220j = z5;
        this.f6221k = m;
        this.f6222l = z6;
        this.m = jVar;
    }
}
