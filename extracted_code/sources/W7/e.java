package W7;

import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.rememberme.CheckoutRememberMe;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17634a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheckoutRememberMe f17635b;

    public /* synthetic */ e(CheckoutRememberMe checkoutRememberMe, int i10) {
        this.f17634a = i10;
        this.f17635b = checkoutRememberMe;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f17634a) {
            case 0:
                CheckoutRememberMe checkoutRememberMe = this.f17635b;
                return com.bumptech.glide.d.H(checkoutRememberMe != null ? checkoutRememberMe.currentScreen() : null, PaymentMethodName.INSTANCE.getCard());
            case 1:
                CheckoutRememberMe checkoutRememberMe2 = this.f17635b;
                return com.bumptech.glide.d.H(checkoutRememberMe2 != null ? checkoutRememberMe2.currentScreen() : null, PaymentMethodName.INSTANCE.getCard());
            default:
                CheckoutRememberMe checkoutRememberMe3 = this.f17635b;
                return com.bumptech.glide.d.H(checkoutRememberMe3 != null ? checkoutRememberMe3.currentScreen() : null, PaymentMethodName.INSTANCE.getCard());
        }
    }
}
