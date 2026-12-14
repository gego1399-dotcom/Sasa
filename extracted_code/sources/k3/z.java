package k3;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: c, reason: collision with root package name */
    public static final z f50524c = new z(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f50525a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50526b;

    public z(long j10, long j11) {
        this.f50525a = j10;
        this.f50526b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z.class == obj.getClass()) {
            z zVar = (z) obj;
            if (this.f50525a == zVar.f50525a && this.f50526b == zVar.f50526b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f50525a) * 31) + ((int) this.f50526b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[timeUs=");
        sb2.append(this.f50525a);
        sb2.append(", position=");
        return Rh.C.l(this.f50526b, "]", sb2);
    }
}
