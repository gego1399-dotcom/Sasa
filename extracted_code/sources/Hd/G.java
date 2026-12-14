package hd;

import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public final class G extends J {

    /* renamed from: c, reason: collision with root package name */
    public final transient J f46223c;

    public G(J j10) {
        this.f46223c = j10;
    }

    @Override // hd.J
    public final J K() {
        return this.f46223c;
    }

    @Override // hd.J, java.util.List
    /* renamed from: M */
    public final J subList(int i10, int i11) {
        J j10 = this.f46223c;
        P4.y.v(i10, i11, j10.size());
        return j10.subList(j10.size() - i11, j10.size() - i10).K();
    }

    @Override // hd.J, hd.C, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f46223c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        J j10 = this.f46223c;
        P4.y.n(i10, j10.size());
        return j10.get((j10.size() - 1) - i10);
    }

    @Override // hd.J, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.f46223c.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r0.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // hd.J, hd.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // hd.J, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.f46223c.indexOf(obj);
        if (indexOf >= 0) {
            return (r0.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // hd.J, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46223c.size();
    }

    @Override // hd.C
    public final boolean w() {
        return this.f46223c.w();
    }

    @Override // hd.J, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // hd.J, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
        return listIterator(i10);
    }
}
