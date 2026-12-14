package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.model.response.transaction.AfterpayPacificTransactionResponse;
import com.oppwa.mobile.connect.provider.model.response.transaction.CashAppPayTransactionResponse;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class n implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39887a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Transaction f39888b;

    public /* synthetic */ n(int i10, Transaction transaction) {
        this.f39887a = i10;
        this.f39888b = transaction;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39887a) {
            case 0:
                b.a(this.f39888b, (AfterpayPacificTransactionResponse.AdditionalAttributes) obj);
                break;
            case 1:
                d.a(this.f39888b, (String) obj);
                break;
            default:
                e.a(this.f39888b, (CashAppPayTransactionResponse.AdditionalAttributes) obj);
                break;
        }
    }
}
