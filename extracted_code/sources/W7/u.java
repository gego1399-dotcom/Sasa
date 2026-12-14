package W7;

import android.content.Context;
import com.checkout.address.AddressComponent;
import com.checkout.components.core.data.remote.CardCvvTokenizeApi;
import com.checkout.components.interfaces.api.CheckoutComponents;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.api.StandaloneComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.model.AddressComponentConfig;
import com.checkout.components.interfaces.model.CardCvvComponentConfig;
import com.checkout.components.interfaces.model.ComponentConfig;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.StandaloneComponentName;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t8.AbstractC4864c;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class u implements CheckoutComponents {

    /* renamed from: a, reason: collision with root package name */
    public final C4910c f17722a;

    /* renamed from: b, reason: collision with root package name */
    public final G8.n f17723b;

    /* renamed from: c, reason: collision with root package name */
    public final CardCvvTokenizeApi f17724c;

    /* renamed from: d, reason: collision with root package name */
    public final Ig.r f17725d;

    /* renamed from: e, reason: collision with root package name */
    public final Locale f17726e;

    public u(C4910c c4910c, G8.n nVar, CardCvvTokenizeApi cardCvvTokenizeApi, Ig.r errorResponseAdapter) {
        Intrinsics.d(cardCvvTokenizeApi, "cardCvvTokenizeApi");
        Intrinsics.d(errorResponseAdapter, "errorResponseAdapter");
        this.f17722a = c4910c;
        this.f17723b = nVar;
        this.f17724c = cardCvvTokenizeApi;
        this.f17725d = errorResponseAdapter;
        Locale locale = nVar.f5618d;
        this.f17726e = locale == null ? Locale.En.INSTANCE : locale;
    }

    public final CheckoutError.Integration a(ComponentName componentName) {
        CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.CONFIGURATION_INVALID;
        C4910c c4910c = this.f17722a;
        CheckoutError.Integration integration = new CheckoutError.Integration("PaymentSessionResponse cannot be blank.", checkoutErrorCode, new CheckoutErrorDetails.Integration(c4910c.f55395b, "", componentName));
        K8.c.b(c4910c, integration, null, 6);
        return integration;
    }

    public final ComponentConfig b(StandaloneComponentName standaloneComponentName) {
        G8.n nVar = this.f17723b;
        Map map = nVar.f5619e;
        boolean z5 = standaloneComponentName instanceof ComponentName.Address;
        Locale locale = this.f17726e;
        if (z5) {
            return new AddressComponentConfig((ComponentName.Address) standaloneComponentName, Q8.b.b(locale), map != null ? (Map) map.get(locale) : null, nVar.f5620f, true);
        }
        if (!(standaloneComponentName instanceof ComponentName.CardCvv)) {
            throw new NoWhenBranchMatchedException();
        }
        ComponentName.CardCvv cardCvv = (ComponentName.CardCvv) standaloneComponentName;
        Context context = nVar.f5615a;
        java.util.Locale b7 = Q8.b.b(locale);
        Map map2 = map != null ? (Map) map.get(locale) : null;
        DesignTokens designTokens = nVar.f5620f;
        String str = nVar.f5616b;
        C4910c c4910c = this.f17722a;
        return new CardCvvComponentConfig(cardCvv, context, b7, map2, designTokens, new P2.u(25, new Km.f(this.f17724c, str, c4910c, new K8.b(c4910c.f55395b, "", cardCvv), this.f17725d)), AbstractC4864c.b(locale));
    }

    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final PaymentMethodComponent create(ComponentName.Flow componentName, G8.p pVar) {
        Intrinsics.d(componentName, "componentName");
        throw a(componentName);
    }

    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final Locale getComponentLocale() {
        return this.f17726e;
    }

    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final void handleActivityResult(int i10, String paymentData) {
        Intrinsics.d(paymentData, "paymentData");
        throw a(null);
    }

    @Override // com.checkout.components.interfaces.api.CheckoutComponents
    public final PaymentMethodComponent create(PaymentMethodName componentName, G8.p pVar) {
        Intrinsics.d(componentName, "componentName");
        throw a(componentName);
    }

    @Override // com.checkout.components.interfaces.api.StandaloneComponentFactory
    public final StandaloneComponent create(StandaloneComponentName componentName) {
        Intrinsics.d(componentName, "componentName");
        if (componentName instanceof ComponentName.Address) {
            return new AddressComponent((AddressComponentConfig) b(componentName));
        }
        if (componentName instanceof ComponentName.CardCvv) {
            CardCvvComponentConfig cardCvvComponentConfig = (CardCvvComponentConfig) b(componentName);
            cardCvvComponentConfig.getName().getConfiguration().getClass();
            return new S7.b(cardCvvComponentConfig, new U7.a(kotlin.collections.u.f50854a));
        }
        throw new NoWhenBranchMatchedException();
    }
}
