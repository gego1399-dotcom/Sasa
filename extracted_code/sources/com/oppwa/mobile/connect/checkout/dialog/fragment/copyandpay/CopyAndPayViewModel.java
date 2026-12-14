package com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.J;
import androidx.lifecycle.f0;

/* loaded from: classes4.dex */
public class CopyAndPayViewModel extends f0 {

    /* renamed from: a, reason: collision with root package name */
    private final J f39147a;

    /* renamed from: b, reason: collision with root package name */
    private final d f39148b;

    public CopyAndPayViewModel(Context context, Bundle bundle) {
        J j10 = new J();
        this.f39147a = j10;
        this.f39148b = new d(context, bundle, j10);
    }

    public J getResultLiveData() {
        return this.f39147a;
    }

    public d getWebViewLiveData() {
        return this.f39148b;
    }

    public void setResult(Bundle bundle) {
        this.f39147a.postValue(bundle);
    }
}
