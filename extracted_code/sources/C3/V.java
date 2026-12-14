package c3;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final int f23321a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f23322b;

    public V(int i10, boolean z5) {
        this.f23321a = i10;
        this.f23322b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || V.class != obj.getClass()) {
            return false;
        }
        V v10 = (V) obj;
        return this.f23321a == v10.f23321a && this.f23322b == v10.f23322b;
    }

    public final int hashCode() {
        return (this.f23321a * 31) + (this.f23322b ? 1 : 0);
    }
}
