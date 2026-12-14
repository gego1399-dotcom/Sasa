package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.internal.auth.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2050c implements Fb.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29399a;

    /* renamed from: b, reason: collision with root package name */
    public final Status f29400b;

    public /* synthetic */ C2050c(Status status, int i10) {
        this.f29399a = i10;
        this.f29400b = status;
    }

    @Override // Fb.k
    public final Status getStatus() {
        switch (this.f29399a) {
        }
        return this.f29400b;
    }
}
