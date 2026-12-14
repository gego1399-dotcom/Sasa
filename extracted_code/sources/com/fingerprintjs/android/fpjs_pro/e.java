package com.fingerprintjs.android.fpjs_pro;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final double f26909a;

    public e(double d7) {
        this.f26909a = d7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Double.compare(this.f26909a, ((e) obj).f26909a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f26909a);
    }

    public final String toString() {
        return "ConfidenceScore(score=" + this.f26909a + ")";
    }
}
