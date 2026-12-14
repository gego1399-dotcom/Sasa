package D2;

import z2.InterfaceC5374C;

/* loaded from: classes.dex */
public final class h implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final long f3171a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3172b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3173c;

    public h(long j10, long j11, long j12) {
        this.f3171a = j10;
        this.f3172b = j11;
        this.f3173c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3171a == hVar.f3171a && this.f3172b == hVar.f3172b && this.f3173c == hVar.f3173c;
    }

    public final int hashCode() {
        return jc.g.E(this.f3173c) + ((jc.g.E(this.f3172b) + ((jc.g.E(this.f3171a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f3171a + ", modification time=" + this.f3172b + ", timescale=" + this.f3173c;
    }
}
