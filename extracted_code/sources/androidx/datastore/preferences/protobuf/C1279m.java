package androidx.datastore.preferences.protobuf;

import Vl.C1018i;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1279m extends za.f {

    /* renamed from: h, reason: collision with root package name */
    public static final Logger f21299h = Logger.getLogger(C1279m.class.getName());

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f21300i = n0.f21311e;

    /* renamed from: c, reason: collision with root package name */
    public J f21301c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f21302d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21303e;

    /* renamed from: f, reason: collision with root package name */
    public int f21304f;

    /* renamed from: g, reason: collision with root package name */
    public final C1018i f21305g;

    public C1279m(C1018i c1018i, int i10) {
        super(12);
        if (i10 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i10, 20);
        this.f21302d = new byte[max];
        this.f21303e = max;
        this.f21305g = c1018i;
    }

    public static int c1(int i10, C1273g c1273g) {
        int e12 = e1(i10);
        int size = c1273g.size();
        return f1(size) + size + e12;
    }

    public static int d1(String str) {
        int length;
        try {
            length = q0.a(str);
        } catch (p0 unused) {
            length = str.getBytes(B.f21200a).length;
        }
        return f1(length) + length;
    }

    public static int e1(int i10) {
        return f1(i10 << 3);
    }

    public static int f1(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int g1(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public final void A1(int i10, long j10) {
        i1(20);
        Z0(i10, 0);
        b1(j10);
    }

    public final void B1(long j10) {
        i1(10);
        b1(j10);
    }

    @Override // za.f
    public final void M0(int i10, int i11, byte[] bArr) {
        k1(bArr, i10, i11);
    }

    public final void X0(int i10) {
        int i11 = this.f21304f;
        int i12 = i11 + 1;
        this.f21304f = i12;
        byte[] bArr = this.f21302d;
        bArr[i11] = (byte) (i10 & 255);
        int i13 = i11 + 2;
        this.f21304f = i13;
        bArr[i12] = (byte) ((i10 >> 8) & 255);
        int i14 = i11 + 3;
        this.f21304f = i14;
        bArr[i13] = (byte) ((i10 >> 16) & 255);
        this.f21304f = i11 + 4;
        bArr[i14] = (byte) ((i10 >> 24) & 255);
    }

    public final void Y0(long j10) {
        int i10 = this.f21304f;
        int i11 = i10 + 1;
        this.f21304f = i11;
        byte[] bArr = this.f21302d;
        bArr[i10] = (byte) (j10 & 255);
        int i12 = i10 + 2;
        this.f21304f = i12;
        bArr[i11] = (byte) ((j10 >> 8) & 255);
        int i13 = i10 + 3;
        this.f21304f = i13;
        bArr[i12] = (byte) ((j10 >> 16) & 255);
        int i14 = i10 + 4;
        this.f21304f = i14;
        bArr[i13] = (byte) (255 & (j10 >> 24));
        int i15 = i10 + 5;
        this.f21304f = i15;
        bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
        int i16 = i10 + 6;
        this.f21304f = i16;
        bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
        int i17 = i10 + 7;
        this.f21304f = i17;
        bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
        this.f21304f = i10 + 8;
        bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
    }

    public final void Z0(int i10, int i11) {
        a1((i10 << 3) | i11);
    }

    public final void a1(int i10) {
        boolean z5 = f21300i;
        byte[] bArr = this.f21302d;
        if (z5) {
            while ((i10 & (-128)) != 0) {
                int i11 = this.f21304f;
                this.f21304f = i11 + 1;
                n0.j(bArr, i11, (byte) ((i10 | 128) & 255));
                i10 >>>= 7;
            }
            int i12 = this.f21304f;
            this.f21304f = i12 + 1;
            n0.j(bArr, i12, (byte) i10);
            return;
        }
        while ((i10 & (-128)) != 0) {
            int i13 = this.f21304f;
            this.f21304f = i13 + 1;
            bArr[i13] = (byte) ((i10 | 128) & 255);
            i10 >>>= 7;
        }
        int i14 = this.f21304f;
        this.f21304f = i14 + 1;
        bArr[i14] = (byte) i10;
    }

    public final void b1(long j10) {
        boolean z5 = f21300i;
        byte[] bArr = this.f21302d;
        if (z5) {
            while ((j10 & (-128)) != 0) {
                int i10 = this.f21304f;
                this.f21304f = i10 + 1;
                n0.j(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                j10 >>>= 7;
            }
            int i11 = this.f21304f;
            this.f21304f = i11 + 1;
            n0.j(bArr, i11, (byte) j10);
            return;
        }
        while ((j10 & (-128)) != 0) {
            int i12 = this.f21304f;
            this.f21304f = i12 + 1;
            bArr[i12] = (byte) ((((int) j10) | 128) & 255);
            j10 >>>= 7;
        }
        int i13 = this.f21304f;
        this.f21304f = i13 + 1;
        bArr[i13] = (byte) j10;
    }

    public final void h1() {
        this.f21305g.write(this.f21302d, 0, this.f21304f);
        this.f21304f = 0;
    }

    public final void i1(int i10) {
        if (this.f21303e - this.f21304f < i10) {
            h1();
        }
    }

    public final void j1(byte b7) {
        if (this.f21304f == this.f21303e) {
            h1();
        }
        int i10 = this.f21304f;
        this.f21304f = i10 + 1;
        this.f21302d[i10] = b7;
    }

    public final void k1(byte[] bArr, int i10, int i11) {
        int i12 = this.f21304f;
        int i13 = this.f21303e;
        int i14 = i13 - i12;
        byte[] bArr2 = this.f21302d;
        if (i14 >= i11) {
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            this.f21304f += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i12, i14);
        int i15 = i10 + i14;
        int i16 = i11 - i14;
        this.f21304f = i13;
        h1();
        if (i16 > i13) {
            this.f21305g.write(bArr, i15, i16);
        } else {
            System.arraycopy(bArr, i15, bArr2, 0, i16);
            this.f21304f = i16;
        }
    }

    public final void l1(int i10, boolean z5) {
        i1(11);
        Z0(i10, 0);
        byte b7 = z5 ? (byte) 1 : (byte) 0;
        int i11 = this.f21304f;
        this.f21304f = i11 + 1;
        this.f21302d[i11] = b7;
    }

    public final void m1(int i10, C1273g c1273g) {
        x1(i10, 2);
        n1(c1273g);
    }

    public final void n1(C1273g c1273g) {
        z1(c1273g.size());
        M0(c1273g.t(), c1273g.size(), c1273g.f21273b);
    }

    public final void o1(int i10, int i11) {
        i1(14);
        Z0(i10, 5);
        X0(i11);
    }

    public final void p1(int i10) {
        i1(4);
        X0(i10);
    }

    public final void q1(int i10, long j10) {
        i1(18);
        Z0(i10, 1);
        Y0(j10);
    }

    public final void r1(long j10) {
        i1(8);
        Y0(j10);
    }

    public final void s1(int i10, int i11) {
        i1(20);
        Z0(i10, 0);
        if (i11 >= 0) {
            a1(i11);
        } else {
            b1(i11);
        }
    }

    public final void t1(int i10) {
        if (i10 >= 0) {
            z1(i10);
        } else {
            B1(i10);
        }
    }

    public final void u1(int i10, AbstractC1267a abstractC1267a, a0 a0Var) {
        x1(i10, 2);
        z1(abstractC1267a.a(a0Var));
        a0Var.e(abstractC1267a, this.f21301c);
    }

    public final void v1(int i10, String str) {
        x1(i10, 2);
        w1(str);
    }

    public final void w1(String str) {
        try {
            int length = str.length() * 3;
            int f12 = f1(length);
            int i10 = f12 + length;
            int i11 = this.f21303e;
            if (i10 > i11) {
                byte[] bArr = new byte[length];
                int O6 = q0.f21318a.O(str, bArr, 0, length);
                z1(O6);
                k1(bArr, 0, O6);
                return;
            }
            if (i10 > i11 - this.f21304f) {
                h1();
            }
            int f13 = f1(str.length());
            int i12 = this.f21304f;
            byte[] bArr2 = this.f21302d;
            try {
                try {
                    if (f13 == f12) {
                        int i13 = i12 + f13;
                        this.f21304f = i13;
                        int O10 = q0.f21318a.O(str, bArr2, i13, i11 - i13);
                        this.f21304f = i12;
                        a1((O10 - i12) - f13);
                        this.f21304f = O10;
                    } else {
                        int a2 = q0.a(str);
                        a1(a2);
                        this.f21304f = q0.f21318a.O(str, bArr2, this.f21304f, a2);
                    }
                } catch (p0 e10) {
                    this.f21304f = i12;
                    throw e10;
                }
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new C1278l(e11);
            }
        } catch (p0 e12) {
            f21299h.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e12);
            byte[] bytes = str.getBytes(B.f21200a);
            try {
                z1(bytes.length);
                M0(0, bytes.length, bytes);
            } catch (IndexOutOfBoundsException e13) {
                throw new C1278l(e13);
            }
        }
    }

    public final void x1(int i10, int i11) {
        z1((i10 << 3) | i11);
    }

    public final void y1(int i10, int i11) {
        i1(20);
        Z0(i10, 0);
        a1(i11);
    }

    public final void z1(int i10) {
        i1(5);
        a1(i10);
    }
}
