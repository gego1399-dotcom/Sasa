package z2;

/* renamed from: z2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5384j {

    /* renamed from: c, reason: collision with root package name */
    public static final C5384j f58896c = new C5384j(new Z());

    /* renamed from: a, reason: collision with root package name */
    public final int f58897a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f58898b = 0;

    static {
        C2.P.L(0);
        C2.P.L(1);
        C2.P.L(2);
        C2.P.L(3);
    }

    public C5384j(Z z5) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5384j)) {
            return false;
        }
        C5384j c5384j = (C5384j) obj;
        return this.f58897a == c5384j.f58897a && this.f58898b == c5384j.f58898b;
    }

    public final int hashCode() {
        return (((16337 + this.f58897a) * 31) + this.f58898b) * 31;
    }
}
