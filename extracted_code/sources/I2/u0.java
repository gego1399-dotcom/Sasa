package I2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: b, reason: collision with root package name */
    public static final u0 f7363b;

    /* renamed from: a, reason: collision with root package name */
    public final hd.S f7364a;

    static {
        Fi.N n = new Fi.N(5, (char) 0);
        n.f5207b = hd.S.z(2, 1, 5);
        f7363b = new u0(n);
    }

    public u0(Fi.N n) {
        this.f7364a = (hd.S) n.f5207b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u0) && this.f7364a.equals(((u0) obj).f7364a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f7364a, null, null, bool, bool, bool, bool, bool);
    }
}
