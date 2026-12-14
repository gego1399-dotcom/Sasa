package J9;

import A.AbstractC0032a;
import A0.C0070n;
import A0.C0076u;
import G0.C0397f;
import I.AbstractC0467j;
import I.C0476t;
import I.c0;
import I.g0;
import I.i0;
import I.j0;
import Rj.J;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.C0983m;
import V3.L;
import a1.AbstractC1115o;
import aa.C1137c;
import am.C1213b;
import com.checkout.address.model.State;
import com.checkout.address.model.StatePickerViewState;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.utils.extensions.Utils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import d1.M;
import d9.AbstractC2870b;
import e0.AbstractC3101e;
import e0.AbstractC3105f0;
import e0.AbstractC3106f1;
import e0.AbstractC3111h0;
import e0.C3114i0;
import f7.C3280a;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h7.C3553a;
import j6.C3927b;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ll.C4176e;
import ll.InterfaceC4177f;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class o implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8351a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8352b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8353c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8354d;

    public /* synthetic */ o(C3280a c3280a, C3553a c3553a, L l10) {
        this.f8351a = 4;
        this.f8353c = c3280a;
        this.f8354d = c3553a;
        this.f8352b = l10;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Pair pair;
        switch (this.f8351a) {
            case 0:
                L l10 = (L) this.f8352b;
                DiComponent diComponent = (DiComponent) this.f8353c;
                q1.t tVar = (q1.t) this.f8354d;
                C0983m it = (C0983m) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                ((Integer) obj3).intValue();
                Intrinsics.d(it, "it");
                F9.c config = diComponent.config();
                J.a(l10, config != null ? config.f5008e : true, diComponent, tVar, interfaceC3500o, 0);
                break;
            case 1:
                W9.p pVar = (W9.p) this.f8352b;
                Function0 function0 = (Function0) this.f8353c;
                InterfaceC4837r interfaceC4837r = (InterfaceC4837r) this.f8354d;
                C0476t DropdownMenu = (C0476t) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(DropdownMenu, "$this$DropdownMenu");
                C3507s c3507s = (C3507s) interfaceC3500o2;
                if (c3507s.N(intValue & 1, (intValue & 17) != 16)) {
                    C3114i0 a2 = AbstractC3111h0.a(c3507s);
                    M m = pVar.f17848a.f19889f;
                    long b7 = m != null ? m.b() : Utils.INSTANCE.m15toComposeColorvNxB06k(DefaultColors.PRIMARY);
                    long j10 = a2.f43617b;
                    long j11 = a2.f43618c;
                    long j12 = a2.f43619d;
                    long j13 = a2.f43620e;
                    long j14 = a2.f43621f;
                    if (b7 == 16) {
                        b7 = a2.f43616a;
                    }
                    float f6 = 16;
                    AbstractC3101e.b(p0.h.d(-617140906, new R9.a(pVar, 0), c3507s), function0, interfaceC4837r, false, new C3114i0(b7, j10, j11, j12, j13, j14), new c0(f6, f6, f6, f6), c3507s, 12582918);
                } else {
                    c3507s.Q();
                }
                break;
            case 2:
                C1213b c1213b = (C1213b) this.f8352b;
                c9.c cVar = (c9.c) this.f8353c;
                String str = (String) this.f8354d;
                j0 Button = (j0) obj;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(Button, "$this$Button");
                C3507s c3507s2 = (C3507s) interfaceC3500o3;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    i0 a10 = g0.a(AbstractC0467j.g(6), C4822c.f54981k, c3507s2, 54);
                    int hashCode = Long.hashCode(c3507s2.f45926T);
                    InterfaceC3489i0 l11 = c3507s2.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, C4834o.f54997a);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s2.Z();
                    if (c3507s2.f45925S) {
                        c3507s2.k(c0874j);
                    } else {
                        c3507s2.j0();
                    }
                    C3474b.q(c3507s2, a10, C0876k.f14849f);
                    C3474b.q(c3507s2, l11, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                    }
                    C3474b.q(c3507s2, c2, C0876k.f14847d);
                    AbstractC3105f0.a(am.h.a(c1213b, c3507s2, 0), null, null, AbstractC2870b.f(cVar), c3507s2, 48, 4);
                    com.bumptech.glide.d.d(null, AbstractC2870b.f(cVar), cVar.f23614b.f23648d, str, 0, null, c3507s2, 0, 49);
                    c3507s2.p(true);
                } else {
                    c3507s2.Q();
                }
                break;
            case 3:
                fl.i iVar = (fl.i) this.f8353c;
                InterfaceC4177f interfaceC4177f = (InterfaceC4177f) this.f8354d;
                Od.w wVar = fl.k.f44830l;
                Object obj4 = this.f8352b;
                if (obj4 != wVar) {
                    Hf.c.r(iVar.f44816b, obj4, ((C4176e) interfaceC4177f).f51549a);
                }
                break;
            case 4:
                break;
            case 5:
                C1137c c1137c = (C1137c) this.f8352b;
                Y9.c cVar2 = (Y9.c) this.f8353c;
                PaymentState paymentState = (PaymentState) this.f8354d;
                j0 Button2 = (j0) obj;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                Intrinsics.d(Button2, "$this$Button");
                C3507s c3507s3 = (C3507s) interfaceC3500o4;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 17) != 16)) {
                    Ol.d.c(c1137c.f19881f, cVar2.f18695b, c3507s3, 0);
                    Pair pair2 = null;
                    if (paymentState != null) {
                        if (Intrinsics.areEqual(paymentState, PaymentState.InProgress.INSTANCE)) {
                            pair = new Pair(Integer.valueOf(R.drawable.cko_ic_spinner), Boolean.TRUE);
                        } else if (Intrinsics.areEqual(paymentState, PaymentState.Completed.INSTANCE)) {
                            pair = new Pair(Integer.valueOf(R.drawable.cko_ic_check), Boolean.FALSE);
                        }
                        pair2 = pair;
                    }
                    if (pair2 == null) {
                        c3507s3.W(1076357265);
                        c3507s3.p(false);
                    } else {
                        c3507s3.W(1076357266);
                        int intValue4 = ((Number) pair2.f50799a).intValue();
                        boolean booleanValue = ((Boolean) pair2.f50800b).booleanValue();
                        M m6 = c1137c.f19881f.f19889f;
                        long b8 = m6 != null ? m6.b() : C0076u.f322d;
                        if (booleanValue) {
                            c3507s3.W(-1291270160);
                            Hf.c.c(intValue4, b8, c3507s3, 0);
                            c3507s3.p(false);
                        } else {
                            c3507s3.W(-1291175641);
                            F0.a G5 = Ol.d.G(intValue4, c3507s3, 0);
                            InterfaceC4837r i10 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, 8, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14);
                            Object K5 = c3507s3.K();
                            if (K5 == C3498n.f45850a) {
                                K5 = new d1.y(18);
                                c3507s3.g0(K5);
                            }
                            K0.c.c(G5, null, androidx.compose.ui.platform.a.a(AbstractC1115o.a(i10, false, (Function1) K5), "cko_pay_button_success_icon"), null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(b8, 5), c3507s3, 48, 56);
                            c3507s3.p(false);
                        }
                        c3507s3.p(false);
                    }
                } else {
                    c3507s3.Q();
                }
                break;
            case 6:
                C0397f c0397f = (C0397f) this.f8352b;
                Function0 function02 = (Function0) this.f8353c;
                W9.q qVar = (W9.q) this.f8354d;
                j0 MediumTopAppBar = (j0) obj;
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                Intrinsics.d(MediumTopAppBar, "$this$MediumTopAppBar");
                C3507s c3507s4 = (C3507s) interfaceC3500o5;
                if (!c3507s4.N(intValue5 & 1, (intValue5 & 17) != 16)) {
                    c3507s4.Q();
                } else if (c0397f == null) {
                    c3507s4.W(-1836392313);
                    c3507s4.p(false);
                } else {
                    c3507s4.W(-1836392312);
                    AbstractC3106f1.d(function02, null, false, null, p0.h.d(1789081018, new ga.g(qVar, c0397f, 1), c3507s4), c3507s4, 196608, 30);
                    c3507s4.p(false);
                }
                break;
            default:
                State state = (State) this.f8352b;
                Function1 function1 = (Function1) this.f8353c;
                StatePickerViewState statePickerViewState = (StatePickerViewState) this.f8354d;
                State state2 = (State) obj;
                InterfaceC3500o interfaceC3500o6 = (InterfaceC3500o) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                Intrinsics.d(state2, "state");
                if ((intValue6 & 6) == 0) {
                    intValue6 |= (intValue6 & 8) == 0 ? ((C3507s) interfaceC3500o6).f(state2) : ((C3507s) interfaceC3500o6).h(state2) ? 4 : 2;
                }
                boolean z5 = false;
                C3507s c3507s5 = (C3507s) interfaceC3500o6;
                if (c3507s5.N(intValue6 & 1, (intValue6 & 19) != 18)) {
                    boolean areEqual = Intrinsics.areEqual(state, state2);
                    boolean f10 = c3507s5.f(function1);
                    int i11 = intValue6 & 14;
                    if (i11 == 4 || ((intValue6 & 8) != 0 && c3507s5.h(state2))) {
                        z5 = true;
                    }
                    boolean z6 = f10 | z5;
                    Object K9 = c3507s5.K();
                    if (z6 || K9 == C3498n.f45850a) {
                        K9 = new C3927b(6, function1, state2);
                        c3507s5.g0(K9);
                    }
                    com.bumptech.glide.c.g(state2, areEqual, (Function0) K9, statePickerViewState.getItemName(), statePickerViewState.getCode(), statePickerViewState.m11getSelectedRadioButtonColor0d7_KjU(), statePickerViewState.m12getUnSelectedRadioButtonColor0d7_KjU(), c3507s5, i11);
                } else {
                    c3507s5.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, int i10) {
        this.f8351a = i10;
        this.f8352b = obj;
        this.f8353c = obj2;
        this.f8354d = obj3;
    }
}
