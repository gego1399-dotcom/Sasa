package l0;

import java.util.NoSuchElementException;

/* renamed from: l0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4123d extends AbstractC4120a {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51161c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Object f51162d;

    public C4123d(int i10, int i11, Object[] objArr) {
        super(i10, i11);
        this.f51162d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f51161c) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f51162d;
                int i10 = this.f51157a;
                this.f51157a = i10 + 1;
                return objArr[i10];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f51157a++;
                return this.f51162d;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f51161c) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f51162d;
                int i10 = this.f51157a - 1;
                this.f51157a = i10;
                return objArr[i10];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f51157a--;
                return this.f51162d;
        }
    }

    public C4123d(int i10, Object obj) {
        super(i10, 1);
        this.f51162d = obj;
    }
}
