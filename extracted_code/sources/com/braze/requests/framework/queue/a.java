package com.braze.requests.framework.queue;

import com.braze.requests.m;
import com.braze.requests.n;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a extends com.braze.requests.framework.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.braze.dispatch.h dispatchDataProvider) {
        super(m.f25067d, dispatchDataProvider);
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10) {
        c(j10);
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10, com.braze.requests.framework.h requestInfo, com.braze.models.response.g apiResponse) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(apiResponse, "apiResponse");
        super.a(j10, requestInfo, apiResponse);
        Long l10 = apiResponse.f24890b;
        if (l10 != null) {
            requestInfo.f25044b = l10.longValue() + j10;
            requestInfo.a(j10, com.braze.requests.framework.i.f25052b);
            n nVar = requestInfo.f25043a;
            com.braze.requests.e eVar = nVar instanceof com.braze.requests.e ? (com.braze.requests.e) nVar : null;
            if (eVar != null) {
                eVar.f25006l = requestInfo.f25050h;
            }
        }
    }
}
