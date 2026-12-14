package com.oppwa.mobile.connect.checkout.meta;

import android.content.Context;
import android.content.Intent;
import com.afterpay.android.Afterpay;

/* loaded from: classes4.dex */
public class AfterpayPacificActivityResultContract extends j.b {
    @Override // j.b
    public Intent createIntent(Context context, String str) {
        return Afterpay.createCheckoutIntent(context, str, false);
    }

    @Override // j.b
    public Integer parseResult(int i10, Intent intent) {
        return Integer.valueOf(i10);
    }
}
