package j0;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public final class d implements ListIterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49732a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f49733b;

    /* renamed from: c, reason: collision with root package name */
    public int f49734c;

    public d(int i10, int i11, List list) {
        this.f49732a = i11;
        switch (i11) {
            case 1:
                this.f49733b = list;
                this.f49734c = i10 - 1;
                break;
            default:
                this.f49733b = list;
                this.f49734c = i10;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f49732a) {
            case 0:
                this.f49733b.add(this.f49734c, obj);
                this.f49734c++;
                break;
            default:
                int i10 = this.f49734c + 1;
                this.f49734c = i10;
                this.f49733b.add(i10, obj);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f49732a) {
            case 0:
                return this.f49734c < this.f49733b.size();
            default:
                return this.f49734c < this.f49733b.size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f49732a) {
            case 0:
                if (this.f49734c > 0) {
                }
                break;
            default:
                if (this.f49734c >= 0) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f49732a) {
            case 0:
                int i10 = this.f49734c;
                this.f49734c = i10 + 1;
                return this.f49733b.get(i10);
            default:
                int i11 = this.f49734c + 1;
                this.f49734c = i11;
                return this.f49733b.get(i11);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f49732a) {
            case 0:
                return this.f49734c;
            default:
                return this.f49734c + 1;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f49732a) {
            case 0:
                int i10 = this.f49734c - 1;
                this.f49734c = i10;
                return this.f49733b.get(i10);
            default:
                int i11 = this.f49734c;
                this.f49734c = i11 - 1;
                return this.f49733b.get(i11);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f49732a) {
            case 0:
                return this.f49734c - 1;
            default:
                return this.f49734c;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f49732a) {
            case 0:
                int i10 = this.f49734c - 1;
                this.f49734c = i10;
                this.f49733b.remove(i10);
                break;
            default:
                this.f49733b.remove(this.f49734c);
                this.f49734c--;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f49732a) {
            case 0:
                this.f49733b.set(this.f49734c, obj);
                break;
            default:
                this.f49733b.set(this.f49734c, obj);
                break;
        }
    }
}
