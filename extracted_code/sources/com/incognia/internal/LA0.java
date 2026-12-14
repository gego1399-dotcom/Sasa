package com.incognia.internal;

/* loaded from: classes.dex */
public final class LA0 {

    /* renamed from: W, reason: collision with root package name */
    public final long f35838W;

    /* renamed from: b, reason: collision with root package name */
    public final long f35839b;

    public LA0(long j10, long j11) {
        this.f35839b = j10;
        this.f35838W = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LA0)) {
            return false;
        }
        LA0 la0 = (LA0) obj;
        return this.f35839b == la0.f35839b && this.f35838W == la0.f35838W;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35838W) + (Long.hashCode(this.f35839b) * 31);
    }
}
