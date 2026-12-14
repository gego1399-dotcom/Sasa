package l0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k0.C3998a;
import kotlin.collections.AbstractC4076f;

/* renamed from: l0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4122c extends AbstractC4076f implements List, Collection, Lj.a {
    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract AbstractC4122c n(int i10, Object obj);

    public abstract AbstractC4122c r(Object obj);

    public AbstractC4122c s(Collection collection) {
        C4125f t9 = t();
        t9.addAll(collection);
        return t9.r();
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final List subList(int i10, int i11) {
        return new C3998a(this, i10, i11);
    }

    public abstract C4125f t();

    public abstract AbstractC4122c w(C4121b c4121b);

    public abstract AbstractC4122c x(int i10);

    public abstract AbstractC4122c y(int i10, Object obj);
}
