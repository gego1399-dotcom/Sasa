package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.provider.model.response.transaction.AfterpayPacificTransactionResponse;
import java.util.Map;
import java.util.Optional;

/* loaded from: classes4.dex */
class b extends a<AfterpayPacificTransactionResponse> {
    @Override // com.oppwa.mobile.connect.provider.parser.transaction.a
    public void a(AfterpayPacificTransactionResponse afterpayPacificTransactionResponse, Transaction transaction) {
        Optional.ofNullable(afterpayPacificTransactionResponse.getAdditionalAttributes()).ifPresent(new n(0, transaction));
        transaction.setTransactionType(TransactionType.ASYNC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Transaction transaction, AfterpayPacificTransactionResponse.AdditionalAttributes additionalAttributes) {
        Map<String, String> brandSpecificInfo = transaction.getBrandSpecificInfo();
        brandSpecificInfo.put(Transaction.AFTERPAY_PACIFIC_REDIRECT_URL, additionalAttributes.getRedirectCheckoutUrl());
        brandSpecificInfo.put("callbackUrl", additionalAttributes.getCallbackUrl());
        brandSpecificInfo.put("failureCallbackUrl", additionalAttributes.getFailureCallbackUrl());
    }
}
