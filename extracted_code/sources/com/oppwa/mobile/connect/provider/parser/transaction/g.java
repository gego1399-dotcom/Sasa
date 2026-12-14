package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.provider.model.response.transaction.KlarnaTransactionResponse;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
class g extends a<KlarnaTransactionResponse> {
    @Override // com.oppwa.mobile.connect.provider.parser.transaction.a
    public void a(KlarnaTransactionResponse klarnaTransactionResponse, Transaction transaction) {
        final Map<String, String> brandSpecificInfo = transaction.getBrandSpecificInfo();
        final int i10 = 0;
        Optional.ofNullable(klarnaTransactionResponse.getClientToken()).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.provider.parser.transaction.o
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        brandSpecificInfo.put("clientToken", (String) obj);
                        break;
                    case 1:
                        brandSpecificInfo.put("callbackUrl", (String) obj);
                        break;
                    case 2:
                        brandSpecificInfo.put("failureCallbackUrl", (String) obj);
                        break;
                    default:
                        brandSpecificInfo.put(Transaction.KLARNA_INLINE_INITIAL_TRANSACTION_ID, (String) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        Optional.ofNullable(klarnaTransactionResponse.getCallbackUrl()).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.provider.parser.transaction.o
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        brandSpecificInfo.put("clientToken", (String) obj);
                        break;
                    case 1:
                        brandSpecificInfo.put("callbackUrl", (String) obj);
                        break;
                    case 2:
                        brandSpecificInfo.put("failureCallbackUrl", (String) obj);
                        break;
                    default:
                        brandSpecificInfo.put(Transaction.KLARNA_INLINE_INITIAL_TRANSACTION_ID, (String) obj);
                        break;
                }
            }
        });
        final int i12 = 2;
        Optional.ofNullable(klarnaTransactionResponse.getFailureCallbackUrl()).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.provider.parser.transaction.o
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        brandSpecificInfo.put("clientToken", (String) obj);
                        break;
                    case 1:
                        brandSpecificInfo.put("callbackUrl", (String) obj);
                        break;
                    case 2:
                        brandSpecificInfo.put("failureCallbackUrl", (String) obj);
                        break;
                    default:
                        brandSpecificInfo.put(Transaction.KLARNA_INLINE_INITIAL_TRANSACTION_ID, (String) obj);
                        break;
                }
            }
        });
        final int i13 = 3;
        Optional.ofNullable(klarnaTransactionResponse.getAdditionalAttributes()).map(new k(5)).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.provider.parser.transaction.o
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i13) {
                    case 0:
                        brandSpecificInfo.put("clientToken", (String) obj);
                        break;
                    case 1:
                        brandSpecificInfo.put("callbackUrl", (String) obj);
                        break;
                    case 2:
                        brandSpecificInfo.put("failureCallbackUrl", (String) obj);
                        break;
                    default:
                        brandSpecificInfo.put(Transaction.KLARNA_INLINE_INITIAL_TRANSACTION_ID, (String) obj);
                        break;
                }
            }
        });
        transaction.setTransactionType(TransactionType.ASYNC);
    }
}
