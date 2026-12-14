package com.incognia.internal;

/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: W, reason: collision with root package name */
    public final long f38042W;

    /* renamed from: b, reason: collision with root package name */
    public final int f38043b;

    public s0(int i10, long j10) {
        this.f38043b = i10;
        this.f38042W = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f38043b == s0Var.f38043b && this.f38042W == s0Var.f38042W;
    }

    public final int hashCode() {
        return Long.hashCode(this.f38042W) + (Integer.hashCode(this.f38043b) * 31);
    }
}
