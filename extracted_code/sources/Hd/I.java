package hd;

import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public final class I extends J {

    /* renamed from: c, reason: collision with root package name */
    public final transient int f46225c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f46226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ J f46227e;

    public I(J j10, int i10, int i11) {
        this.f46227e = j10;
        this.f46225c = i10;
        this.f46226d = i11;
    }

    @Override // hd.J, java.util.List
    /* renamed from: M */
    public final J subList(int i10, int i11) {
        P4.y.v(i10, i11, this.f46226d);
        int i12 = this.f46225c;
        return this.f46227e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        P4.y.n(i10, this.f46226d);
        return this.f46227e.get(i10 + this.f46225c);
    }

    @Override // hd.J, hd.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // hd.J, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // hd.C
    public final Object[] r() {
        return this.f46227e.r();
    }

    @Override // hd.C
    public final int s() {
        return this.f46227e.t() + this.f46225c + this.f46226d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46226d;
    }

    @Override // hd.C
    public final int t() {
        return this.f46227e.t() + this.f46225c;
    }

    @Override // hd.C
    public final boolean w() {
        return true;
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
