package com.oppwa.mobile.connect.provider.model.response.transaction;

/* loaded from: classes4.dex */
public class AfterpayPacificTransactionResponse implements TransactionResponse {
    private AdditionalAttributes additionalAttributes;

    public static class AdditionalAttributes {
        private String callbackUrl;
        private String failureCallbackUrl;
        private String redirectCheckoutUrl;

        public String getCallbackUrl() {
            return this.callbackUrl;
        }

        public String getFailureCallbackUrl() {
            return this.failureCallbackUrl;
        }

        public String getRedirectCheckoutUrl() {
            return this.redirectCheckoutUrl;
        }
    }

    public AdditionalAttributes getAdditionalAttributes() {
        return this.additionalAttributes;
    }
}
