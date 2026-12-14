package com.google.android.gms.wallet;

import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import o2.C4479d;
import uc.C4920c;
import uc.h;

/* loaded from: classes3.dex */
public class PaymentsClient extends GoogleApi<C4920c> {
    public final Task c(IsReadyToPayRequest isReadyToPayRequest) {
        return doRead(TaskApiCall.builder().setMethodKey(23705).run(new C4479d(19, isReadyToPayRequest)).build());
    }

    public final Task d(PaymentDataRequest paymentDataRequest) {
        return doWrite(TaskApiCall.builder().run(new C4479d(20, paymentDataRequest)).setFeatures(h.f55473a).setAutoResolveMissingFeatures(true).setMethodKey(23707).build());
    }
}
