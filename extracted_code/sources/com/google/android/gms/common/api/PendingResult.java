package com.google.android.gms.common.api;

import Fb.k;

/* loaded from: classes3.dex */
public abstract class PendingResult<R extends k> {

    public interface StatusListener {
        void onComplete(Status status);
    }

    public abstract k a();

    public void addStatusListener(StatusListener statusListener) {
        throw new UnsupportedOperationException();
    }
}
