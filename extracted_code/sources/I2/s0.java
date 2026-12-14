package I2;

/* loaded from: classes3.dex */
public final class s0 {

    /* renamed from: c, reason: collision with root package name */
    public static final s0 f7349c = new s0(0, false);

    /* renamed from: a, reason: collision with root package name */
    public final int f7350a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7351b;

    public s0(int i10, boolean z5) {
        this.f7350a = i10;
        this.f7351b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s0.class != obj.getClass()) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f7350a == s0Var.f7350a && this.f7351b == s0Var.f7351b;
    }

    public final int hashCode() {
        return (this.f7350a << 1) + (this.f7351b ? 1 : 0);
    }
}
