package com.braze.models.response;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f24921a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24922b;

    public j(int i10, int i11) {
        this.f24921a = i10;
        this.f24922b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f24921a == jVar.f24921a && this.f24922b == jVar.f24922b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24922b) + (Integer.hashCode(this.f24921a) * 31);
    }

    public final String toString() {
        return j0.f.e(this.f24921a, this.f24922b, "RateLimitEndpointConfig(capacity=", ", refillRate=", ")");
    }
}
