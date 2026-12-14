package com.incognia.internal;

/* loaded from: classes.dex */
public final class qfn {

    /* renamed from: W, reason: collision with root package name */
    public final boolean f37949W;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f37950b;

    public qfn(boolean z5, boolean z6) {
        this.f37950b = z5;
        this.f37949W = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qfn)) {
            return false;
        }
        qfn qfnVar = (qfn) obj;
        return this.f37950b == qfnVar.f37950b && this.f37949W == qfnVar.f37949W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final int hashCode() {
        boolean z5 = this.f37950b;
        ?? r02 = z5;
        if (z5) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z6 = this.f37949W;
        return i10 + (z6 ? 1 : z6 ? 1 : 0);
    }
}
