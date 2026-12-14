package hd;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class u0 extends k0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f46349a = new u0();

    private Object readResolve() {
        return f46349a;
    }

    @Override // hd.k0
    public final k0 a() {
        return j0.f46294a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
