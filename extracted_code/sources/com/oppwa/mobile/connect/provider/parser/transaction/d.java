package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.provider.model.response.transaction.BancontactLinkTransactionResponse;
import com.oppwa.mobile.connect.provider.model.response.transaction.Redirect;
import java.util.List;
import java.util.Optional;

/* loaded from: classes4.dex */
class d extends a<BancontactLinkTransactionResponse> {
    @Override // com.oppwa.mobile.connect.provider.parser.transaction.a
    public void a(BancontactLinkTransactionResponse bancontactLinkTransactionResponse, Transaction transaction) {
        int i10 = 1;
        Optional.ofNullable(bancontactLinkTransactionResponse.getRedirect()).map(new k(2)).map(new l(this, i10)).ifPresent(new n(i10, transaction));
        transaction.setTransactionType(TransactionType.ASYNC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Transaction transaction, String str) {
        transaction.getBrandSpecificInfo().put(Transaction.BANCONTACT_LINK_APP_SCHEME_URL_KEY, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(List<Redirect.Parameter> list) {
        int i10 = 1;
        return (String) list.stream().filter(new j(i10)).findFirst().map(new k(i10)).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Redirect.Parameter parameter) {
        return Transaction.BANCONTACT_LINK_APP_SCHEME_URL_KEY.equals(parameter.getName());
    }
}
