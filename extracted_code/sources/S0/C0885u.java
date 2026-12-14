package S0;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import xj.C5217a;
import xj.C5218b;
import y.C5248F;

/* renamed from: S0.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0885u implements ListIterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14878a;

    /* renamed from: b, reason: collision with root package name */
    public int f14879b;

    /* renamed from: c, reason: collision with root package name */
    public int f14880c;

    /* renamed from: d, reason: collision with root package name */
    public int f14881d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f14882e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0885u(C0887w c0887w, int i10, int i11) {
        this(c0887w, (i11 & 1) != 0 ? 0 : i10, 0, c0887w.f14886a.f57894b);
        this.f14878a = 0;
    }

    public void a() {
        int i10;
        i10 = ((AbstractList) ((C5217a) this.f14882e).f57659e).modCount;
        if (i10 != this.f14881d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i10;
        int i11;
        switch (this.f14878a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                c();
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f14882e;
                snapshotStateList.add(this.f14879b + 1, obj);
                this.f14880c = -1;
                this.f14879b++;
                this.f14881d = r0.q.d(snapshotStateList);
                return;
            case 2:
                a();
                C5217a c5217a = (C5217a) this.f14882e;
                int i12 = this.f14879b;
                this.f14879b = i12 + 1;
                c5217a.add(i12, obj);
                this.f14880c = -1;
                i10 = ((AbstractList) c5217a).modCount;
                this.f14881d = i10;
                return;
            default:
                b();
                C5218b c5218b = (C5218b) this.f14882e;
                int i13 = this.f14879b;
                this.f14879b = i13 + 1;
                c5218b.add(i13, obj);
                this.f14880c = -1;
                i11 = ((AbstractList) c5218b).modCount;
                this.f14881d = i11;
                return;
        }
    }

    public void b() {
        int i10;
        i10 = ((AbstractList) ((C5218b) this.f14882e)).modCount;
        if (i10 != this.f14881d) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (r0.q.d((SnapshotStateList) this.f14882e) != this.f14881d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f14878a) {
            case 0:
                return this.f14879b < this.f14881d;
            case 1:
                return this.f14879b < ((SnapshotStateList) this.f14882e).size() - 1;
            case 2:
                return this.f14879b < ((C5217a) this.f14882e).f57657c;
            default:
                return this.f14879b < ((C5218b) this.f14882e).f57662b;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f14878a) {
            case 0:
                if (this.f14879b > this.f14880c) {
                }
                break;
            case 1:
                if (this.f14879b >= 0) {
                }
                break;
            case 2:
                if (this.f14879b > 0) {
                }
                break;
            default:
                if (this.f14879b > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f14878a) {
            case 0:
                C5248F c5248f = ((C0887w) this.f14882e).f14886a;
                int i10 = this.f14879b;
                this.f14879b = i10 + 1;
                Object b7 = c5248f.b(i10);
                Intrinsics.b(b7, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC4836q) b7;
            case 1:
                c();
                int i11 = this.f14879b + 1;
                this.f14880c = i11;
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f14882e;
                r0.q.a(i11, snapshotStateList.size());
                Object obj = snapshotStateList.get(i11);
                this.f14879b = i11;
                return obj;
            case 2:
                a();
                int i12 = this.f14879b;
                C5217a c5217a = (C5217a) this.f14882e;
                if (i12 >= c5217a.f57657c) {
                    throw new NoSuchElementException();
                }
                this.f14879b = i12 + 1;
                this.f14880c = i12;
                return c5217a.f57655a[c5217a.f57656b + i12];
            default:
                b();
                int i13 = this.f14879b;
                C5218b c5218b = (C5218b) this.f14882e;
                if (i13 >= c5218b.f57662b) {
                    throw new NoSuchElementException();
                }
                this.f14879b = i13 + 1;
                this.f14880c = i13;
                return c5218b.f57661a[i13];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f14878a) {
        }
        return this.f14879b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f14878a) {
            case 0:
                C5248F c5248f = ((C0887w) this.f14882e).f14886a;
                int i10 = this.f14879b - 1;
                this.f14879b = i10;
                Object b7 = c5248f.b(i10);
                Intrinsics.b(b7, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC4836q) b7;
            case 1:
                c();
                int i11 = this.f14879b;
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f14882e;
                r0.q.a(i11, snapshotStateList.size());
                int i12 = this.f14879b;
                this.f14880c = i12;
                this.f14879b--;
                return snapshotStateList.get(i12);
            case 2:
                a();
                int i13 = this.f14879b;
                if (i13 <= 0) {
                    throw new NoSuchElementException();
                }
                int i14 = i13 - 1;
                this.f14879b = i14;
                this.f14880c = i14;
                C5217a c5217a = (C5217a) this.f14882e;
                return c5217a.f57655a[c5217a.f57656b + i14];
            default:
                b();
                int i15 = this.f14879b;
                if (i15 <= 0) {
                    throw new NoSuchElementException();
                }
                int i16 = i15 - 1;
                this.f14879b = i16;
                this.f14880c = i16;
                return ((C5218b) this.f14882e).f57661a[i16];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i10;
        switch (this.f14878a) {
            case 0:
                i10 = this.f14879b - this.f14880c;
                break;
            case 1:
                return this.f14879b;
            case 2:
                i10 = this.f14879b;
                break;
            default:
                i10 = this.f14879b;
                break;
        }
        return i10 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i10;
        int i11;
        switch (this.f14878a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                c();
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f14882e;
                snapshotStateList.remove(this.f14880c);
                this.f14879b--;
                this.f14880c = -1;
                this.f14881d = r0.q.d(snapshotStateList);
                return;
            case 2:
                C5217a c5217a = (C5217a) this.f14882e;
                a();
                int i12 = this.f14880c;
                if (i12 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                c5217a.n(i12);
                this.f14879b = this.f14880c;
                this.f14880c = -1;
                i10 = ((AbstractList) c5217a).modCount;
                this.f14881d = i10;
                return;
            default:
                C5218b c5218b = (C5218b) this.f14882e;
                b();
                int i13 = this.f14880c;
                if (i13 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                c5218b.n(i13);
                this.f14879b = this.f14880c;
                this.f14880c = -1;
                i11 = ((AbstractList) c5218b).modCount;
                this.f14881d = i11;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f14878a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f14882e;
                c();
                int i10 = this.f14880c;
                if (i10 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                snapshotStateList.set(i10, obj);
                this.f14881d = r0.q.d(snapshotStateList);
                return;
            case 2:
                a();
                int i11 = this.f14880c;
                if (i11 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C5217a) this.f14882e).set(i11, obj);
                return;
            default:
                b();
                int i12 = this.f14880c;
                if (i12 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C5218b) this.f14882e).set(i12, obj);
                return;
        }
    }

    public C0885u(C5218b c5218b, int i10) {
        int i11;
        this.f14878a = 3;
        this.f14882e = c5218b;
        this.f14879b = i10;
        this.f14880c = -1;
        i11 = ((AbstractList) c5218b).modCount;
        this.f14881d = i11;
    }

    public C0885u(SnapshotStateList snapshotStateList, int i10) {
        this.f14878a = 1;
        this.f14882e = snapshotStateList;
        this.f14879b = i10 - 1;
        this.f14880c = -1;
        this.f14881d = r0.q.d(snapshotStateList);
    }

    public C0885u(C0887w c0887w, int i10, int i11, int i12) {
        this.f14878a = 0;
        this.f14882e = c0887w;
        this.f14879b = i10;
        this.f14880c = i11;
        this.f14881d = i12;
    }

    public C0885u(C5217a c5217a, int i10) {
        int i11;
        this.f14878a = 2;
        this.f14882e = c5217a;
        this.f14879b = i10;
        this.f14880c = -1;
        i11 = ((AbstractList) c5217a).modCount;
        this.f14881d = i11;
    }
}
