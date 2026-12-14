package qb;

import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f54361a;

    /* renamed from: b, reason: collision with root package name */
    public final long f54362b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f54363c;

    public b(long j10, long j11, Set set) {
        this.f54361a = j10;
        this.f54362b = j11;
        this.f54363c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f54361a == bVar.f54361a && this.f54362b == bVar.f54362b && this.f54363c.equals(bVar.f54363c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f54361a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f54362b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f54363c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f54361a + ", maxAllowedDelay=" + this.f54362b + ", flags=" + this.f54363c + "}";
    }
}
