package s7;

import A.B;
import G8.o;
import Rh.C;
import com.checkout.components.interfaces.component.CardScanner;
import com.checkout.components.interfaces.component.PaymentStateWriter;
import com.checkout.components.rememberme.CheckoutRememberMe;
import kotlin.jvm.internal.Intrinsics;
import q1.t;

/* renamed from: s7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4784a {

    /* renamed from: a, reason: collision with root package name */
    public final o f54801a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54802b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f54803c;

    /* renamed from: d, reason: collision with root package name */
    public final String f54804d;

    /* renamed from: e, reason: collision with root package name */
    public final CheckoutRememberMe f54805e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f54806f;

    /* renamed from: g, reason: collision with root package name */
    public final G8.g f54807g;

    /* renamed from: h, reason: collision with root package name */
    public final CardScanner f54808h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f54809i;

    /* renamed from: j, reason: collision with root package name */
    public final U9.c f54810j;

    /* renamed from: k, reason: collision with root package name */
    public final t f54811k;

    /* renamed from: l, reason: collision with root package name */
    public final PaymentStateWriter f54812l;
    public final J8.a m;

    public C4784a(o oVar, boolean z5, boolean z6, String paymentSessionId, CheckoutRememberMe checkoutRememberMe, boolean z10, G8.g gVar, CardScanner cardScanner, boolean z11, U9.c cVar, t tVar, PaymentStateWriter paymentStateWriter, J8.a aVar) {
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        Intrinsics.d(paymentStateWriter, "paymentStateWriter");
        this.f54801a = oVar;
        this.f54802b = z5;
        this.f54803c = z6;
        this.f54804d = paymentSessionId;
        this.f54805e = checkoutRememberMe;
        this.f54806f = z10;
        this.f54807g = gVar;
        this.f54808h = cardScanner;
        this.f54809i = z11;
        this.f54810j = cVar;
        this.f54811k = tVar;
        this.f54812l = paymentStateWriter;
        this.m = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4784a)) {
            return false;
        }
        C4784a c4784a = (C4784a) obj;
        return Intrinsics.areEqual(this.f54801a, c4784a.f54801a) && this.f54802b == c4784a.f54802b && this.f54803c == c4784a.f54803c && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f54804d, c4784a.f54804d) && Intrinsics.areEqual(this.f54805e, c4784a.f54805e) && this.f54806f == c4784a.f54806f && Intrinsics.areEqual(this.f54807g, c4784a.f54807g) && Intrinsics.areEqual(this.f54808h, c4784a.f54808h) && this.f54809i == c4784a.f54809i && Intrinsics.areEqual(this.f54810j, c4784a.f54810j) && this.f54811k == c4784a.f54811k && Intrinsics.areEqual(this.f54812l, c4784a.f54812l) && Intrinsics.areEqual(this.m, c4784a.m);
    }

    public final int hashCode() {
        int e10 = C.e(B.h(B.h(this.f54801a.hashCode() * 31, 31, this.f54802b), 961, this.f54803c), 31, this.f54804d);
        CheckoutRememberMe checkoutRememberMe = this.f54805e;
        int h6 = B.h((e10 + (checkoutRememberMe == null ? 0 : checkoutRememberMe.hashCode())) * 31, 31, this.f54806f);
        G8.g gVar = this.f54807g;
        int hashCode = (h6 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        CardScanner cardScanner = this.f54808h;
        int hashCode2 = (this.f54812l.hashCode() + ((this.f54811k.hashCode() + ((this.f54810j.hashCode() + B.h((hashCode + (cardScanner == null ? 0 : cardScanner.hashCode())) * 31, 31, this.f54809i)) * 31)) * 31)) * 31;
        J8.a aVar = this.m;
        return hashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "CardComponentConfig(componentCallback=" + this.f54801a + ", shouldInvokeOnReady=" + this.f54802b + ", showPayButton=" + this.f54803c + ", addressConfiguration=null, paymentSessionId=" + this.f54804d + ", rememberMe=" + this.f54805e + ", renderRememberMe=" + this.f54806f + ", cardConfiguration=" + this.f54807g + ", cardScanner=" + this.f54808h + ", showStorePaymentDetailsConsent=" + this.f54809i + ", supportedTypesRepository=" + this.f54810j + ", layoutDirection=" + this.f54811k + ", paymentStateWriter=" + this.f54812l + ", hostActivityProvider=" + this.m + ")";
    }
}
