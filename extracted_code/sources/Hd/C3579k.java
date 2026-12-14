package hd;

import java.util.List;
import java.util.ListIterator;

/* renamed from: hd.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3579k extends C3570c implements ListIterator {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3580l f46295e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3579k(C3580l c3580l) {
        super(c3580l);
        this.f46295e = c3580l;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C3580l c3580l = this.f46295e;
        boolean isEmpty = c3580l.isEmpty();
        b().add(obj);
        c3580l.f46301f.f46289e++;
        if (isEmpty) {
            c3580l.f();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f46270b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3579k(C3580l c3580l, int i10) {
        super(c3580l, ((List) c3580l.f46297b).listIterator(i10));
        this.f46295e = c3580l;
    }
}
