package androidx.datastore.preferences.protobuf;

import a4.C1123a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1273g implements Iterable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final C1273g f21270c = new C1273g(B.f21201b);

    /* renamed from: d, reason: collision with root package name */
    public static final InterfaceC1272f f21271d;

    /* renamed from: a, reason: collision with root package name */
    public int f21272a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f21273b;

    static {
        f21271d = AbstractC1269c.a() ? new C1274h() : new C1123a(5);
    }

    public C1273g(byte[] bArr) {
        bArr.getClass();
        this.f21273b = bArr;
    }

    public static int n(int i10, int i11, int i12) {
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

    public static C1273g r(int i10, int i11, byte[] bArr) {
        n(i10, i10 + i11, bArr.length);
        return new C1273g(f21271d.a(i10, i11, bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1273g) || size() != ((C1273g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C1273g)) {
            return obj.equals(this);
        }
        C1273g c1273g = (C1273g) obj;
        int i10 = this.f21272a;
        int i11 = c1273g.f21272a;
        if (i10 != 0 && i11 != 0 && i10 != i11) {
            return false;
        }
        int size = size();
        if (size > c1273g.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c1273g.size()) {
            StringBuilder l10 = j0.f.l(size, "Ran off end of other: 0, ", ", ");
            l10.append(c1273g.size());
            throw new IllegalArgumentException(l10.toString());
        }
        byte[] bArr = c1273g.f21273b;
        int t9 = t() + size;
        int t10 = t();
        int t11 = c1273g.t();
        while (t10 < t9) {
            if (this.f21273b[t10] != bArr[t11]) {
                return false;
            }
            t10++;
            t11++;
        }
        return true;
    }

    public byte f(int i10) {
        return this.f21273b[i10];
    }

    public final int hashCode() {
        int i10 = this.f21272a;
        if (i10 != 0) {
            return i10;
        }
        int size = size();
        int t9 = t();
        int i11 = size;
        for (int i12 = t9; i12 < t9 + size; i12++) {
            i11 = (i11 * 31) + this.f21273b[i12];
        }
        if (i11 == 0) {
            i11 = 1;
        }
        this.f21272a = i11;
        return i11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new Ak.w(this);
    }

    public void s(int i10, byte[] bArr) {
        System.arraycopy(this.f21273b, 0, bArr, 0, i10);
    }

    public int size() {
        return this.f21273b.length;
    }

    public int t() {
        return 0;
    }

    public final String toString() {
        C1273g c1271e;
        String sb2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb2 = Ol.l.x(this);
        } else {
            StringBuilder sb3 = new StringBuilder();
            int n = n(0, 47, size());
            if (n == 0) {
                c1271e = f21270c;
            } else {
                c1271e = new C1271e(t(), n, this.f21273b);
            }
            sb3.append(Ol.l.x(c1271e));
            sb3.append("...");
            sb2 = sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder("<ByteString@");
        sb4.append(hexString);
        sb4.append(" size=");
        sb4.append(size);
        sb4.append(" contents=\"");
        return A.B.q(sb4, sb2, "\">");
    }

    public byte w(int i10) {
        return this.f21273b[i10];
    }
}
