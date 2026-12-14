package W7;

import B5.b0;
import D.I;
import aa.C1137c;
import com.checkout.address.model.ButtonViewItem;
import com.checkout.components.rememberme.CheckoutRememberMe;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class n implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17699a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17700b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f17701c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f17702d;

    public /* synthetic */ n(CheckoutRememberMe checkoutRememberMe, boolean z5, I i10, int i11) {
        this.f17699a = i11;
        this.f17700b = checkoutRememberMe;
        this.f17701c = z5;
        this.f17702d = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17699a) {
            case 0:
                CheckoutRememberMe checkoutRememberMe = (CheckoutRememberMe) this.f17700b;
                I i10 = (I) this.f17702d;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    checkoutRememberMe.ImplicitConsentTermsView(this.f17701c, i10, false, c3507s, (CheckoutRememberMe.$stable << 9) | 384);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                CheckoutRememberMe checkoutRememberMe2 = (CheckoutRememberMe) this.f17700b;
                I i11 = (I) this.f17702d;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    checkoutRememberMe2.ImplicitConsentTermsView(this.f17701c, i11, c3507s2, CheckoutRememberMe.$stable << 6);
                } else {
                    c3507s2.Q();
                }
                break;
            default:
                ButtonViewItem buttonViewItem = (ButtonViewItem) this.f17700b;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    if (this.f17701c) {
                        c3507s3.W(456658374);
                    } else {
                        c3507s3.W(462224052);
                        C1137c style = buttonViewItem.getStyle();
                        Y9.c state = buttonViewItem.getState();
                        Function0 function0 = this.f17702d;
                        boolean f6 = c3507s3.f(function0);
                        Object K5 = c3507s3.K();
                        if (f6 || K5 == C3498n.f45850a) {
                            K5 = new b0(13, function0);
                            c3507s3.g0(K5);
                        }
                        Cm.l.e(style, state, null, (Function0) K5, "address_confirm", c3507s3, 24576, 4);
                    }
                    c3507s3.p(false);
                } else {
                    c3507s3.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ n(boolean z5, ButtonViewItem buttonViewItem, Function0 function0) {
        this.f17699a = 2;
        this.f17701c = z5;
        this.f17700b = buttonViewItem;
        this.f17702d = function0;
    }
}
