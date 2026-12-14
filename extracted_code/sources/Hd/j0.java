package hd;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class j0 extends k0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f46294a = new j0();

    private Object readResolve() {
        return f46294a;
    }

    @Override // hd.k0
    public final k0 a() {
        return u0.f46349a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
