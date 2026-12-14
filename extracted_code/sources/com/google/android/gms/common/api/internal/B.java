package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import tc.C4874j;

/* loaded from: classes.dex */
public final class B extends TaskApiCall {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskApiCall.Builder f28765d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(TaskApiCall.Builder builder, Feature[] featureArr, boolean z5, int i10) {
        super(featureArr, z5, i10);
        this.f28765d = builder;
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    public final void doExecute(Api.AnyClient anyClient, C4874j c4874j) {
        this.f28765d.f28871a.accept(anyClient, c4874j);
    }
}
