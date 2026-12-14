package com.oppwa.mobile.connect.checkout.meta;

import androidx.lifecycle.G;
import com.oppwa.mobile.connect.checkout.dialog.TransactionResult;

/* loaded from: classes4.dex */
public class TransactionResultLiveData extends G {

    /* renamed from: b, reason: collision with root package name */
    private static TransactionResultLiveData f39359b;

    /* renamed from: a, reason: collision with root package name */
    private TransactionResult f39360a;

    private TransactionResultLiveData() {
    }

    public static TransactionResultLiveData getInstance() {
        if (f39359b == null) {
            f39359b = new TransactionResultLiveData();
        }
        return f39359b;
    }

    @Override // androidx.lifecycle.G
    public void onActive() {
        super.onActive();
        TransactionResult transactionResult = this.f39360a;
        if (transactionResult != null) {
            postValue(transactionResult);
        }
    }

    @Override // androidx.lifecycle.G
    public void postValue(TransactionResult transactionResult) {
        super.postValue((Object) transactionResult);
        this.f39360a = transactionResult;
    }
}
