package R1;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UByte;
import kotlin.UInt;
import wl.C5128A;

/* loaded from: classes3.dex */
public final class Y implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13122a;

    /* renamed from: b, reason: collision with root package name */
    public int f13123b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13124c;

    public /* synthetic */ Y(int i10, Object obj) {
        this.f13122a = i10;
        this.f13124c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f13122a) {
            case 0:
                return this.f13123b < ((ViewGroup) this.f13124c).getChildCount();
            case 1:
                Iterator it = (Iterator) this.f13124c;
                while (this.f13123b > 0 && it.hasNext()) {
                    it.next();
                    this.f13123b--;
                }
                return it.hasNext();
            case 2:
                return this.f13123b < ((byte[]) this.f13124c).length;
            case 3:
                return this.f13123b < ((int[]) this.f13124c).length;
            case 4:
                return this.f13123b < ((long[]) this.f13124c).length;
            case 5:
                return this.f13123b < ((short[]) this.f13124c).length;
            case 6:
                return this.f13123b > 0;
            default:
                return this.f13123b < ((y.V) this.f13124c).f();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f13122a) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.f13124c;
                int i10 = this.f13123b;
                this.f13123b = i10 + 1;
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                Iterator it = (Iterator) this.f13124c;
                while (this.f13123b > 0 && it.hasNext()) {
                    it.next();
                    this.f13123b--;
                }
                return it.next();
            case 2:
                int i11 = this.f13123b;
                byte[] bArr = (byte[]) this.f13124c;
                if (i11 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f13123b));
                }
                this.f13123b = i11 + 1;
                return UByte.m76boximpl(UByte.m77constructorimpl(bArr[i11]));
            case 3:
                int i12 = this.f13123b;
                int[] iArr = (int[]) this.f13124c;
                if (i12 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f13123b));
                }
                this.f13123b = i12 + 1;
                return new UInt(UInt.m78constructorimpl(iArr[i12]));
            case 4:
                int i13 = this.f13123b;
                long[] jArr = (long[]) this.f13124c;
                if (i13 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f13123b));
                }
                this.f13123b = i13 + 1;
                return new kotlin.p(jArr[i13]);
            case 5:
                int i14 = this.f13123b;
                short[] sArr = (short[]) this.f13124c;
                if (i14 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f13123b));
                }
                this.f13123b = i14 + 1;
                return new kotlin.s(sArr[i14]);
            case 6:
                C5128A c5128a = (C5128A) this.f13124c;
                int i15 = c5128a.f57219c;
                int i16 = this.f13123b;
                this.f13123b = i16 - 1;
                return c5128a.f57221e[i15 - i16];
            default:
                y.V v10 = (y.V) this.f13124c;
                int i17 = this.f13123b;
                this.f13123b = i17 + 1;
                return v10.g(i17);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f13122a) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.f13124c;
                int i10 = this.f13123b - 1;
                this.f13123b = i10;
                viewGroup.removeViewAt(i10);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public Y(C5128A c5128a) {
        this.f13122a = 6;
        this.f13124c = c5128a;
        this.f13123b = c5128a.f57219c;
    }

    public Y(al.b bVar) {
        this.f13122a = 1;
        this.f13124c = bVar.f20059a.iterator();
        this.f13123b = bVar.f20060b;
    }
}
