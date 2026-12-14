package J9;

import A.M;
import B5.b0;
import I.AbstractC0467j;
import I.C0475s;
import I.C0476t;
import Rj.InterfaceC0851g;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.AbstractC0990u;
import am.C1213b;
import androidx.compose.foundation.layout.FillElement;
import ba.C1509b;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.ui.model.CountryPickerType;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d9.C2876h;
import dl.G;
import e0.t1;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.O0;
import h0.W;
import h9.AbstractC3557a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class q implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8367a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8368b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8369c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8372f;

    public /* synthetic */ q(T9.d dVar, Country country, CountryPickerType countryPickerType, Function1 function1, InterfaceC3475b0 interfaceC3475b0) {
        this.f8367a = 1;
        this.f8369c = dVar;
        this.f8370d = country;
        this.f8371e = countryPickerType;
        this.f8368b = function1;
        this.f8372f = interfaceC3475b0;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f8367a) {
            case 0:
                u uVar = (u) this.f8369c;
                F9.d dVar = (F9.d) this.f8370d;
                Function0 function0 = (Function0) this.f8371e;
                W9.p pVar = (W9.p) this.f8372f;
                Function1 function1 = (Function1) this.f8368b;
                M AnimatedVisibility = (M) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                ((Integer) obj3).getClass();
                Intrinsics.d(AnimatedVisibility, "$this$AnimatedVisibility");
                FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
                C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, interfaceC3500o, 0);
                C3507s c3507s = (C3507s) interfaceC3500o;
                int hashCode = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l10 = c3507s.l();
                InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o, fillElement);
                C0876k c0876k = InterfaceC0877l.f14859d0;
                c0876k.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C0872i d7 = q1.q.d(c0876k, interfaceC3500o, a2, interfaceC3500o, l10);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                    q1.s.b(hashCode, interfaceC3500o, hashCode, d7);
                }
                C3474b.q(interfaceC3500o, c2, C0876k.f14847d);
                im.c.c(uVar, dVar, function0, null, null, interfaceC3500o, 0, 24);
                InterfaceC4837r i10 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, 16, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
                boolean f6 = c3507s.f(function1);
                Object K5 = c3507s.K();
                W w6 = C3498n.f45850a;
                if (f6 || K5 == w6) {
                    K5 = new s(0, function1);
                    c3507s.g0(K5);
                }
                Function0 function02 = (Function0) K5;
                boolean f10 = c3507s.f(function1);
                Object K9 = c3507s.K();
                if (f10 || K9 == w6) {
                    K9 = new s(1, function1);
                    c3507s.g0(K9);
                }
                D9.f.a(i10, pVar, function02, (Function0) K9, null, interfaceC3500o, 6, 16);
                c3507s.p(true);
                break;
            case 1:
                T9.d dVar2 = (T9.d) this.f8369c;
                Country country = (Country) this.f8370d;
                CountryPickerType countryPickerType = (CountryPickerType) this.f8371e;
                Function1 function12 = (Function1) this.f8368b;
                O0 o02 = (O0) this.f8372f;
                Function0 dismissBottomSheet = (Function0) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(dismissBottomSheet, "dismissBottomSheet");
                if ((intValue & 6) == 0) {
                    intValue |= ((C3507s) interfaceC3500o2).h(dismissBottomSheet) ? 4 : 2;
                }
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue & 1, (intValue & 19) != 18)) {
                    List list = (List) o02.getValue();
                    W9.d dVar3 = dVar2.f15715B;
                    boolean h6 = c3507s2.h(dVar2) | c3507s2.d(countryPickerType.ordinal());
                    Object K10 = c3507s2.K();
                    W w10 = C3498n.f45850a;
                    if (h6 || K10 == w10) {
                        K10 = new B.M(28, dVar2, countryPickerType);
                        c3507s2.g0(K10);
                    }
                    Function1 function13 = (Function1) K10;
                    int i11 = intValue & 14;
                    boolean f11 = c3507s2.f(function12) | (i11 == 4);
                    Object K11 = c3507s2.K();
                    if (f11 || K11 == w10) {
                        K11 = new T9.b(function12, dismissBottomSheet, 0);
                        c3507s2.g0(K11);
                    }
                    Function1 function14 = (Function1) K11;
                    boolean z5 = i11 == 4;
                    Object K12 = c3507s2.K();
                    if (z5 || K12 == w10) {
                        K12 = new b0(5, dismissBottomSheet);
                        c3507s2.g0(K12);
                    }
                    Ol.l.a(country, list, function13, function14, (Function0) K12, countryPickerType, dVar3, c3507s2, FontFamily.$stable << 18);
                } else {
                    c3507s2.Q();
                }
                break;
            case 2:
                C4557b c4557b = (C4557b) this.f8369c;
                G g8 = (G) this.f8370d;
                t1 t1Var = (t1) this.f8372f;
                AbstractC0990u abstractC0990u = (AbstractC0990u) this.f8368b;
                Function0 function03 = (Function0) this.f8371e;
                C0476t ModalBottomSheet = (C0476t) obj;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(ModalBottomSheet, "$this$ModalBottomSheet");
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    boolean h10 = c3507s3.h(g8) | c3507s3.f(t1Var) | c3507s3.h(abstractC0990u) | c3507s3.f(function03);
                    Object K13 = c3507s3.K();
                    if (h10 || K13 == C3498n.f45850a) {
                        K13 = new C1509b(g8, t1Var, abstractC0990u, function03);
                        c3507s3.g0(K13);
                    }
                    c4557b.invoke((InterfaceC0851g) K13, c3507s3, 0);
                } else {
                    c3507s3.Q();
                }
                break;
            default:
                c9.c cVar = (c9.c) this.f8369c;
                C1213b c1213b = (C1213b) this.f8370d;
                C2876h c2876h = (C2876h) this.f8371e;
                am.y yVar = (am.y) this.f8372f;
                am.y yVar2 = (am.y) this.f8368b;
                K.d item = (K.d) obj;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                Intrinsics.d(item, "$this$item");
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                if (c3507s4.N(intValue3 & 1, (intValue3 & 17) != 16)) {
                    AbstractC3557a.a(null, cVar, c1213b, c2876h.a(yVar, c3507s4, 0), c2876h.a(yVar2, c3507s4, 0), c3507s4, 0);
                } else {
                    c3507s4.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        this.f8367a = i10;
        this.f8369c = obj;
        this.f8370d = obj2;
        this.f8371e = obj3;
        this.f8372f = obj4;
        this.f8368b = obj5;
    }

    public /* synthetic */ q(C4557b c4557b, G g8, t1 t1Var, AbstractC0990u abstractC0990u, Function0 function0) {
        this.f8367a = 2;
        this.f8369c = c4557b;
        this.f8370d = g8;
        this.f8372f = t1Var;
        this.f8368b = abstractC0990u;
        this.f8371e = function0;
    }
}
