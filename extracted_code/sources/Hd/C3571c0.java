package hd;

import java.util.AbstractList;
import java.util.ListIterator;

/* renamed from: hd.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3571c0 extends C0 implements ListIterator {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46273b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractList f46274c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3571c0(AbstractList abstractList, ListIterator listIterator, int i10) {
        super(listIterator);
        this.f46273b = i10;
        this.f46274c = abstractList;
    }

    @Override // hd.C0
    public final Object a(Object obj) {
        switch (this.f46273b) {
            case 0:
                return ((d0) this.f46274c).f46280b.apply(obj);
            default:
                return ((e0) this.f46274c).f46284b.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f46217a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f46217a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f46217a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f46217a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
