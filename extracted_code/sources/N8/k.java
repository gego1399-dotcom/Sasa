package n8;

import D.C0229b;
import D.C0230c;
import Kj.o;
import V7.F;
import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.talabat.R;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.W;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.C4834o;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final p8.d f52219a;

    /* renamed from: b, reason: collision with root package name */
    public final C0230c f52220b;

    /* renamed from: c, reason: collision with root package name */
    public final C4345a f52221c;

    /* renamed from: d, reason: collision with root package name */
    public final String f52222d = "FlowComponentViewModel-" + UUID.randomUUID();

    /* renamed from: e, reason: collision with root package name */
    public boolean f52223e;

    public k(p8.d dVar, C0230c c0230c, C4345a c4345a) {
        this.f52219a = dVar;
        this.f52220b = c0230c;
        this.f52221c = c4345a;
    }

    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        p8.d dVar = this.f52219a;
        Map map = dVar.f53870a;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1189473292);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (!c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            c3507s.Q();
        } else if (dVar.f53881l) {
            c3507s.W(-2118538184);
            PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
            Object obj = map.get(companion.getStoredCard());
            InterfaceC3475b0 interfaceC3475b0 = null;
            k9.b bVar = obj instanceof k9.b ? (k9.b) obj : null;
            O9.g gVar = bVar != null ? bVar.f50563j : null;
            if (gVar == null) {
                c3507s.W(-2118166216);
            } else {
                c3507s.W(-622517271);
                interfaceC3475b0 = androidx.compose.runtime.d.a(gVar, Boolean.FALSE, null, c3507s, 48, 2);
            }
            c3507s.p(false);
            if ((interfaceC3475b0 != null ? ((Boolean) interfaceC3475b0.getValue()).booleanValue() : false) && map.containsKey(companion.getCard())) {
                c3507s.W(-2118079198);
                c((i11 << 6) & 896, 3, c3507s, null, false);
                c3507s.p(false);
            } else {
                c3507s.W(-2118028203);
                Unit f6 = f(c3507s);
                if (f6 == null) {
                    c3507s.W(-622511578);
                    f6 = e(c3507s);
                } else {
                    c3507s.W(-622512291);
                }
                c3507s.p(false);
                if (f6 == null) {
                    c3507s.W(-622510880);
                    c((i11 << 6) & 896, 3, c3507s, null, false);
                } else {
                    c3507s.W(-622512275);
                }
                c3507s.p(false);
                c3507s.p(false);
            }
            c3507s.p(false);
        } else {
            c3507s.W(-2117924291);
            Unit e10 = e(c3507s);
            if (e10 == null) {
                c3507s.W(-622508377);
                e10 = f(c3507s);
            } else {
                c3507s.W(-622509059);
            }
            c3507s.p(false);
            if (e10 == null) {
                c3507s.W(-622507648);
                c((i11 << 6) & 896, 3, c3507s, null, false);
            } else {
                c3507s.W(-622509043);
            }
            c3507s.p(false);
            c3507s.p(false);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h(this, i10);
        }
    }

    public final CardComponent b() {
        Object obj = this.f52219a.f53870a.get(PaymentMethodName.INSTANCE.getCard());
        if (obj instanceof CardComponent) {
            return (CardComponent) obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(final int r21, final int r22, h0.InterfaceC3500o r23, kotlin.jvm.functions.Function2 r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.k.c(int, int, h0.o, kotlin.jvm.functions.Function2, boolean):void");
    }

    public final void d(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        String string;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(709127108);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            p8.d dVar = this.f52219a;
            Map map = dVar.f53874e;
            if (map == null || (string = (String) map.get(ComponentTranslationKey.STORED_CARD_OTHER_PAYMENT_METHODS)) == null) {
                string = dVar.f53872c.getString(R.string.cko_other_payment_methods);
                Intrinsics.c(string, "getString(...)");
            }
            q8.c.a(string, androidx.compose.foundation.layout.c.f20740a, dVar.f53871b.f53866b, "other_payment_methods_heading", c3507s, 3120, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.g(i10, 8, this);
        }
    }

    public final Unit e(InterfaceC3500o interfaceC3500o) {
        CheckoutRememberMe checkoutRememberMe = this.f52219a.f53877h;
        Continuation continuation = null;
        if (checkoutRememberMe == null) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            c3507s.W(731350866);
            c3507s.p(false);
            return null;
        }
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.W(-392050033);
        C4557b d7 = p0.h.d(-1152624608, new h(this, 3, (byte) 0), c3507s2);
        C4557b d8 = p0.h.d(-1545623553, new h(this, 4, (byte) 0), c3507s2);
        boolean h6 = c3507s2.h(this);
        Object K5 = c3507s2.K();
        W w6 = C3498n.f45850a;
        if (h6 || K5 == w6) {
            K5 = new F(this, continuation, 0);
            c3507s2.g0(K5);
        }
        o oVar = (o) K5;
        boolean h10 = c3507s2.h(this);
        Object K9 = c3507s2.K();
        if (h10 || K9 == w6) {
            K9 = new C0229b(this, continuation, 19);
            c3507s2.g0(K9);
        }
        Function2 function2 = (Function2) K9;
        boolean h11 = c3507s2.h(this);
        Object K10 = c3507s2.K();
        if (h11 || K10 == w6) {
            K10 = new j(this, 1);
            c3507s2.g0(K10);
        }
        Function0<Boolean> function0 = (Function0) K10;
        boolean h12 = c3507s2.h(this);
        Object K11 = c3507s2.K();
        if (h12 || K11 == w6) {
            K11 = new j(this, 2);
            c3507s2.g0(K11);
        }
        int i10 = (CheckoutRememberMe.$stable << 21) | 438;
        checkoutRememberMe.RememberMeView(C4834o.f54997a, d7, d8, oVar, function2, function0, (Function0) K11, c3507s2, i10, 0);
        c3507s2.p(false);
        return Unit.INSTANCE;
    }

    public final Unit f(InterfaceC3500o interfaceC3500o) {
        Map map = this.f52219a.f53870a;
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
        Object obj = map.get(companion.getStoredCard());
        Continuation continuation = null;
        k9.b bVar = obj instanceof k9.b ? (k9.b) obj : null;
        if (bVar == null) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            c3507s.W(1681141531);
            c3507s.p(false);
            return null;
        }
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.W(1681141532);
        Unit unit = Unit.INSTANCE;
        boolean h6 = c3507s2.h(this);
        Object K5 = c3507s2.K();
        if (h6 || K5 == C3498n.f45850a) {
            K5 = new S7.f(this, continuation, 1);
            c3507s2.g0(K5);
        }
        C3474b.f(c3507s2, unit, (Function2) K5);
        bVar.a(518, 0, c3507s2, p0.h.d(378369718, new h(this, 2, (byte) 0), c3507s2), map.containsKey(companion.getCard()));
        c3507s2.p(false);
        return unit;
    }
}
