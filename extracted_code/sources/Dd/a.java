package Dd;

import Rh.C;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f3531a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3532b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3533c;

    public a(long j10, long j11, long j12) {
        this.f3531a = j10;
        this.f3532b = j11;
        this.f3533c = j12;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3531a == aVar.f3531a && this.f3532b == aVar.f3532b && this.f3533c == aVar.f3533c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f3531a;
        long j11 = this.f3532b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f3533c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f3531a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f3532b);
        sb2.append(", uptimeMillis=");
        return C.l(this.f3533c, "}", sb2);
    }
}
