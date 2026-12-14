package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes3.dex */
public class T implements Iterable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final T f29385c = new T(AbstractC2049b0.f29398b);

    /* renamed from: a, reason: collision with root package name */
    public int f29386a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f29387b;

    static {
        int i10 = O.f29374a;
    }

    public T(byte[] bArr) {
        bArr.getClass();
        this.f29387b = bArr;
    }

    public static int s(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(Rh.C.j(i10, "Beginning index: ", " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "Beginning index larger than ending index: ", i11, ", "));
        }
        throw new IndexOutOfBoundsException(j0.f.g(i11, "End index: ", i12, " >= "));
    }

    public static T t(int i10, int i11, byte[] bArr) {
        s(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new T(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof T) && r() == ((T) obj).r()) {
            if (r() == 0) {
                return true;
            }
            if (!(obj instanceof T)) {
                return obj.equals(this);
            }
            T t9 = (T) obj;
            int i10 = this.f29386a;
            int i11 = t9.f29386a;
            if (i10 == 0 || i11 == 0 || i10 == i11) {
                int r5 = r();
                if (r5 > t9.r()) {
                    throw new IllegalArgumentException("Length too large: " + r5 + r());
                }
                if (r5 > t9.r()) {
                    throw new IllegalArgumentException(j0.f.g(r5, "Ran off end of other: 0, ", t9.r(), ", "));
                }
                byte[] bArr = t9.f29387b;
                int i12 = 0;
                int i13 = 0;
                while (i12 < r5) {
                    if (this.f29387b[i12] == bArr[i13]) {
                        i12++;
                        i13++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public byte f(int i10) {
        return this.f29387b[i10];
    }

    public final int hashCode() {
        int i10 = this.f29386a;
        if (i10 != 0) {
            return i10;
        }
        int r5 = r();
        int i11 = r5;
        for (int i12 = 0; i12 < r5; i12++) {
            i11 = (i11 * 31) + this.f29387b[i12];
        }
        if (i11 == 0) {
            i11 = 1;
        }
        this.f29386a = i11;
        return i11;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new Ak.w(this);
    }

    public byte n(int i10) {
        return this.f29387b[i10];
    }

    public int r() {
        return this.f29387b.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int r5 = r();
        if (r() <= 50) {
            concat = AbstractC2205j0.J(this);
        } else {
            int s6 = s(0, 47, r());
            concat = AbstractC2205j0.J(s6 == 0 ? f29385c : new Q(s6, this.f29387b)).concat("...");
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(r5);
        sb2.append(" contents=\"");
        return A.B.q(sb2, concat, "\">");
    }
}
