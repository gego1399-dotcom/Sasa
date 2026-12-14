package com.braze.requests.framework.queue;

import com.braze.requests.m;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h extends com.braze.requests.framework.b {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f25059k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(com.braze.dispatch.h dispatchDataProvider) {
        super(m.n, dispatchDataProvider);
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
        this.f25059k = true;
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10) {
    }

    @Override // com.braze.requests.framework.b
    public final boolean c() {
        return this.f25059k;
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10, com.braze.requests.framework.h requestInfo, com.braze.models.response.a apiResponse) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(apiResponse, "apiResponse");
        super.a(j10, requestInfo, apiResponse);
        requestInfo.a(j10, com.braze.requests.framework.i.f25055e);
    }
}
