package com.google.android.gms.common.api;

import Fb.g;
import Fb.k;
import Fb.n;
import Fb.o;
import com.google.android.gms.common.api.internal.OptionalPendingResultImpl;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class PendingResults {
    public static <R extends k> PendingResult<R> immediateFailedResult(R r5, GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(r5, "Result must not be null");
        Preconditions.checkArgument(!r5.getStatus().f(), "Status code must not be SUCCESS");
        n nVar = new n(r5, googleApiClient);
        nVar.setResult(r5);
        return nVar;
    }

    public static <R extends k> g immediatePendingResult(R r5, GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(r5, "Result must not be null");
        o oVar = new o(googleApiClient);
        oVar.setResult(r5);
        return new OptionalPendingResultImpl(oVar);
    }

    public static PendingResult<Status> immediatePendingResult(Status status, GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(status, "Result must not be null");
        StatusPendingResult statusPendingResult = new StatusPendingResult(googleApiClient);
        statusPendingResult.setResult(status);
        return statusPendingResult;
    }
}
