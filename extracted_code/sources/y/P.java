package y;

import java.util.List;

/* loaded from: classes3.dex */
public abstract class P {

    /* renamed from: a, reason: collision with root package name */
    public static final Object[] f57895a = new Object[0];

    /* renamed from: b, reason: collision with root package name */
    public static final C5248F f57896b = new C5248F(0);

    public static final void a(int i10, List list) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            pj.c.h("Index " + i10 + " is out of bounds. The list has " + size + " elements.");
            throw null;
        }
    }

    public static final void b(int i10, int i11, List list) {
        int size = list.size();
        if (i10 > i11) {
            pj.c.f("Indices are out of order. fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
            throw null;
        }
        if (i10 < 0) {
            pj.c.h("fromIndex (" + i10 + ") is less than 0.");
            throw null;
        }
        if (i11 <= size) {
            return;
        }
        pj.c.h("toIndex (" + i11 + ") is more than than the list size (" + size + ')');
        throw null;
    }
}
