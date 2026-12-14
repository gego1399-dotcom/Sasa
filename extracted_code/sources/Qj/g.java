package Qj;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: d, reason: collision with root package name */
    public static final g f12964d = new g(1, 0, 1);

    @Override // Qj.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        if (isEmpty() && ((g) obj).isEmpty()) {
            return true;
        }
        g gVar = (g) obj;
        return this.f12957a == gVar.f12957a && this.f12958b == gVar.f12958b;
    }

    public final boolean f(int i10) {
        return this.f12957a <= i10 && i10 <= this.f12958b;
    }

    @Override // Qj.e
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f12957a * 31) + this.f12958b;
    }

    @Override // Qj.e
    public final boolean isEmpty() {
        return this.f12957a > this.f12958b;
    }

    @Override // Qj.e
    public final String toString() {
        return this.f12957a + ".." + this.f12958b;
    }
}
