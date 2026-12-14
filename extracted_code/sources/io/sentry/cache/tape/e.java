package io.sentry.cache.tape;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class e implements Iterable, Closeable {
    public final List R() {
        int min = Math.min(size(), size());
        ArrayList arrayList = new ArrayList(min);
        Iterator it = iterator();
        for (int i10 = 0; i10 < min; i10++) {
            arrayList.add(it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public abstract void c0(int i10);

    public void clear() {
        c0(size());
    }

    public abstract void f(Comparable comparable);

    public abstract int size();

    public void x0() {
    }
}
