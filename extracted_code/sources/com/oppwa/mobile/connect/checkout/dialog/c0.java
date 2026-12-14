package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.checkout.uicomponent.meta.UiComponentType;
import com.oppwa.mobile.connect.checkout.uicomponent.meta.UiComponentsConfig;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.utils.FeatureSwitch;
import java.util.Optional;

/* loaded from: classes4.dex */
class c0 {
    public static UiComponentType a(String str, Token token, boolean z5) {
        if (token != null) {
            if (token.getCard() != null) {
                return UiComponentType.CARD_TOKEN;
            }
            if (token.getBankAccount() != null) {
                return UiComponentType.BANK_ACCOUNT_TOKEN;
            }
        }
        return z5 ? UiComponentType.CARD : UiComponentType.getByName(str);
    }

    public static String a(UiComponentType uiComponentType, CheckoutSettings checkoutSettings) {
        int i10 = 0;
        return (String) Optional.ofNullable(checkoutSettings).map(new A(25)).map(new o0(i10, uiComponentType)).orElseGet(new p0(i10, uiComponentType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(UiComponentType uiComponentType, UiComponentsConfig uiComponentsConfig) {
        return uiComponentsConfig.getUiComponentClassName(uiComponentType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(UiComponentType uiComponentType) {
        if (FeatureSwitch.isActivated(FeatureSwitch.DEFAULT_UI_COMPONENTS)) {
            return (String) Optional.ofNullable(d0.a(uiComponentType)).map(new A(24)).orElse(null);
        }
        return null;
    }
}
