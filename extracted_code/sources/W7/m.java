package W7;

import com.checkout.components.rememberme.CheckoutRememberMe;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheckoutRememberMe f17698b;

    public /* synthetic */ m(CheckoutRememberMe checkoutRememberMe, int i10) {
        this.f17697a = i10;
        this.f17698b = checkoutRememberMe;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f17697a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f17698b.StoredCardConsentFooterView(c3507s, CheckoutRememberMe.$stable);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f17698b.StoredCardListConsentFooterView(c3507s2, CheckoutRememberMe.$stable);
                } else {
                    c3507s2.Q();
                }
                break;
            default:
                C3507s c3507s3 = (C3507s) interfaceC3500o;
                if (c3507s3.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f17698b.StoredCardConsentFooterView(c3507s3, CheckoutRememberMe.$stable);
                } else {
                    c3507s3.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
