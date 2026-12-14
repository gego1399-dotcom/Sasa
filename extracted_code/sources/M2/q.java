package M2;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f10125a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10126b;

    public q(long j10, long j11) {
        this.f10125a = j10;
        this.f10126b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            q qVar = (q) obj;
            if (this.f10125a == qVar.f10125a && this.f10126b == qVar.f10126b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f10125a) * 31) + ((int) this.f10126b);
    }
}
