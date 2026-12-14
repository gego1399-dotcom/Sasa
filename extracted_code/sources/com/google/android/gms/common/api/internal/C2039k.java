package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.BaseGmsClient;

/* renamed from: com.google.android.gms.common.api.internal.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2039k implements BaseGmsClient.SignOutCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2040l f28887a;

    public C2039k(C2040l c2040l) {
        this.f28887a = c2040l;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.SignOutCallbacks
    public final void onSignOutComplete() {
        this.f28887a.f28888A.n.post(new RunnableC2038j(this));
    }
}
