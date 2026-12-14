package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class oMh extends Exception {

    /* renamed from: W, reason: collision with root package name */
    public final String f37798W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37799b;

    public oMh() {
        super("Failed to generate request token.");
        this.f37799b = "Failed to generate request token.";
        this.f37798W = "Failed to generate request token.";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oMh) && Intrinsics.areEqual(this.f37798W, ((oMh) obj).f37798W);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f37799b;
    }

    public final int hashCode() {
        return this.f37798W.hashCode();
    }
}
