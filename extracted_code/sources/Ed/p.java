package ed;

import Rh.C;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f44057a;

    /* renamed from: b, reason: collision with root package name */
    public final long f44058b;

    public p(int i10, long j10) {
        this.f44057a = i10;
        this.f44058b = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f44057a == pVar.f44057a && this.f44058b == pVar.f44058b;
    }

    public final int hashCode() {
        long j10 = this.f44058b;
        return ((int) ((j10 >>> 32) ^ j10)) ^ ((this.f44057a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f44057a);
        sb2.append(", eventTimestamp=");
        return C.l(this.f44058b, "}", sb2);
    }
}
