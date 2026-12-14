package N7;

import G8.u;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.checkout.components.interfaces.model.Phone;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.rememberme.model.CustomerInfo;
import dl.J;
import hh.C3598b;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final CustomerInfo f10576A;

    /* renamed from: y, reason: collision with root package name */
    public final CheckoutRememberMe f10577y;

    /* renamed from: z, reason: collision with root package name */
    public final O7.g f10578z;

    public c(CheckoutRememberMe checkoutRememberMe, O7.g paymentStateManager) {
        CustomerInfo customerInfo;
        F9.c configuration;
        u uVar;
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        this.f10577y = checkoutRememberMe;
        this.f10578z = paymentStateManager;
        Continuation continuation = null;
        if (checkoutRememberMe == null || (configuration = checkoutRememberMe.configuration()) == null || (uVar = configuration.f5004a) == null) {
            customerInfo = null;
        } else {
            Phone phone = uVar.f5666b;
            String str = uVar.f5665a;
            String number = phone != null ? phone.getNumber() : null;
            Country.Companion companion = Country.INSTANCE;
            String countryCode = phone != null ? phone.getCountryCode() : null;
            customerInfo = new CustomerInfo(str, number, companion.fromDialingCode(countryCode == null ? "" : countryCode, checkoutRememberMe.supportedCountries()));
        }
        this.f10576A = customerInfo;
        if (checkoutRememberMe != null) {
            J.x(g0.e(this), null, null, new C3598b(this, continuation, 7), 3);
        }
    }
}
