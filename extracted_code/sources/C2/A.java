package C2;

import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: c, reason: collision with root package name */
    public static final A f2233c = new A(-1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f2234a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2235b;

    static {
        new A(0, 0);
        P.L(0);
        P.L(1);
    }

    public A(int i10, int i11) {
        P4.y.k((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f2234a = i10;
        this.f2235b = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof A) {
            A a2 = (A) obj;
            if (this.f2234a == a2.f2234a && this.f2235b == a2.f2235b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f2234a;
        return ((i10 >>> 16) | (i10 << 16)) ^ this.f2235b;
    }

    public final String toString() {
        return this.f2234a + Param.f34045X + this.f2235b;
    }
}
