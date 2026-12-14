package com.braze.requests.framework.queue;

import com.braze.requests.m;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g extends com.braze.requests.framework.b {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f25058k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.braze.dispatch.h dispatchDataProvider) {
        super(m.m, dispatchDataProvider);
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
        this.f25058k = true;
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10) {
        c(j10);
    }

    @Override // com.braze.requests.framework.b
    public final boolean c() {
        return this.f25058k;
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10, com.braze.requests.framework.h requestInfo, com.braze.models.response.a apiResponse) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(apiResponse, "apiResponse");
        super.a(j10, requestInfo, apiResponse);
        requestInfo.a(j10, com.braze.requests.framework.i.f25055e);
    }
}
