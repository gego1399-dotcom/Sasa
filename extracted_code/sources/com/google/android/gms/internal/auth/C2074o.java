package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* renamed from: com.google.android.gms.internal.auth.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2074o implements ProxyApi.SpatulaHeaderResult {

    /* renamed from: a, reason: collision with root package name */
    public final Status f29419a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29420b;

    public C2074o(Status status) {
        this.f29419a = (Status) Preconditions.checkNotNull(status);
        this.f29420b = "";
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyApi.SpatulaHeaderResult
    public final String getSpatulaHeader() {
        return this.f29420b;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f29419a;
    }

    public C2074o(String str) {
        this.f29420b = (String) Preconditions.checkNotNull(str);
        this.f29419a = Status.RESULT_SUCCESS;
    }
}
