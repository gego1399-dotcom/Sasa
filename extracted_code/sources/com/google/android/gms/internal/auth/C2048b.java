package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AccountType;

/* renamed from: com.google.android.gms.internal.auth.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2048b implements Fb.k {

    /* renamed from: a, reason: collision with root package name */
    public final Status f29396a;

    static {
        new Account("DUMMY_NAME", AccountType.GOOGLE);
    }

    public C2048b(Status status) {
        this.f29396a = status;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f29396a;
    }
}
