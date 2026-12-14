package com.checkout.components.wallet.common;

import Ig.M;
import com.checkout.components.interfaces.model.CardTypeName;
import com.checkout.components.wallet.data.dto.CardPaymentMethod;
import com.checkout.components.wallet.data.dto.MerchantInfo;
import com.checkout.components.wallet.data.dto.PaymentDataRequest;
import com.checkout.components.wallet.data.dto.TotalPriceStatus;
import com.checkout.components.wallet.data.dto.TransactionInfo;
import com.checkout.components.wallet.data.model.RequiredPaymentInfo;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/checkout/components/wallet/common/GooglePayMapper;", "", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;", "Lcom/checkout/components/interfaces/model/paymentsession/GetCardParameters;", "cardParameters", "", "publicKey", "", "supportedCardSchemes", "Lcom/checkout/components/interfaces/model/CardTypeName;", "supportedCardTypes", "toAllowedPaymentMethodsJsonString", "(Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/lang/String;", "Lcom/checkout/components/wallet/data/model/RequiredPaymentInfo;", "paymentInfo", "toJson", "(Lcom/checkout/components/wallet/data/model/RequiredPaymentInfo;Ljava/util/List;Ljava/util/List;)Ljava/lang/String;", "createIsReadyToPayRequestJson", "Companion", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GooglePayMapper {
    public static final int $stable = 8;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private final M f26471a;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001J5\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/checkout/components/wallet/common/GooglePayMapper$Companion;", "", "Lcom/checkout/components/wallet/data/model/RequiredPaymentInfo;", "paymentInfo", "", "", "supportedCardSchemes", "Lcom/checkout/components/interfaces/model/CardTypeName;", "supportedCardTypes", "Lcom/checkout/components/wallet/data/dto/CardPaymentMethod;", "createCardPaymentMethod", "(Lcom/checkout/components/wallet/data/model/RequiredPaymentInfo;Ljava/util/List;Ljava/util/List;)Lcom/checkout/components/wallet/data/dto/CardPaymentMethod;", "CARD_PAYMENT_METHOD_TYPE", "Ljava/lang/String;", "TOKENIZATION_SPECIFICATION_TYPE", "GATEWAY_INFORMATION", "API_VERSION", "API_VERSION_MINOR", "ALLOWED_PAYMENT_METHODS", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
        
            if (r12 == null) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.checkout.components.wallet.data.dto.CardPaymentMethod createCardPaymentMethod(com.checkout.components.wallet.data.model.RequiredPaymentInfo r11, java.util.List<java.lang.String> r12, java.util.List<? extends com.checkout.components.interfaces.model.CardTypeName> r13) {
            /*
                r10 = this;
                java.lang.String r0 = "paymentInfo"
                kotlin.jvm.internal.Intrinsics.d(r11, r0)
                com.checkout.components.interfaces.model.paymentsession.CardParameters r0 = r11.getCardParameters()
                com.checkout.components.wallet.data.dto.TokenizationSpecification r1 = new com.checkout.components.wallet.data.dto.TokenizationSpecification
                com.checkout.components.wallet.data.dto.GatewayInformation r2 = new com.checkout.components.wallet.data.dto.GatewayInformation
                java.lang.String r11 = r11.getPublicKey()
                java.lang.String r3 = "checkoutltd"
                r2.<init>(r3, r11)
                java.lang.String r11 = "PAYMENT_GATEWAY"
                r1.<init>(r11, r2)
                java.util.List r4 = r0.getAllowedAuthMethods()
                if (r12 == 0) goto L2e
                boolean r11 = r12.isEmpty()
                if (r11 != 0) goto L28
                goto L29
            L28:
                r12 = 0
            L29:
                if (r12 != 0) goto L2c
                goto L2e
            L2c:
                r5 = r12
                goto L33
            L2e:
                java.util.List r12 = r0.getAllowedCardNetworks()
                goto L2c
            L33:
                com.checkout.components.wallet.data.dto.BillingAddressParameters r9 = new com.checkout.components.wallet.data.dto.BillingAddressParameters
                com.checkout.components.wallet.data.dto.Format r11 = com.checkout.components.wallet.data.dto.Format.FULL
                r9.<init>(r11)
                r11 = 1
                if (r13 == 0) goto L45
                com.checkout.components.interfaces.model.CardTypeName$Credit r12 = com.checkout.components.interfaces.model.CardTypeName.Credit.INSTANCE
                boolean r12 = r13.contains(r12)
                r7 = r12
                goto L46
            L45:
                r7 = r11
            L46:
                if (r13 == 0) goto L4e
                com.checkout.components.interfaces.model.CardTypeName$Prepaid r11 = com.checkout.components.interfaces.model.CardTypeName.Prepaid.INSTANCE
                boolean r11 = r13.contains(r11)
            L4e:
                r6 = r11
                com.checkout.components.wallet.data.dto.CardParameters r3 = new com.checkout.components.wallet.data.dto.CardParameters
                r8 = 1
                r3.<init>(r4, r5, r6, r7, r8, r9)
                com.checkout.components.wallet.data.dto.CardPaymentMethod r11 = new com.checkout.components.wallet.data.dto.CardPaymentMethod
                java.lang.String r12 = "CARD"
                r11.<init>(r12, r1, r3)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.wallet.common.GooglePayMapper.Companion.createCardPaymentMethod(com.checkout.components.wallet.data.model.RequiredPaymentInfo, java.util.List, java.util.List):com.checkout.components.wallet.data.dto.CardPaymentMethod");
        }
    }

    public GooglePayMapper(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26471a = moshi;
    }

    public final String createIsReadyToPayRequestJson(RequiredPaymentInfo paymentInfo, List<String> supportedCardSchemes, List<? extends CardTypeName> supportedCardTypes) {
        Intrinsics.d(paymentInfo, "paymentInfo");
        String json = this.f26471a.a(Map.class).toJson(y.q(new Pair("apiVersion", 2), new Pair("apiVersionMinor", 0), new Pair("allowedPaymentMethods", o.h(INSTANCE.createCardPaymentMethod(paymentInfo, supportedCardSchemes, supportedCardTypes)))));
        Intrinsics.c(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r5 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toAllowedPaymentMethodsJsonString(com.checkout.components.interfaces.model.paymentsession.CardParameters r3, java.lang.String r4, java.util.List<java.lang.String> r5, java.util.List<? extends com.checkout.components.interfaces.model.CardTypeName> r6) {
        /*
            r2 = this;
            java.lang.String r0 = "cardParameters"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            java.lang.String r0 = "publicKey"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            java.util.List r0 = r3.getAllowedAuthMethods()
            if (r5 == 0) goto L1a
            boolean r1 = r5.isEmpty()
            if (r1 != 0) goto L17
            goto L18
        L17:
            r5 = 0
        L18:
            if (r5 != 0) goto L1e
        L1a:
            java.util.List r5 = r3.getAllowedCardNetworks()
        L1e:
            r3 = 1
            if (r6 == 0) goto L28
            com.checkout.components.interfaces.model.CardTypeName$Prepaid r1 = com.checkout.components.interfaces.model.CardTypeName.Prepaid.INSTANCE
            boolean r1 = r6.contains(r1)
            goto L29
        L28:
            r1 = r3
        L29:
            if (r6 == 0) goto L31
            com.checkout.components.interfaces.model.CardTypeName$Credit r3 = com.checkout.components.interfaces.model.CardTypeName.Credit.INSTANCE
            boolean r3 = r6.contains(r3)
        L31:
            com.checkout.components.wallet.data.dto.PaymentMethodCardParameters r6 = new com.checkout.components.wallet.data.dto.PaymentMethodCardParameters
            r6.<init>(r0, r5, r1, r3)
            com.checkout.components.wallet.data.dto.PaymentMethodTokenizationSpecification r3 = new com.checkout.components.wallet.data.dto.PaymentMethodTokenizationSpecification
            com.checkout.components.wallet.data.dto.PaymentMethodGatewayParameters r5 = new com.checkout.components.wallet.data.dto.PaymentMethodGatewayParameters
            java.lang.String r0 = "checkoutltd"
            r5.<init>(r0, r4)
            java.lang.String r4 = "PAYMENT_GATEWAY"
            r3.<init>(r4, r5)
            com.checkout.components.wallet.data.dto.PaymentMethod r4 = new com.checkout.components.wallet.data.dto.PaymentMethod
            java.lang.String r5 = "CARD"
            r4.<init>(r5, r6, r3)
            java.util.List r3 = kotlin.collections.o.h(r4)
            Ig.M r4 = r2.f26471a
            java.lang.Class<java.util.List> r5 = java.util.List.class
            Ig.r r4 = r4.a(r5)
            java.lang.String r3 = r4.toJson(r3)
            java.lang.String r4 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.c(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.wallet.common.GooglePayMapper.toAllowedPaymentMethodsJsonString(com.checkout.components.interfaces.model.paymentsession.CardParameters, java.lang.String, java.util.List, java.util.List):java.lang.String");
    }

    public final String toJson(RequiredPaymentInfo paymentInfo, List<String> supportedCardSchemes, List<? extends CardTypeName> supportedCardTypes) {
        Intrinsics.d(paymentInfo, "paymentInfo");
        CardPaymentMethod createCardPaymentMethod = INSTANCE.createCardPaymentMethod(paymentInfo, supportedCardSchemes, supportedCardTypes);
        MerchantInfo merchantInfo = new MerchantInfo(paymentInfo.getMerchant().getName());
        List h6 = o.h(createCardPaymentMethod);
        String bigDecimal = paymentInfo.getAmount().toString();
        Intrinsics.c(bigDecimal, "toString(...)");
        String json = this.f26471a.a(PaymentDataRequest.class).toJson(new PaymentDataRequest(2, 0, h6, new TransactionInfo(bigDecimal, TotalPriceStatus.FINAL, paymentInfo.getCurrency()), merchantInfo));
        Intrinsics.c(json, "toJson(...)");
        return json;
    }
}
