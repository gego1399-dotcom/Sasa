package Qj;

/* loaded from: classes4.dex */
public final class j extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final j f12972d = new j(1, 0);

    public j(long j10, long j11) {
        super(j10, j11, 1L);
    }

    @Override // Qj.h
    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (isEmpty() && ((j) obj).isEmpty()) {
            return true;
        }
        j jVar = (j) obj;
        return this.f12965a == jVar.f12965a && this.f12966b == jVar.f12966b;
    }

    @Override // Qj.h
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = this.f12965a;
        long j11 = 31 * (j10 ^ (j10 >>> 32));
        long j12 = this.f12966b;
        return (int) (j11 + (j12 ^ (j12 >>> 32)));
    }

    @Override // Qj.h
    public final boolean isEmpty() {
        return this.f12965a > this.f12966b;
    }

    @Override // Qj.h
    public final String toString() {
        return this.f12965a + ".." + this.f12966b;
    }
}
