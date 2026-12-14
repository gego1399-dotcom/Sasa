package hd;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: hd.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3570c implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46269a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Iterator f46270b;

    /* renamed from: c, reason: collision with root package name */
    public Object f46271c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f46272d;

    public C3570c(C3580l c3580l) {
        this.f46272d = c3580l;
        Collection collection = c3580l.f46297b;
        this.f46271c = collection;
        this.f46270b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        C3580l c3580l = (C3580l) this.f46272d;
        c3580l.n();
        if (c3580l.f46297b != ((Collection) this.f46271c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f46269a) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.f46270b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f46269a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f46270b.next();
                this.f46271c = (Collection) entry.getValue();
                return ((C3572d) this.f46272d).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f46270b.next();
                this.f46271c = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f46270b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f46269a) {
            case 0:
                P4.y.w("no calls to next() since the last call to remove()", ((Collection) this.f46271c) != null);
                this.f46270b.remove();
                ((C3572d) this.f46272d).f46278d.f46289e -= ((Collection) this.f46271c).size();
                ((Collection) this.f46271c).clear();
                this.f46271c = null;
                break;
            case 1:
                P4.y.w("no calls to next() since the last call to remove()", ((Map.Entry) this.f46271c) != null);
                Collection collection = (Collection) ((Map.Entry) this.f46271c).getValue();
                this.f46270b.remove();
                ((C3573e) this.f46272d).f46282b.f46289e -= collection.size();
                collection.clear();
                this.f46271c = null;
                break;
            default:
                this.f46270b.remove();
                C3580l c3580l = (C3580l) this.f46272d;
                h0 h0Var = c3580l.f46300e;
                h0Var.f46289e--;
                c3580l.r();
                break;
        }
    }

    public C3570c(C3580l c3580l, ListIterator listIterator) {
        this.f46272d = c3580l;
        this.f46271c = c3580l.f46297b;
        this.f46270b = listIterator;
    }

    public C3570c(C3573e c3573e, Iterator it) {
        this.f46270b = it;
        this.f46272d = c3573e;
    }

    public C3570c(C3572d c3572d) {
        this.f46272d = c3572d;
        this.f46270b = c3572d.f46277c.entrySet().iterator();
    }
}
