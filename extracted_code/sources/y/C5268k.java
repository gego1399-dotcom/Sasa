package y;

/* renamed from: y.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5268k {

    /* renamed from: a, reason: collision with root package name */
    public final long f57930a;

    public /* synthetic */ C5268k(long j10) {
        this.f57930a = j10;
    }

    public static long a(int i10, int i11) {
        return (i11 & 4294967295L) | (i10 << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5268k) {
            return this.f57930a == ((C5268k) obj).f57930a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f57930a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        long j10 = this.f57930a;
        sb2.append((int) (j10 >> 32));
        sb2.append(", ");
        return j0.f.j(sb2, (int) (j10 & 4294967295L), ')');
    }
}
