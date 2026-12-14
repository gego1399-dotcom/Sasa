package j0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import y.P;

/* renamed from: j0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3902c implements List, Lj.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49728a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f49729b;

    /* renamed from: c, reason: collision with root package name */
    public final int f49730c;

    /* renamed from: d, reason: collision with root package name */
    public int f49731d;

    public /* synthetic */ C3902c(List list, int i10, int i11, int i12) {
        this.f49728a = i12;
        this.f49729b = list;
        this.f49730c = i10;
        this.f49731d = i11;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d;
                this.f49731d = i10 + 1;
                this.f49729b.add(i10, obj);
                break;
            default:
                int i11 = this.f49731d;
                this.f49731d = i11 + 1;
                this.f49729b.add(i11, obj);
                break;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i10, Collection elements) {
        switch (this.f49728a) {
            case 0:
                this.f49729b.addAll(i10 + this.f49730c, elements);
                int size = elements.size();
                this.f49731d += size;
                if (size > 0) {
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                this.f49729b.addAll(i10 + this.f49730c, elements);
                this.f49731d = elements.size() + this.f49731d;
                if (elements.size() > 0) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d - 1;
                int i11 = this.f49730c;
                if (i11 <= i10) {
                    while (true) {
                        this.f49729b.remove(i10);
                        if (i10 != i11) {
                            i10--;
                        }
                    }
                }
                this.f49731d = i11;
                break;
            default:
                int i12 = this.f49731d - 1;
                int i13 = this.f49730c;
                if (i13 <= i12) {
                    while (true) {
                        this.f49729b.remove(i12);
                        if (i12 != i13) {
                            i12--;
                        }
                    }
                }
                this.f49731d = i13;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d;
                for (int i11 = this.f49730c; i11 < i10; i11++) {
                    if (Intrinsics.areEqual(this.f49729b.get(i11), obj)) {
                        break;
                    }
                }
                break;
            default:
                int i12 = this.f49731d;
                for (int i13 = this.f49730c; i13 < i12; i13++) {
                    if (Intrinsics.areEqual(this.f49729b.get(i13), obj)) {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection elements) {
        switch (this.f49728a) {
            case 0:
                Iterator it = elements.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                Iterator it2 = elements.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.f49728a) {
            case 0:
                g.a(i10, this);
                return this.f49729b.get(i10 + this.f49730c);
            default:
                P.a(i10, this);
                return this.f49729b.get(i10 + this.f49730c);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d;
                int i11 = this.f49730c;
                for (int i12 = i11; i12 < i10; i12++) {
                    if (Intrinsics.areEqual(this.f49729b.get(i12), obj)) {
                        return i12 - i11;
                    }
                }
                return -1;
            default:
                int i13 = this.f49731d;
                int i14 = this.f49730c;
                for (int i15 = i14; i15 < i13; i15++) {
                    if (Intrinsics.areEqual(this.f49729b.get(i15), obj)) {
                        return i15 - i14;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f49728a) {
            case 0:
                if (this.f49731d == this.f49730c) {
                }
                break;
            default:
                if (this.f49731d == this.f49730c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f49728a) {
            case 0:
                return new d(0, 0, this);
            default:
                return new d(0, 1, this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d - 1;
                int i11 = this.f49730c;
                if (i11 <= i10) {
                    while (!Intrinsics.areEqual(this.f49729b.get(i10), obj)) {
                        if (i10 != i11) {
                            i10--;
                        }
                    }
                    return i10 - i11;
                }
                return -1;
            default:
                int i12 = this.f49731d - 1;
                int i13 = this.f49730c;
                if (i13 <= i12) {
                    while (!Intrinsics.areEqual(this.f49729b.get(i12), obj)) {
                        if (i12 != i13) {
                            i12--;
                        }
                    }
                    return i12 - i13;
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f49728a) {
            case 0:
                return new d(0, 0, this);
            default:
                return new d(0, 1, this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d;
                for (int i11 = this.f49730c; i11 < i10; i11++) {
                    ?? r22 = this.f49729b;
                    if (Intrinsics.areEqual(r22.get(i11), obj)) {
                        r22.remove(i11);
                        this.f49731d--;
                        break;
                    }
                }
                break;
            default:
                int i12 = this.f49731d;
                for (int i13 = this.f49730c; i13 < i12; i13++) {
                    ?? r23 = this.f49729b;
                    if (Intrinsics.areEqual(r23.get(i13), obj)) {
                        r23.remove(i13);
                        this.f49731d--;
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection elements) {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d;
                Iterator it = elements.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                if (i10 != this.f49731d) {
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                int i11 = this.f49731d;
                Iterator it2 = elements.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                if (i11 != this.f49731d) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection elements) {
        switch (this.f49728a) {
            case 0:
                int i10 = this.f49731d;
                int i11 = i10 - 1;
                int i12 = this.f49730c;
                if (i12 <= i11) {
                    while (true) {
                        ?? r32 = this.f49729b;
                        if (!elements.contains(r32.get(i11))) {
                            r32.remove(i11);
                            this.f49731d--;
                        }
                        if (i11 != i12) {
                            i11--;
                        }
                    }
                }
                if (i10 != this.f49731d) {
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                int i13 = this.f49731d;
                int i14 = i13 - 1;
                int i15 = this.f49730c;
                if (i15 <= i14) {
                    while (true) {
                        ?? r33 = this.f49729b;
                        if (!elements.contains(r33.get(i14))) {
                            r33.remove(i14);
                            this.f49731d--;
                        }
                        if (i14 != i15) {
                            i14--;
                        }
                    }
                }
                if (i13 != this.f49731d) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        switch (this.f49728a) {
            case 0:
                g.a(i10, this);
                return this.f49729b.set(i10 + this.f49730c, obj);
            default:
                P.a(i10, this);
                return this.f49729b.set(i10 + this.f49730c, obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i10;
        int i11;
        switch (this.f49728a) {
            case 0:
                i10 = this.f49731d;
                i11 = this.f49730c;
                break;
            default:
                i10 = this.f49731d;
                i11 = this.f49730c;
                break;
        }
        return i10 - i11;
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        switch (this.f49728a) {
            case 0:
                g.b(i10, i11, this);
                return new C3902c(this, i10, i11, 0);
            default:
                P.b(i10, i11, this);
                return new C3902c(this, i10, i11, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.f49728a) {
        }
        return z.a(this);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i10, Object obj) {
        switch (this.f49728a) {
            case 0:
                this.f49729b.add(i10 + this.f49730c, obj);
                this.f49731d++;
                break;
            default:
                this.f49729b.add(i10 + this.f49730c, obj);
                this.f49731d++;
                break;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        switch (this.f49728a) {
            case 0:
                return new d(i10, 0, this);
            default:
                return new d(i10, 1, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] array) {
        switch (this.f49728a) {
            case 0:
                break;
            default:
                Intrinsics.d(array, "array");
                break;
        }
        return z.b(this, array);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection elements) {
        switch (this.f49728a) {
            case 0:
                this.f49729b.addAll(this.f49731d, elements);
                int size = elements.size();
                this.f49731d += size;
                if (size > 0) {
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                this.f49729b.addAll(this.f49731d, elements);
                this.f49731d = elements.size() + this.f49731d;
                if (elements.size() > 0) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i10) {
        switch (this.f49728a) {
            case 0:
                g.a(i10, this);
                this.f49731d--;
                return this.f49729b.remove(i10 + this.f49730c);
            default:
                P.a(i10, this);
                this.f49731d--;
                return this.f49729b.remove(i10 + this.f49730c);
        }
    }
}
