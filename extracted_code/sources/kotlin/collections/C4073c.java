package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlin.collections.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4073c implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50836a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f50837b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f50838c;

    public C4073c(Object[] array) {
        Intrinsics.d(array, "array");
        this.f50838c = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f50836a) {
            case 0:
                if (this.f50837b < ((AbstractC4076f) this.f50838c).f()) {
                }
                break;
            default:
                if (this.f50837b < ((Object[]) this.f50838c).length) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f50836a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                AbstractC4076f abstractC4076f = (AbstractC4076f) this.f50838c;
                int i10 = this.f50837b;
                this.f50837b = i10 + 1;
                return abstractC4076f.get(i10);
            default:
                try {
                    Object[] objArr = (Object[]) this.f50838c;
                    int i11 = this.f50837b;
                    this.f50837b = i11 + 1;
                    return objArr[i11];
                } catch (ArrayIndexOutOfBoundsException e10) {
                    this.f50837b--;
                    throw new NoSuchElementException(e10.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f50836a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C4073c(AbstractC4076f abstractC4076f) {
        this.f50838c = abstractC4076f;
    }
}
