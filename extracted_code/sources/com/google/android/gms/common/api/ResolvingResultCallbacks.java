package com.google.android.gms.common.api;

import Fb.k;
import android.content.IntentSender;
import android.util.Log;

/* loaded from: classes3.dex */
public abstract class ResolvingResultCallbacks<R extends k> extends ResultCallbacks<R> {
    public abstract void b();

    @Override // com.google.android.gms.common.api.ResultCallbacks
    public final void onFailure(Status status) {
        if (status.f28745c == null) {
            b();
            return;
        }
        try {
            status.R(null, 0);
        } catch (IntentSender.SendIntentException e10) {
            Log.e("ResolvingResultCallback", "Failed to start resolution", e10);
            new Status(8, null, null, null);
            b();
        }
    }
}
