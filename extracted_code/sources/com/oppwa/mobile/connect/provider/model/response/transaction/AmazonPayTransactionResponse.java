package com.oppwa.mobile.connect.provider.model.response.transaction;

import Ne.c;
import com.adjust.sdk.AdjustConfig;
import com.oppwa.mobile.connect.provider.Transaction;

/* loaded from: classes4.dex */
public class AmazonPayTransactionResponse implements TransactionResponse {

    /* renamed from: a, reason: collision with root package name */
    @c("additionalAttributes")
    private AdditionalAttributes f39865a;

    /* renamed from: b, reason: collision with root package name */
    private Redirect f39866b;

    public static class AdditionalAttributes {
        private String connectorId;

        @c(Transaction.KLARNA_INLINE_INITIAL_TRANSACTION_ID)
        public String getConnectorId() {
            return this.connectorId;
        }
    }

    public static class ChargeAmount {
        private String amount;
        private String currencyCode;
    }

    public static class ConnectorId {

        @c("createCheckoutSessionConfig")
        private CreateCheckoutSessionConfig createCheckoutSessionConfig;

        @c("ledgerCurrency")
        private String ledgerCurrency;

        @c("merchantId")
        private String merchantId;

        @c("placement")
        private String placement;

        @c("productType")
        private String productType;

        @c(AdjustConfig.ENVIRONMENT_SANDBOX)
        private boolean sandbox;

        public CreateCheckoutSessionConfig getCreateCheckoutSessionConfig() {
            return this.createCheckoutSessionConfig;
        }

        public String getLedgerCurrency() {
            return this.ledgerCurrency;
        }

        public String getMerchantId() {
            return this.merchantId;
        }

        public String getPlacement() {
            return this.placement;
        }

        public String getProductType() {
            return this.productType;
        }

        public boolean isSandbox() {
            return this.sandbox;
        }
    }

    public static class CreateCheckoutSessionConfig {

        @c("payloadJSON")
        private String payloadJSON;

        @c("publicKeyId")
        private String publicKeyId;

        @c(AdjustConfig.ENVIRONMENT_SANDBOX)
        private boolean sandbox;

        @c("signature")
        private String signature;

        public String getPayloadJSON() {
            return this.payloadJSON;
        }
    }

    public static class PayloadJSON {

        @c("checkoutSessionId")
        private String checkoutSessionId;
        private PaymentDetails paymentDetails;
        private String storeId;
        private WebCheckoutDetails webCheckoutDetails;

        public String getCheckoutSessionId() {
            return this.checkoutSessionId;
        }
    }

    public static class PaymentDetails {
        private boolean allowOvercharge;
        private boolean canHandlePendingAuthorization;
        private ChargeAmount chargeAmount;
        private boolean extendExpiration;
        private String paymentIntent;
    }

    public static class Redirect {

        /* renamed from: a, reason: collision with root package name */
        private String f39867a;

        /* renamed from: b, reason: collision with root package name */
        private String f39868b;

        public String getShortUrl() {
            return this.f39868b;
        }

        public String getUrl() {
            return this.f39867a;
        }
    }

    public static class WebCheckoutDetails {
        private String checkoutCancelUrl;
        private String checkoutReviewReturnUrl;
    }

    public AdditionalAttributes getAdditionalAttributes() {
        return this.f39865a;
    }

    public Redirect getRedirect() {
        return this.f39866b;
    }
}
