package com.google.android.gms.common.api.internal;

import Fb.k;
import com.google.android.gms.common.api.PendingResult;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class OptionalPendingResultImpl<R extends Fb.k> extends Fb.g {

    /* renamed from: a, reason: collision with root package name */
    public final BasePendingResult f28850a;

    public OptionalPendingResultImpl(BasePendingResult basePendingResult) {
        this.f28850a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final Fb.k a() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return this.f28850a.a();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void addStatusListener(PendingResult.StatusListener statusListener) {
        this.f28850a.addStatusListener(statusListener);
    }
}
