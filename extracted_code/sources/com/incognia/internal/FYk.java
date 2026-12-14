package com.incognia.internal;

/* loaded from: classes.dex */
public final class FYk {

    /* renamed from: W, reason: collision with root package name */
    public final boolean f35500W;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f35501b;

    /* renamed from: f9, reason: collision with root package name */
    public final boolean f35502f9;

    public FYk(boolean z5, boolean z6, boolean z10) {
        this.f35501b = z5;
        this.f35500W = z6;
        this.f35502f9 = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FYk)) {
            return false;
        }
        FYk fYk = (FYk) obj;
        return this.f35501b == fYk.f35501b && this.f35500W == fYk.f35500W && this.f35502f9 == fYk.f35502f9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public final int hashCode() {
        boolean z5 = this.f35501b;
        ?? r02 = z5;
        if (z5) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        ?? r22 = this.f35500W;
        int i11 = r22;
        if (r22 != 0) {
            i11 = 1;
        }
        int i12 = (i10 + i11) * 31;
        boolean z6 = this.f35502f9;
        return i12 + (z6 ? 1 : z6 ? 1 : 0);
    }
}
