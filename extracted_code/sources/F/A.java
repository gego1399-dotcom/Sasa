package F;

import A.AbstractC0032a;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.C0475s;
import I.C0476t;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import a1.AbstractC1115o;
import a1.C1108h;
import aa.C1135a;
import aa.C1138d;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.ui.model.CardScheme;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d9.AbstractC2870b;
import d9.C2876h;
import dc.C2914i0;
import e0.AbstractC3106f1;
import gl.l0;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h1.AbstractC3530i;
import h1.C3520F;
import h1.C3531j;
import h1.InterfaceC3521G;
import j6.C3927b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import x8.AbstractC5192a;
import z0.C5364b;

/* loaded from: classes3.dex */
public final /* synthetic */ class A implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4477a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4478b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4479c;

    public /* synthetic */ A(int i10, Object obj, Object obj2) {
        this.f4477a = i10;
        this.f4478b = obj;
        this.f4479c = obj2;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String scheme;
        Typeface typeface;
        switch (this.f4477a) {
            case 0:
                I i10 = (I) this.f4478b;
                N0.d dVar = (N0.d) this.f4479c;
                M0.w wVar = (M0.w) obj;
                M0.w wVar2 = (M0.w) obj2;
                C5364b c5364b = (C5364b) obj3;
                i10.f4544x = 0L;
                if (((Boolean) i10.f4539r.invoke(wVar)).booleanValue()) {
                    if (!i10.f4543w) {
                        if (i10.u == null) {
                            i10.u = Rd.A0.a(Integer.MAX_VALUE, null, null, 6);
                        }
                        i10.f4543w = true;
                        dl.J.x(i10.y0(), null, null, new H(i10, null), 3);
                    }
                    kotlin.jvm.internal.j.l(dVar, wVar, 0L);
                    long e10 = C5364b.e(wVar2.f10028c, c5364b.f58658a);
                    fl.i iVar = i10.u;
                    if (iVar != null) {
                        iVar.n(new C0353q(e10));
                    }
                }
                break;
            case 1:
                G9.b bVar = (G9.b) this.f4478b;
                Function0 function0 = (Function0) this.f4479c;
                I.N FlowRow = (I.N) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(FlowRow, "$this$FlowRow");
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 17) != 16)) {
                    W9.p pVar = bVar.m;
                    W9.p pVar2 = bVar.n;
                    Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s, 0);
                    C1138d c1138d = pVar2.f17848a;
                    Ol.d.c(C1138d.a(c1138d, androidx.compose.ui.platform.a.a(androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.e(c1138d.f19884a, null, new C1108h(0), function0, 11), 8, 2), "rm_challenge_resend_button"), null, 126), pVar2.f17849b, c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            case 2:
                Function0 function02 = (Function0) this.f4478b;
                s7.g gVar = (s7.g) this.f4479c;
                C0476t ModalBottomSheet = (C0476t) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(ModalBottomSheet, "$this$ModalBottomSheet");
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    InterfaceC4837r n = androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.f20740a, 16, BitmapDescriptorFactory.HUE_RED, 2));
                    C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s2, 0);
                    int hashCode = Long.hashCode(c3507s2.f45926T);
                    InterfaceC3489i0 l10 = c3507s2.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, n);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s2.Z();
                    if (c3507s2.f45925S) {
                        c3507s2.k(c0874j);
                    } else {
                        c3507s2.j0();
                    }
                    C3474b.q(c3507s2, a2, C0876k.f14849f);
                    C3474b.q(c3507s2, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                    }
                    C3474b.q(c3507s2, c2, C0876k.f14847d);
                    C4834o c4834o = C4834o.f54997a;
                    InterfaceC4837r d7 = androidx.compose.foundation.layout.b.i(c4834o, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 8, 7).d(new HorizontalAlignElement(C4822c.f54983o));
                    Object K5 = c3507s2.K();
                    if (K5 == C3498n.f45850a) {
                        K5 = new Z(19);
                        c3507s2.g0(K5);
                    }
                    AbstractC3106f1.d(function02, androidx.compose.ui.platform.a.a(AbstractC1115o.a(d7, false, (Function1) K5), "bottom_sheet_close_button"), false, null, p0.h.d(-2003751759, new B.F(6, gVar), c3507s2), c3507s2, 196608, 28);
                    Ol.d.c(gVar.f54835a, gVar.f54836b, c3507s2, 0);
                    AbstractC0461d.a(c3507s2, androidx.compose.foundation.layout.c.b(c4834o, 10));
                    Ol.d.c(gVar.f54837c, gVar.f54838d, c3507s2, 0);
                    c3507s2.p(true);
                } else {
                    c3507s2.Q();
                }
                break;
            case 3:
                final W7.x xVar = (W7.x) this.f4478b;
                CheckoutRememberMe checkoutRememberMe = (CheckoutRememberMe) this.f4479c;
                Function2 content = (Function2) obj;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                Intrinsics.d(content, "content");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ((C3507s) interfaceC3500o3).h(content) ? 4 : 2;
                }
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 19) != 18)) {
                    InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(xVar.n, c3507s3, 0);
                    InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(xVar.f17744p, c3507s3, 0);
                    boolean g8 = c3507s3.g(((Boolean) b7.getValue()).booleanValue());
                    Object K9 = c3507s3.K();
                    h0.W w6 = C3498n.f45850a;
                    if (g8 || K9 == w6) {
                        StoredCardInstrument storedCardInstrument = xVar.f17748t;
                        if (storedCardInstrument == null) {
                            storedCardInstrument = (StoredCardInstrument) xVar.f17740j.invoke();
                        }
                        K9 = storedCardInstrument;
                        c3507s3.g0(K9);
                    }
                    StoredCardInstrument storedCardInstrument2 = (StoredCardInstrument) K9;
                    if (((Boolean) b7.getValue()).booleanValue()) {
                        c3507s3.W(2114454504);
                        CardScheme cardScheme = null;
                        String last4 = storedCardInstrument2 != null ? storedCardInstrument2.getLast4() : null;
                        if (storedCardInstrument2 != null && (scheme = storedCardInstrument2.getScheme()) != null) {
                            cardScheme = za.i.q0(scheme);
                        }
                        CardScheme cardScheme2 = cardScheme;
                        boolean z5 = ((W7.v) b8.getValue()) == W7.v.f17728b;
                        boolean h6 = c3507s3.h(xVar);
                        Object K10 = c3507s3.K();
                        if (h6 || K10 == w6) {
                            final int i11 = 0;
                            K10 = new Function0() { // from class: W7.o
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (i11) {
                                        case 0:
                                            x xVar2 = xVar;
                                            l0 l0Var = xVar2.f17743o;
                                            int i12 = w.f17730a[((v) l0Var.getValue()).ordinal()];
                                            if (i12 == 1) {
                                                xVar2.f17747s = false;
                                                xVar2.f17748t = null;
                                                l0Var.j(null, v.f17728b);
                                            } else {
                                                if (i12 != 2) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                xVar2.a();
                                            }
                                            return Unit.INSTANCE;
                                        default:
                                            xVar.a();
                                            return Unit.INSTANCE;
                                    }
                                }
                            };
                            c3507s3.g0(K10);
                        }
                        Function0<Unit> function03 = (Function0) K10;
                        boolean h10 = c3507s3.h(xVar);
                        Object K11 = c3507s3.K();
                        if (h10 || K11 == w6) {
                            final int i12 = 1;
                            K11 = new Function0() { // from class: W7.o
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (i12) {
                                        case 0:
                                            x xVar2 = xVar;
                                            l0 l0Var = xVar2.f17743o;
                                            int i122 = w.f17730a[((v) l0Var.getValue()).ordinal()];
                                            if (i122 == 1) {
                                                xVar2.f17747s = false;
                                                xVar2.f17748t = null;
                                                l0Var.j(null, v.f17728b);
                                            } else {
                                                if (i122 != 2) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                xVar2.a();
                                            }
                                            return Unit.INSTANCE;
                                        default:
                                            xVar.a();
                                            return Unit.INSTANCE;
                                    }
                                }
                            };
                            c3507s3.g0(K11);
                        }
                        Function0<Unit> function04 = (Function0) K11;
                        boolean h11 = c3507s3.h(xVar);
                        Object K12 = c3507s3.K();
                        if (h11 || K12 == w6) {
                            K12 = new W7.p(0, xVar);
                            c3507s3.g0(K12);
                        }
                        checkoutRememberMe.StoredCardAuthenticationView(last4, cardScheme2, z5, function03, function04, (Function1) K12, c3507s3, CheckoutRememberMe.$stable << 18);
                        c3507s3.p(false);
                    } else {
                        c3507s3.W(2114993873);
                        content.invoke(c3507s3, Integer.valueOf(intValue3 & 14));
                        c3507s3.p(false);
                    }
                } else {
                    c3507s3.Q();
                }
                break;
            case 4:
                Hf.c.r((Function1) this.f4478b, this.f4479c, (Aj.k) obj3);
                break;
            case 5:
                C1135a c1135a = (C1135a) this.f4478b;
                Y9.a aVar = (Y9.a) this.f4479c;
                A.M AnimatedVisibility = (A.M) obj;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj2;
                ((Integer) obj3).intValue();
                Intrinsics.d(AnimatedVisibility, "$this$AnimatedVisibility");
                d1.M m = c1135a.f19862b.f19889f;
                AbstractC5192a.f(m != null ? m.b() : A0.M.d(DefaultColors.ERROR), c1135a.f19862b, aVar.f18688b, interfaceC3500o4, 0);
                break;
            case 6:
                c9.c cVar = (c9.c) this.f4478b;
                C2876h c2876h = (C2876h) this.f4479c;
                I.j0 Button = (I.j0) obj;
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                Intrinsics.d(Button, "$this$Button");
                C3507s c3507s4 = (C3507s) interfaceC3500o5;
                if (c3507s4.N(intValue4 & 1, (intValue4 & 17) != 16)) {
                    com.bumptech.glide.d.d(null, AbstractC2870b.f(cVar), cVar.f23614b.f23650f, c2876h.a((am.y) W8.d.f17794w.getValue(), c3507s4, 0), 0, null, c3507s4, 0, 49);
                } else {
                    c3507s4.Q();
                }
                break;
            case 7:
                k9.b bVar2 = (k9.b) this.f4478b;
                Function1 function1 = (Function1) this.f4479c;
                String instrumentReference = (String) obj;
                InterfaceC3500o interfaceC3500o6 = (InterfaceC3500o) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                Intrinsics.d(instrumentReference, "instrumentReference");
                if ((intValue5 & 6) == 0) {
                    intValue5 |= ((C3507s) interfaceC3500o6).f(instrumentReference) ? 4 : 2;
                }
                C3507s c3507s5 = (C3507s) interfaceC3500o6;
                if (c3507s5.N(intValue5 & 1, (intValue5 & 19) != 18)) {
                    PaymentState paymentState = (PaymentState) function1.invoke(instrumentReference);
                    boolean h12 = c3507s5.h(bVar2) | ((intValue5 & 14) == 4);
                    Object K13 = c3507s5.K();
                    if (h12 || K13 == C3498n.f45850a) {
                        K13 = new C3927b(2, bVar2, instrumentReference);
                        c3507s5.g0(K13);
                    }
                    bVar2.c(paymentState, (Function0) K13, c3507s5, PaymentState.$stable);
                } else {
                    c3507s5.Q();
                }
                break;
            default:
                Spannable spannable = (Spannable) this.f4478b;
                l1.c cVar2 = (l1.c) this.f4479c;
                d1.E e11 = (d1.E) obj;
                int intValue6 = ((Integer) obj2).intValue();
                int intValue7 = ((Integer) obj3).intValue();
                AbstractC3530i abstractC3530i = e11.f41609f;
                h1.s sVar = e11.f41606c;
                if (sVar == null) {
                    sVar = h1.s.f46066f;
                }
                h1.o oVar = e11.f41607d;
                int i13 = oVar != null ? oVar.f46059a : 0;
                h1.p pVar3 = e11.f41608e;
                int i14 = pVar3 != null ? pVar3.f46060a : 65535;
                l1.d dVar2 = cVar2.f51187a;
                InterfaceC3521G b10 = ((C3531j) dVar2.f51192e).b(abstractC3530i, sVar, i13, i14);
                if (b10 instanceof C3520F) {
                    Object obj4 = ((C3520F) b10).f46027a;
                    Intrinsics.b(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj4;
                } else {
                    C2914i0 c2914i0 = new C2914i0(b10, dVar2.f51197j);
                    dVar2.f51197j = c2914i0;
                    Object obj5 = c2914i0.f42132d;
                    Intrinsics.b(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj5;
                }
                spannable.setSpan(new g1.b(1, typeface), intValue6, intValue7, 33);
                break;
        }
        return Unit.INSTANCE;
    }
}
