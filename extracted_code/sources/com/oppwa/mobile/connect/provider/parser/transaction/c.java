package com.oppwa.mobile.connect.provider.parser.transaction;

import android.net.Uri;
import com.adjust.sdk.Constants;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.payment.amazonpay.AmazonPayPaymentParams;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.provider.model.response.transaction.AmazonPayTransactionResponse;
import io.sentry.SentryBaseEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/* loaded from: classes4.dex */
class c extends a<AmazonPayTransactionResponse> {

    /* renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f39878c;

    /* renamed from: d, reason: collision with root package name */
    private static final Map<String, String> f39879d;

    static {
        HashMap hashMap = new HashMap();
        f39878c = hashMap;
        HashMap hashMap2 = new HashMap();
        f39879d = hashMap2;
        hashMap.put(CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY, "www.amazon.com");
        hashMap.put("DE", "www.amazon.de");
        hashMap.put("UK", "www.amazon.co.uk");
        hashMap.put("FR", "www.amazon.fr");
        hashMap.put("IT", "www.amazon.it");
        hashMap.put("ES", "www.amazon.es");
        hashMap.put("JP", "www.amazon.co.jp");
        hashMap2.put(CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY, "/apay/checkout/initiate/NA");
        hashMap2.put("DE", "/apay/checkout/initiate/DE");
        hashMap2.put("UK", "/apay/checkout/initiate/UK");
        hashMap2.put("FR", "/apay/checkout/initiate/FR");
        hashMap2.put("IT", "/apay/checkout/initiate/IT");
        hashMap2.put("ES", "/apay/checkout/initiate/ES");
        hashMap2.put("JP", "/apay/checkout/initiate/JP");
    }

    @Override // com.oppwa.mobile.connect.provider.parser.transaction.a
    public void a(AmazonPayTransactionResponse amazonPayTransactionResponse, Transaction transaction) {
        Optional.ofNullable(amazonPayTransactionResponse.getAdditionalAttributes()).ifPresent(new m(this, transaction, 1));
        transaction.setTransactionType(TransactionType.ASYNC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Transaction transaction, AmazonPayTransactionResponse.AdditionalAttributes additionalAttributes) {
        AmazonPayPaymentParams amazonPayPaymentParams = (AmazonPayPaymentParams) transaction.getPaymentParams();
        com.google.gson.i iVar = new com.google.gson.i();
        AmazonPayTransactionResponse.ConnectorId connectorId = (AmazonPayTransactionResponse.ConnectorId) iVar.c(additionalAttributes.getConnectorId(), AmazonPayTransactionResponse.ConnectorId.class);
        HashMap hashMap = new HashMap();
        hashMap.put("merchantId", connectorId.getMerchantId());
        hashMap.put("ledgerCurrency", connectorId.getLedgerCurrency());
        hashMap.put("checkoutLanguage", amazonPayPaymentParams.getAmazonPayConfig().getRegion().getLanguageCode());
        hashMap.put("productType", connectorId.getProductType());
        hashMap.put("integrationType", "NativeMobile");
        if (Connect.ProviderMode.LIVE.equals(amazonPayPaymentParams.getProviderMode())) {
            hashMap.put(SentryBaseEvent.JsonKeys.ENVIRONMENT, "LIVE");
        } else {
            hashMap.put(SentryBaseEvent.JsonKeys.ENVIRONMENT, "SANDBOX");
        }
        if (connectorId.getCreateCheckoutSessionConfig() != null) {
            hashMap.put("amazonCheckoutSessionId", ((AmazonPayTransactionResponse.PayloadJSON) iVar.c(connectorId.getCreateCheckoutSessionConfig().getPayloadJSON(), AmazonPayTransactionResponse.PayloadJSON.class)).getCheckoutSessionId());
            hashMap.put("payloadJSON", connectorId.getCreateCheckoutSessionConfig().getPayloadJSON());
        }
        transaction.setRedirectUrl(a(hashMap, amazonPayPaymentParams.getAmazonPayConfig().getRegion().toString()));
    }

    private String a(Map<String, String> map, String str) {
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        builder.scheme(Constants.SCHEME).authority(f39878c.get(str)).path(f39879d.get(str));
        return builder.build().toString();
    }
}
