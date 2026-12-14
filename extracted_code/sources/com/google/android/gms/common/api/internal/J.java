package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final int f28821a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectionResult f28822b;

    public J(ConnectionResult connectionResult, int i10) {
        Preconditions.checkNotNull(connectionResult);
        this.f28822b = connectionResult;
        this.f28821a = i10;
    }

    public final int a() {
        return this.f28821a;
    }

    public final ConnectionResult b() {
        return this.f28822b;
    }
}
