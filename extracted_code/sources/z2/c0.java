package z2;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f58876d = new c0(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f58877a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58878b;

    /* renamed from: c, reason: collision with root package name */
    public final float f58879c;

    static {
        C2.P.L(0);
        C2.P.L(1);
        C2.P.L(3);
    }

    public c0(int i10, int i11) {
        this(1.0f, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f58877a == c0Var.f58877a && this.f58878b == c0Var.f58878b && this.f58879c == c0Var.f58879c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f58879c) + ((((217 + this.f58877a) * 31) + this.f58878b) * 31);
    }

    public c0(float f6, int i10, int i11) {
        this.f58877a = i10;
        this.f58878b = i11;
        this.f58879c = f6;
    }
}
