package l0;

import java.util.NoSuchElementException;

/* renamed from: l0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4126g extends AbstractC4120a {

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f51175c;

    /* renamed from: d, reason: collision with root package name */
    public final j f51176d;

    public C4126g(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        super(i10, i11);
        this.f51175c = objArr2;
        int i13 = (i11 - 1) & (-32);
        this.f51176d = new j(objArr, i10 > i13 ? i13 : i10, i13, i12);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f51176d;
        if (jVar.hasNext()) {
            this.f51157a++;
            return jVar.next();
        }
        int i10 = this.f51157a;
        this.f51157a = i10 + 1;
        return this.f51175c[i10 - jVar.f51158b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f51157a;
        j jVar = this.f51176d;
        int i11 = jVar.f51158b;
        if (i10 <= i11) {
            this.f51157a = i10 - 1;
            return jVar.previous();
        }
        int i12 = i10 - 1;
        this.f51157a = i12;
        return this.f51175c[i12 - i11];
    }
}
