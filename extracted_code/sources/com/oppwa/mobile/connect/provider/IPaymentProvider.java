package com.oppwa.mobile.connect.provider;

import android.content.Context;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CheckoutData;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.listener.BinInfoListener;
import com.oppwa.mobile.connect.provider.listener.ResponseListener;

/* loaded from: classes4.dex */
public interface IPaymentProvider {
    Context getContext();

    Connect.ProviderMode getProviderMode();

    void registerTransaction(Transaction transaction, ITransactionListener iTransactionListener);

    void requestBinInfo(String str, String str2, BinInfoListener binInfoListener);

    void requestBrandsValidation(String str, String[] strArr, ITransactionListener iTransactionListener) throws PaymentException;

    void requestCheckoutData(String str, ResponseListener<CheckoutData> responseListener);

    void requestCheckoutInfo(String str, ITransactionListener iTransactionListener) throws PaymentException;

    @Deprecated
    void requestIdealBanks(String str, IdealBanksListener idealBanksListener) throws PaymentException;

    void requestImages(String[] strArr, ITransactionListener iTransactionListener) throws PaymentException;

    void sendTransaction(Transaction transaction, String str, ITransactionListener iTransactionListener) throws PaymentException;

    void setProviderMode(Connect.ProviderMode providerMode);

    void submitTransaction(Transaction transaction, ITransactionListener iTransactionListener);
}
