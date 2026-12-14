package Ak;

import com.adjust.sdk.Constants;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class C extends AbstractC0108e {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f850h;

    /* renamed from: b, reason: collision with root package name */
    public final int f851b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0108e f852c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0108e f853d;

    /* renamed from: e, reason: collision with root package name */
    public final int f854e;

    /* renamed from: f, reason: collision with root package name */
    public final int f855f;

    /* renamed from: g, reason: collision with root package name */
    public int f856g = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f850h = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f850h;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    public C(AbstractC0108e abstractC0108e, AbstractC0108e abstractC0108e2) {
        this.f852c = abstractC0108e;
        this.f853d = abstractC0108e2;
        int size = abstractC0108e.size();
        this.f854e = size;
        this.f851b = abstractC0108e2.size() + size;
        this.f855f = Math.max(abstractC0108e.t(), abstractC0108e2.t()) + 1;
    }

    @Override // Ak.AbstractC0108e
    public final int A(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        AbstractC0108e abstractC0108e = this.f852c;
        int i14 = this.f854e;
        if (i13 <= i14) {
            return abstractC0108e.A(i10, i11, i12);
        }
        AbstractC0108e abstractC0108e2 = this.f853d;
        if (i11 >= i14) {
            return abstractC0108e2.A(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return abstractC0108e2.A(abstractC0108e.A(i10, i11, i15), 0, i12 - i15);
    }

    @Override // Ak.AbstractC0108e
    public final int B() {
        return this.f856g;
    }

    @Override // Ak.AbstractC0108e
    public final String D() {
        byte[] bArr;
        int i10 = this.f851b;
        if (i10 == 0) {
            bArr = AbstractC0121s.f943a;
        } else {
            byte[] bArr2 = new byte[i10];
            s(bArr2, 0, 0, i10);
            bArr = bArr2;
        }
        return new String(bArr, Constants.ENCODING);
    }

    @Override // Ak.AbstractC0108e
    public final void F(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        AbstractC0108e abstractC0108e = this.f852c;
        int i13 = this.f854e;
        if (i12 <= i13) {
            abstractC0108e.F(outputStream, i10, i11);
            return;
        }
        AbstractC0108e abstractC0108e2 = this.f853d;
        if (i10 >= i13) {
            abstractC0108e2.F(outputStream, i10 - i13, i11);
            return;
        }
        int i14 = i13 - i10;
        abstractC0108e.F(outputStream, i10, i14);
        abstractC0108e2.F(outputStream, 0, i11 - i14);
    }

    public final boolean equals(Object obj) {
        int B10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0108e) {
            AbstractC0108e abstractC0108e = (AbstractC0108e) obj;
            int size = abstractC0108e.size();
            int i10 = this.f851b;
            if (i10 == size) {
                if (i10 == 0) {
                    return true;
                }
                if (this.f856g == 0 || (B10 = abstractC0108e.B()) == 0 || this.f856g == B10) {
                    A a2 = new A(this);
                    x a10 = a2.a();
                    A a11 = new A(abstractC0108e);
                    x a12 = a11.a();
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        int length = a10.f951b.length - i11;
                        int length2 = a12.f951b.length - i12;
                        int min = Math.min(length, length2);
                        if (!(i11 == 0 ? a10.G(a12, i12, min) : a12.G(a10, i11, min))) {
                            break;
                        }
                        i13 += min;
                        if (i13 >= i10) {
                            if (i13 == i10) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (min == length) {
                            a10 = a2.a();
                            i11 = 0;
                        } else {
                            i11 += min;
                        }
                        if (min == length2) {
                            a12 = a11.a();
                            i12 = 0;
                        } else {
                            i12 += min;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f856g;
        if (i10 == 0) {
            int i11 = this.f851b;
            i10 = z(i11, 0, i11);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f856g = i10;
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new B(this);
    }

    @Override // Ak.AbstractC0108e
    public final void s(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        AbstractC0108e abstractC0108e = this.f852c;
        int i14 = this.f854e;
        if (i13 <= i14) {
            abstractC0108e.s(bArr, i10, i11, i12);
            return;
        }
        AbstractC0108e abstractC0108e2 = this.f853d;
        if (i10 >= i14) {
            abstractC0108e2.s(bArr, i10 - i14, i11, i12);
            return;
        }
        int i15 = i14 - i10;
        abstractC0108e.s(bArr, i10, i11, i15);
        abstractC0108e2.s(bArr, 0, i11 + i15, i12 - i15);
    }

    @Override // Ak.AbstractC0108e
    public final int size() {
        return this.f851b;
    }

    @Override // Ak.AbstractC0108e
    public final int t() {
        return this.f855f;
    }

    @Override // Ak.AbstractC0108e
    public final boolean w() {
        return this.f851b >= f850h[this.f855f];
    }

    @Override // Ak.AbstractC0108e
    public final boolean x() {
        int A9 = this.f852c.A(0, 0, this.f854e);
        AbstractC0108e abstractC0108e = this.f853d;
        return abstractC0108e.A(A9, 0, abstractC0108e.size()) == 0;
    }

    @Override // Ak.AbstractC0108e
    public final int z(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        AbstractC0108e abstractC0108e = this.f852c;
        int i14 = this.f854e;
        if (i13 <= i14) {
            return abstractC0108e.z(i10, i11, i12);
        }
        AbstractC0108e abstractC0108e2 = this.f853d;
        if (i11 >= i14) {
            return abstractC0108e2.z(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return abstractC0108e2.z(abstractC0108e.z(i10, i11, i15), 0, i12 - i15);
    }
}
