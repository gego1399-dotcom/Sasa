package m7;

import D.I;
import Rj.InterfaceC0851g;
import V7.F;
import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.model.CardholderNamePosition;
import com.checkout.components.interfaces.model.DisplayCvvConfiguration;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.shakebugs.shake.internal.V;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import n7.InterfaceC4344b;
import p0.C4557b;
import s7.C4784a;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final C4784a f51661a;

    /* renamed from: b, reason: collision with root package name */
    public final CardComponent f51662b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4344b f51663c;

    public i(C4784a config, CardComponent cardComponent, InterfaceC4344b injector) {
        Intrinsics.d(config, "config");
        Intrinsics.d(injector, "injector");
        this.f51661a = config;
        this.f51662b = cardComponent;
        this.f51663c = injector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        Function1 function1;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1305796359);
        int i11 = i10 | (c3507s.h(this) ? 4 : 2);
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            C4784a c4784a = this.f51661a;
            boolean z5 = c4784a.f54802b;
            CardComponent cardComponent = this.f51662b;
            if (z5 && (function1 = c4784a.f54801a.f5626a) != null) {
                function1.invoke(cardComponent);
            }
            CheckoutRememberMe checkoutRememberMe = c4784a.f54805e;
            Unit unit = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            CheckoutRememberMe checkoutRememberMe2 = (checkoutRememberMe == null || !c4784a.f54806f) ? null : checkoutRememberMe;
            if (checkoutRememberMe2 == null) {
                c3507s.W(1460775347);
                c3507s.p(false);
            } else {
                c3507s.W(739858446);
                C4557b d7 = p0.h.d(-942309191, new h(this, 0), c3507s);
                C4557b d8 = p0.h.d(-687919784, new h(this, 1), c3507s);
                boolean h6 = c3507s.h(this);
                Object K5 = c3507s.K();
                W w6 = C3498n.f45850a;
                if (h6 || K5 == w6) {
                    K5 = new F(this, objArr == true ? 1 : 0, 1);
                    c3507s.g0(K5);
                }
                Kj.o oVar = (Kj.o) K5;
                boolean h10 = c3507s.h(this);
                Object K9 = c3507s.K();
                if (h10 || K9 == w6) {
                    K9 = new V((Object) this, (Continuation) (objArr2 == true ? 1 : 0), 18);
                    c3507s.g0(K9);
                }
                Function2 function2 = (Function2) K9;
                boolean h11 = c3507s.h(cardComponent);
                Object K10 = c3507s.K();
                if (h11 || K10 == w6) {
                    I i12 = new I(0, cardComponent, CardComponent.class, "isTokenizationInProgress", "isTokenizationInProgress()Z", 0, 24);
                    c3507s.g0(i12);
                    K10 = i12;
                }
                Function0<Boolean> function0 = (Function0) ((InterfaceC0851g) K10);
                boolean h12 = c3507s.h(cardComponent);
                Object K11 = c3507s.K();
                if (h12 || K11 == w6) {
                    I i13 = new I(0, cardComponent, CardComponent.class, "getCurrentCardMetadata", "getCurrentCardMetadata()Lcom/checkout/components/interfaces/model/CardMetadata;", 0, 25);
                    c3507s.g0(i13);
                    K11 = i13;
                }
                checkoutRememberMe2.RememberMeView(null, d7, d8, oVar, function2, function0, (Function0) ((InterfaceC0851g) K11), c3507s, (CheckoutRememberMe.$stable << 21) | 432, 1);
                c3507s.p(false);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                c3507s.W(739880627);
                c(c3507s, i11 & 14);
                c3507s.p(false);
            } else {
                c3507s.W(739856757);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h(this, i10, 2);
        }
    }

    public final void b(InterfaceC3500o interfaceC3500o, int i10) {
        CardholderNamePosition cardholderNamePosition;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1155241127);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            C4784a c4784a = this.f51661a;
            String str = c4784a.f54804d;
            G8.g gVar = c4784a.f54807g;
            if (gVar == null || (cardholderNamePosition = gVar.f5602a) == null) {
                cardholderNamePosition = CardholderNamePosition.TOP;
            }
            kc.d.d(this.f51663c, false, false, false, str, cardholderNamePosition, true, c4784a.f54811k, c3507s, 12610992);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h(this, i10, 4);
        }
    }

    public final void c(InterfaceC3500o interfaceC3500o, int i10) {
        CardholderNamePosition cardholderNamePosition;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-942438441);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            C4784a c4784a = this.f51661a;
            boolean z5 = c4784a.f54803c;
            boolean z6 = c4784a.f54809i;
            String str = c4784a.f54804d;
            G8.g gVar = c4784a.f54807g;
            if (gVar == null || (cardholderNamePosition = gVar.f5602a) == null) {
                cardholderNamePosition = CardholderNamePosition.TOP;
            }
            kc.d.d(this.f51663c, z5, true, z6, str, cardholderNamePosition, e(c3507s), c4784a.f54811k, c3507s, 3072);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h(this, i10, 5);
        }
    }

    public final void d(InterfaceC3500o interfaceC3500o, int i10) {
        CardholderNamePosition cardholderNamePosition;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1353044269);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            C4784a c4784a = this.f51661a;
            c4784a.getClass();
            boolean z5 = c4784a.f54809i;
            String str = c4784a.f54804d;
            G8.g gVar = c4784a.f54807g;
            if (gVar == null || (cardholderNamePosition = gVar.f5602a) == null) {
                cardholderNamePosition = CardholderNamePosition.TOP;
            }
            kc.d.d(this.f51663c, false, false, z5, str, cardholderNamePosition, e(c3507s), c4784a.f54811k, c3507s, 3120);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h(this, i10, 3);
        }
    }

    public final boolean e(InterfaceC3500o interfaceC3500o) {
        InterfaceC4344b interfaceC4344b = this.f51663c;
        Intrinsics.b(interfaceC4344b, "null cannot be cast to non-null type com.checkout.components.card.di.injector.CardInjector");
        O7.g gVar = (O7.g) ((p7.a) interfaceC4344b).f53853a.u.get();
        G8.g gVar2 = this.f51661a.f54807g;
        DisplayCvvConfiguration displayCvvConfiguration = gVar2 != null ? gVar2.f5603b : null;
        boolean booleanValue = ((Boolean) androidx.compose.runtime.d.b(gVar.f11201q, interfaceC3500o, 0).getValue()).booleanValue();
        Regex regex = R7.b.f13785a;
        if (displayCvvConfiguration == null) {
            displayCvvConfiguration = DisplayCvvConfiguration.SHOW;
        }
        return displayCvvConfiguration == DisplayCvvConfiguration.SHOW || booleanValue;
    }
}
