package com.google.android.gms.common.api;

import Fb.h;
import Fb.k;
import Fb.l;
import android.util.Log;

/* loaded from: classes3.dex */
public abstract class ResultCallbacks<R extends k> implements l {
    public abstract void a();

    public abstract void onFailure(Status status);

    @Override // Fb.l
    public final void onResult(R r5) {
        Status status = r5.getStatus();
        if (status.f()) {
            a();
            return;
        }
        onFailure(status);
        if (r5 instanceof h) {
            try {
                ((h) r5).release();
            } catch (RuntimeException e10) {
                Log.w("ResultCallbacks", "Unable to release ".concat(String.valueOf(r5)), e10);
            }
        }
    }
}
