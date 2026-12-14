package ae;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: ae.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1149c implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f19917a = new ArrayDeque();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f19918b;

    public C1149c(g gVar, Comparator comparator, boolean z5) {
        this.f19918b = z5;
        while (!gVar.isEmpty()) {
            this.f19917a.push((i) gVar);
            gVar = z5 ? gVar.g() : gVar.a();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19917a.size() > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ArrayDeque arrayDeque = this.f19917a;
        try {
            i iVar = (i) arrayDeque.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(iVar.f19922a, iVar.f19923b);
            if (this.f19918b) {
                for (g gVar = iVar.f19924c; !gVar.isEmpty(); gVar = gVar.g()) {
                    arrayDeque.push((i) gVar);
                }
            } else {
                for (g gVar2 = iVar.f19925d; !gVar2.isEmpty(); gVar2 = gVar2.a()) {
                    arrayDeque.push((i) gVar2);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
