package com.incognia.internal;

/* loaded from: classes.dex */
public final class gQi {

    /* renamed from: W, reason: collision with root package name */
    public final boolean f37270W;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f37271b;

    public gQi(boolean z5, boolean z6) {
        this.f37271b = z5;
        this.f37270W = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gQi)) {
            return false;
        }
        gQi gqi = (gQi) obj;
        return this.f37271b == gqi.f37271b && this.f37270W == gqi.f37270W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final int hashCode() {
        boolean z5 = this.f37271b;
        ?? r02 = z5;
        if (z5) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z6 = this.f37270W;
        return i10 + (z6 ? 1 : z6 ? 1 : 0);
    }
}
