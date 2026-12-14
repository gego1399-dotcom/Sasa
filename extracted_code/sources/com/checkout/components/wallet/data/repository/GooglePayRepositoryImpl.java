package com.checkout.components.wallet.data.repository;

import B.Z0;
import android.content.Context;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.wallet.common.EnvironmentMapper;
import com.checkout.components.wallet.domain.repository.GooglePayRepository;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.PaymentsClient;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uc.C4920c;
import uc.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u0010"}, d2 = {"Lcom/checkout/components/wallet/data/repository/GooglePayRepositoryImpl;", "Lcom/checkout/components/wallet/domain/repository/GooglePayRepository;", "<init>", "()V", "createPaymentsClient", "Lcom/google/android/gms/wallet/PaymentsClient;", "context", "Landroid/content/Context;", SentryBaseEvent.JsonKeys.ENVIRONMENT, "Lcom/checkout/components/interfaces/Environment;", "createPaymentDataRequest", "Lcom/google/android/gms/wallet/PaymentDataRequest;", "json", "", "createIsReadyToPayRequest", "Lcom/google/android/gms/wallet/IsReadyToPayRequest;", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GooglePayRepositoryImpl implements GooglePayRepository {
    public static final int $stable = 0;

    @Override // com.checkout.components.wallet.domain.repository.GooglePayRepository
    public final IsReadyToPayRequest createIsReadyToPayRequest(String json) {
        Intrinsics.d(json, "json");
        return IsReadyToPayRequest.f(json);
    }

    @Override // com.checkout.components.wallet.domain.repository.GooglePayRepository
    public final PaymentDataRequest createPaymentDataRequest(String json) {
        Intrinsics.d(json, "json");
        return PaymentDataRequest.f(json);
    }

    @Override // com.checkout.components.wallet.domain.repository.GooglePayRepository
    public final PaymentsClient createPaymentsClient(Context context, Environment environment) {
        Intrinsics.d(context, "context");
        Intrinsics.d(environment, "environment");
        Z0 z02 = new Z0(5);
        z02.f(EnvironmentMapper.INSTANCE.mapToWalletEnvironment$wallet_standardRelease(environment));
        return new PaymentsClient(context, d.f55462a, new C4920c(z02), GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
