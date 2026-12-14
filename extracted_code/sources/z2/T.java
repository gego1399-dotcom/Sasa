package z2;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final S f58812a;

    /* renamed from: b, reason: collision with root package name */
    public final hd.J f58813b;

    static {
        C2.P.L(0);
        C2.P.L(1);
    }

    public T(S s6, int i10) {
        this(s6, hd.J.H(Integer.valueOf(i10)));
    }

    public final int a() {
        return this.f58812a.f58809c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && T.class == obj.getClass()) {
            T t9 = (T) obj;
            if (this.f58812a.equals(t9.f58812a) && this.f58813b.equals(t9.f58813b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f58813b.hashCode() * 31) + this.f58812a.hashCode();
    }

    public T(S s6, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= s6.f58807a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f58812a = s6;
        this.f58813b = hd.J.D(list);
    }
}
