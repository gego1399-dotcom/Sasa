package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import x8.AbstractC5192a;

/* loaded from: classes.dex */
public abstract class V implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final U f30011b = new U(AbstractC2324v0.f30464a);

    /* renamed from: a, reason: collision with root package name */
    public int f30012a;

    static {
        int i10 = O.f29847a;
    }

    public static int B(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 21), "Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 44 + String.valueOf(i11).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i10);
            sb2.append(", ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 15 + String.valueOf(i12).length());
        sb3.append("End index: ");
        sb3.append(i11);
        sb3.append(" >= ");
        sb3.append(i12);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean D(int i10, int i11, int i12, byte[] bArr, byte[] bArr2) {
        int i13 = i10 + i12;
        B(i10, i13, bArr.length);
        B(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static U y(int i10, int i11, byte[] bArr) {
        try {
            return z(i10, i11, bArr);
        } catch (C2364z0 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static U z(int i10, int i11, byte[] bArr) {
        if (i11 == 0) {
            return f30011b;
        }
        B(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new U(bArr2);
    }

    public final byte[] A() {
        int n = n();
        if (n == 0) {
            return AbstractC2324v0.f30464a;
        }
        byte[] bArr = new byte[n];
        s(n, bArr);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v10 = (V) obj;
        int n = n();
        if (n != v10.n()) {
            return false;
        }
        if (n == 0) {
            return true;
        }
        int i10 = this.f30012a;
        int i11 = v10.f30012a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return w(v10);
        }
        return false;
    }

    public abstract byte f(int i10);

    public final int hashCode() {
        int i10 = this.f30012a;
        if (i10 == 0) {
            int n = n();
            i10 = x(n, n);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f30012a = i10;
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new Ak.w(this);
    }

    public abstract int n();

    public abstract T r(int i10, int i11);

    public abstract void s(int i10, byte[] bArr);

    public abstract void t(AbstractC2135c0 abstractC2135c0);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int n = n();
        String R5 = n() <= 50 ? AbstractC5192a.R(A()) : AbstractC5192a.R(r(0, 47).A()).concat("...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(n);
        sb2.append(" contents=\"");
        return A.B.q(sb2, R5, "\">");
    }

    public abstract boolean w(V v10);

    public abstract int x(int i10, int i11);
}
