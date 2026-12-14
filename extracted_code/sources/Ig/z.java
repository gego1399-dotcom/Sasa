package Ig;

import Vl.C1019j;
import Vl.C1022m;
import Vl.InterfaceC1021l;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import xe.C5200d;

/* loaded from: classes4.dex */
public final class z extends y {
    public static final C1022m m;
    public static final C1022m n;

    /* renamed from: o, reason: collision with root package name */
    public static final C1022m f8076o;

    /* renamed from: p, reason: collision with root package name */
    public static final C1022m f8077p;

    /* renamed from: q, reason: collision with root package name */
    public static final C1022m f8078q;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC1021l f8079g;

    /* renamed from: h, reason: collision with root package name */
    public final C1019j f8080h;

    /* renamed from: i, reason: collision with root package name */
    public int f8081i;

    /* renamed from: j, reason: collision with root package name */
    public long f8082j;

    /* renamed from: k, reason: collision with root package name */
    public int f8083k;

    /* renamed from: l, reason: collision with root package name */
    public String f8084l;

    static {
        C1022m c1022m = C1022m.f17163d;
        m = C5200d.f("'\\");
        n = C5200d.f("\"\\");
        f8076o = C5200d.f("{}[]:, \n\t\r\f/\\;#=");
        f8077p = C5200d.f("\n\r");
        f8078q = C5200d.f("*/");
    }

    public z(InterfaceC1021l interfaceC1021l) {
        this.f8081i = 0;
        if (interfaceC1021l == null) {
            throw new NullPointerException("source == null");
        }
        this.f8079g = interfaceC1021l;
        this.f8080h = interfaceC1021l.y();
        g(6);
    }

    public final String C(C1022m c1022m) {
        StringBuilder sb2 = null;
        while (true) {
            long u12 = this.f8079g.u1(c1022m);
            if (u12 == -1) {
                k("Unterminated string");
                throw null;
            }
            C1019j c1019j = this.f8080h;
            if (c1019j.e(u12) != 92) {
                if (sb2 == null) {
                    String l10 = c1019j.l(u12, kotlin.text.a.f50919a);
                    c1019j.readByte();
                    return l10;
                }
                sb2.append(c1019j.l(u12, kotlin.text.a.f50919a));
                c1019j.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(c1019j.l(u12, kotlin.text.a.f50919a));
            c1019j.readByte();
            sb2.append(T());
        }
    }

    @Override // Ig.y
    public final void D() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 1) {
            g(3);
            this.f8081i = 0;
        } else {
            throw new C0533t("Expected BEGIN_OBJECT but was " + d() + " at path " + a());
        }
    }

    @Override // Ig.y
    public final void F() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 != 2) {
            throw new C0533t("Expected END_OBJECT but was " + d() + " at path " + a());
        }
        int i11 = this.f8070a;
        int i12 = i11 - 1;
        this.f8070a = i12;
        this.f8072c[i12] = null;
        int[] iArr = this.f8073d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f8081i = 0;
    }

    @Override // Ig.y
    public final void I0() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 != 4) {
            throw new C0533t("Expected END_ARRAY but was " + d() + " at path " + a());
        }
        int i11 = this.f8070a;
        this.f8070a = i11 - 1;
        int[] iArr = this.f8073d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f8081i = 0;
    }

    @Override // Ig.y
    public final void N() {
        if (this.f8075f) {
            throw new C0533t("Cannot skip unexpected " + d() + " at " + a());
        }
        int i10 = 0;
        do {
            int i11 = this.f8081i;
            if (i11 == 0) {
                i11 = o();
            }
            if (i11 == 3) {
                g(1);
            } else if (i11 == 1) {
                g(3);
            } else {
                if (i11 == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new C0533t("Expected a value but was " + d() + " at path " + a());
                    }
                    this.f8070a--;
                } else if (i11 == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new C0533t("Expected a value but was " + d() + " at path " + a());
                    }
                    this.f8070a--;
                } else {
                    C1019j c1019j = this.f8080h;
                    if (i11 == 14 || i11 == 10) {
                        long u12 = this.f8079g.u1(f8076o);
                        if (u12 == -1) {
                            u12 = c1019j.f17162b;
                        }
                        c1019j.skip(u12);
                    } else if (i11 == 9 || i11 == 13) {
                        X(n);
                    } else if (i11 == 8 || i11 == 12) {
                        X(m);
                    } else if (i11 == 17) {
                        c1019j.skip(this.f8083k);
                    } else if (i11 == 18) {
                        throw new C0533t("Expected a value but was " + d() + " at path " + a());
                    }
                }
                this.f8081i = 0;
            }
            i10++;
            this.f8081i = 0;
        } while (i10 != 0);
        int[] iArr = this.f8073d;
        int i12 = this.f8070a - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f8072c[i12] = "null";
    }

    @Override // Ig.y
    public final void N0() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 3) {
            g(1);
            this.f8073d[this.f8070a - 1] = 0;
            this.f8081i = 0;
        } else {
            throw new C0533t("Expected BEGIN_ARRAY but was " + d() + " at path " + a());
        }
    }

    public final String R() {
        long u12 = this.f8079g.u1(f8076o);
        C1019j c1019j = this.f8080h;
        if (u12 == -1) {
            return c1019j.m();
        }
        c1019j.getClass();
        return c1019j.l(u12, kotlin.text.a.f50919a);
    }

    public final char T() {
        int i10;
        InterfaceC1021l interfaceC1021l = this.f8079g;
        if (!interfaceC1021l.request(1L)) {
            k("Unterminated escape sequence");
            throw null;
        }
        C1019j c1019j = this.f8080h;
        byte readByte = c1019j.readByte();
        if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
            return (char) readByte;
        }
        if (readByte == 98) {
            return '\b';
        }
        if (readByte == 102) {
            return '\f';
        }
        if (readByte == 110) {
            return '\n';
        }
        if (readByte == 114) {
            return '\r';
        }
        if (readByte == 116) {
            return '\t';
        }
        if (readByte != 117) {
            if (this.f8074e) {
                return (char) readByte;
            }
            k("Invalid escape sequence: \\" + ((char) readByte));
            throw null;
        }
        if (!interfaceC1021l.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + a());
        }
        char c2 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte e10 = c1019j.e(i11);
            char c4 = (char) (c2 << 4);
            if (e10 >= 48 && e10 <= 57) {
                i10 = e10 - 48;
            } else if (e10 >= 97 && e10 <= 102) {
                i10 = e10 - 87;
            } else {
                if (e10 < 65 || e10 > 70) {
                    k("\\u".concat(c1019j.l(4L, kotlin.text.a.f50919a)));
                    throw null;
                }
                i10 = e10 - 55;
            }
            c2 = (char) (i10 + c4);
        }
        c1019j.skip(4L);
        return c2;
    }

    @Override // Ig.y
    public final String W0() {
        String l10;
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 10) {
            l10 = R();
        } else if (i10 == 9) {
            l10 = C(n);
        } else if (i10 == 8) {
            l10 = C(m);
        } else if (i10 == 11) {
            l10 = this.f8084l;
            this.f8084l = null;
        } else if (i10 == 16) {
            l10 = Long.toString(this.f8082j);
        } else {
            if (i10 != 17) {
                throw new C0533t("Expected a string but was " + d() + " at path " + a());
            }
            long j10 = this.f8083k;
            C1019j c1019j = this.f8080h;
            c1019j.getClass();
            l10 = c1019j.l(j10, kotlin.text.a.f50919a);
        }
        this.f8081i = 0;
        int[] iArr = this.f8073d;
        int i11 = this.f8070a - 1;
        iArr[i11] = iArr[i11] + 1;
        return l10;
    }

    public final void X(C1022m c1022m) {
        while (true) {
            long u12 = this.f8079g.u1(c1022m);
            if (u12 == -1) {
                k("Unterminated string");
                throw null;
            }
            C1019j c1019j = this.f8080h;
            if (c1019j.e(u12) != 92) {
                c1019j.skip(u12 + 1);
                return;
            } else {
                c1019j.skip(u12 + 1);
                T();
            }
        }
    }

    @Override // Ig.y
    public final boolean b() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 5) {
            this.f8081i = 0;
            int[] iArr = this.f8073d;
            int i11 = this.f8070a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (i10 == 6) {
            this.f8081i = 0;
            int[] iArr2 = this.f8073d;
            int i12 = this.f8070a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new C0533t("Expected a boolean but was " + d() + " at path " + a());
    }

    @Override // Ig.y
    public final void c() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 7) {
            this.f8081i = 0;
            int[] iArr = this.f8073d;
            int i11 = this.f8070a - 1;
            iArr[i11] = iArr[i11] + 1;
            return;
        }
        throw new C0533t("Expected null but was " + d() + " at path " + a());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f8081i = 0;
        this.f8071b[0] = 8;
        this.f8070a = 1;
        this.f8080h.a();
        this.f8079g.close();
    }

    @Override // Ig.y
    public final x d() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        switch (i10) {
            case 1:
                return x.f8061c;
            case 2:
                return x.f8062d;
            case 3:
                return x.f8059a;
            case 4:
                return x.f8060b;
            case 5:
            case 6:
                return x.f8066h;
            case 7:
                return x.f8067i;
            case 8:
            case 9:
            case 10:
            case 11:
                return x.f8064f;
            case 12:
            case 13:
            case 14:
            case 15:
                return x.f8063e;
            case 16:
            case 17:
                return x.f8065g;
            case 18:
                return x.f8068j;
            default:
                throw new AssertionError();
        }
    }

    @Override // Ig.y
    public final y e() {
        return new z(this);
    }

    @Override // Ig.y
    public final void f() {
        if (hasNext()) {
            this.f8084l = l0();
            this.f8081i = 11;
        }
    }

    @Override // Ig.y
    public final int h(w wVar) {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 < 12 || i10 > 15) {
            return -1;
        }
        if (i10 == 15) {
            return p(this.f8084l, wVar);
        }
        int k22 = this.f8079g.k2(wVar.f8058b);
        if (k22 != -1) {
            this.f8081i = 0;
            this.f8072c[this.f8070a - 1] = wVar.f8057a[k22];
            return k22;
        }
        String str = this.f8072c[this.f8070a - 1];
        String l02 = l0();
        int p10 = p(l02, wVar);
        if (p10 == -1) {
            this.f8081i = 15;
            this.f8084l = l02;
            this.f8072c[this.f8070a - 1] = str;
        }
        return p10;
    }

    @Override // Ig.y
    public final boolean hasNext() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        return (i10 == 2 || i10 == 4 || i10 == 18) ? false : true;
    }

    @Override // Ig.y
    public final int i(w wVar) {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 < 8 || i10 > 11) {
            return -1;
        }
        if (i10 == 11) {
            return q(this.f8084l, wVar);
        }
        int k22 = this.f8079g.k2(wVar.f8058b);
        if (k22 != -1) {
            this.f8081i = 0;
            int[] iArr = this.f8073d;
            int i11 = this.f8070a - 1;
            iArr[i11] = iArr[i11] + 1;
            return k22;
        }
        String W02 = W0();
        int q5 = q(W02, wVar);
        if (q5 == -1) {
            this.f8081i = 11;
            this.f8084l = W02;
            this.f8073d[this.f8070a - 1] = r0[r1] - 1;
        }
        return q5;
    }

    @Override // Ig.y
    public final void j() {
        if (this.f8075f) {
            x d7 = d();
            l0();
            throw new C0533t("Cannot skip unexpected " + d7 + " at " + a());
        }
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 14) {
            long u12 = this.f8079g.u1(f8076o);
            C1019j c1019j = this.f8080h;
            if (u12 == -1) {
                u12 = c1019j.f17162b;
            }
            c1019j.skip(u12);
        } else if (i10 == 13) {
            X(n);
        } else if (i10 == 12) {
            X(m);
        } else if (i10 != 15) {
            throw new C0533t("Expected a name but was " + d() + " at path " + a());
        }
        this.f8081i = 0;
        this.f8072c[this.f8070a - 1] = "null";
    }

    public final String l0() {
        String str;
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 14) {
            str = R();
        } else if (i10 == 13) {
            str = C(n);
        } else if (i10 == 12) {
            str = C(m);
        } else {
            if (i10 != 15) {
                throw new C0533t("Expected a name but was " + d() + " at path " + a());
            }
            str = this.f8084l;
            this.f8084l = null;
        }
        this.f8081i = 0;
        this.f8072c[this.f8070a - 1] = str;
        return str;
    }

    public final void m() {
        if (this.f8074e) {
            return;
        }
        k("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // Ig.y
    public final double nextDouble() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 16) {
            this.f8081i = 0;
            int[] iArr = this.f8073d;
            int i11 = this.f8070a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f8082j;
        }
        if (i10 == 17) {
            long j10 = this.f8083k;
            C1019j c1019j = this.f8080h;
            c1019j.getClass();
            this.f8084l = c1019j.l(j10, kotlin.text.a.f50919a);
        } else if (i10 == 9) {
            this.f8084l = C(n);
        } else if (i10 == 8) {
            this.f8084l = C(m);
        } else if (i10 == 10) {
            this.f8084l = R();
        } else if (i10 != 11) {
            throw new C0533t("Expected a double but was " + d() + " at path " + a());
        }
        this.f8081i = 11;
        try {
            double parseDouble = Double.parseDouble(this.f8084l);
            if (!this.f8074e && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
                throw new u("JSON forbids NaN and infinities: " + parseDouble + " at path " + a());
            }
            this.f8084l = null;
            this.f8081i = 0;
            int[] iArr2 = this.f8073d;
            int i12 = this.f8070a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new C0533t("Expected a double but was " + this.f8084l + " at path " + a());
        }
    }

    @Override // Ig.y
    public final int nextInt() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 16) {
            long j10 = this.f8082j;
            int i11 = (int) j10;
            if (j10 == i11) {
                this.f8081i = 0;
                int[] iArr = this.f8073d;
                int i12 = this.f8070a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new C0533t("Expected an int but was " + this.f8082j + " at path " + a());
        }
        if (i10 == 17) {
            long j11 = this.f8083k;
            C1019j c1019j = this.f8080h;
            c1019j.getClass();
            this.f8084l = c1019j.l(j11, kotlin.text.a.f50919a);
        } else if (i10 == 9 || i10 == 8) {
            String C9 = i10 == 9 ? C(n) : C(m);
            this.f8084l = C9;
            try {
                int parseInt = Integer.parseInt(C9);
                this.f8081i = 0;
                int[] iArr2 = this.f8073d;
                int i13 = this.f8070a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i10 != 11) {
            throw new C0533t("Expected an int but was " + d() + " at path " + a());
        }
        this.f8081i = 11;
        try {
            double parseDouble = Double.parseDouble(this.f8084l);
            int i14 = (int) parseDouble;
            if (i14 != parseDouble) {
                throw new C0533t("Expected an int but was " + this.f8084l + " at path " + a());
            }
            this.f8084l = null;
            this.f8081i = 0;
            int[] iArr3 = this.f8073d;
            int i15 = this.f8070a - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        } catch (NumberFormatException unused2) {
            throw new C0533t("Expected an int but was " + this.f8084l + " at path " + a());
        }
    }

    @Override // Ig.y
    public final long nextLong() {
        int i10 = this.f8081i;
        if (i10 == 0) {
            i10 = o();
        }
        if (i10 == 16) {
            this.f8081i = 0;
            int[] iArr = this.f8073d;
            int i11 = this.f8070a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f8082j;
        }
        if (i10 == 17) {
            long j10 = this.f8083k;
            C1019j c1019j = this.f8080h;
            c1019j.getClass();
            this.f8084l = c1019j.l(j10, kotlin.text.a.f50919a);
        } else if (i10 == 9 || i10 == 8) {
            String C9 = i10 == 9 ? C(n) : C(m);
            this.f8084l = C9;
            try {
                long parseLong = Long.parseLong(C9);
                this.f8081i = 0;
                int[] iArr2 = this.f8073d;
                int i12 = this.f8070a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else if (i10 != 11) {
            throw new C0533t("Expected a long but was " + d() + " at path " + a());
        }
        this.f8081i = 11;
        try {
            long longValueExact = new BigDecimal(this.f8084l).longValueExact();
            this.f8084l = null;
            this.f8081i = 0;
            int[] iArr3 = this.f8073d;
            int i13 = this.f8070a - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return longValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            throw new C0533t("Expected a long but was " + this.f8084l + " at path " + a());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01cf, code lost:
    
        r8 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d5, code lost:
    
        r23.f8082j = r8;
        r11.skip(r4);
        r10 = 16;
        r23.f8081i = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d2, code lost:
    
        r8 = -r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c5, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01e0, code lost:
    
        if (r2 == r3) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e3, code lost:
    
        if (r2 == 4) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01e6, code lost:
    
        if (r2 != 7) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01e8, code lost:
    
        r23.f8083k = r4;
        r10 = 17;
        r23.f8081i = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b5, code lost:
    
        if (u(r7) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0146, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b8, code lost:
    
        if (r2 != 2) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ba, code lost:
    
        if (r5 == 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c0, code lost:
    
        if (r18 != Long.MIN_VALUE) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01c2, code lost:
    
        if (r6 == 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c9, code lost:
    
        if (r18 != r16) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01cb, code lost:
    
        if (r6 != 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01cd, code lost:
    
        if (r6 == 0) goto L153;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0216 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int o() {
        /*
            Method dump skipped, instructions count: 733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.z.o():int");
    }

    public final int p(String str, w wVar) {
        int length = wVar.f8057a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(wVar.f8057a[i10])) {
                this.f8081i = 0;
                this.f8072c[this.f8070a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    public final int q(String str, w wVar) {
        int length = wVar.f8057a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(wVar.f8057a[i10])) {
                this.f8081i = 0;
                int[] iArr = this.f8073d;
                int i11 = this.f8070a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
        }
        return -1;
    }

    public final String toString() {
        return "JsonReader(" + this.f8079g + ")";
    }

    public final boolean u(int i10) {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r1.skip(r3);
        r2 = Ig.z.f8077p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r6 != 47) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        if (r6 != 35) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0090, code lost:
    
        m();
        r5 = r5.u1(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0099, code lost:
    
        if (r5 == (-1)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
    
        r1.skip(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009d, code lost:
    
        r5 = r1.f17162b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0039, code lost:
    
        if (r5.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x003d, code lost:
    
        m();
        r10 = r1.e(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
    
        if (r10 == 42) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
    
        r1.readByte();
        r1.readByte();
        r5 = r5.i2(Ig.z.f8078q);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        if (r5 == (-1)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (r3 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0076, code lost:
    
        r5 = r5 + r2.f17164a.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007e, code lost:
    
        r1.skip(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        if (r3 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        k("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007c, code lost:
    
        r5 = r1.f17162b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0073, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0048, code lost:
    
        if (r10 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x004b, code lost:
    
        r1.readByte();
        r1.readByte();
        r5 = r5.u1(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0057, code lost:
    
        if (r5 == (-1)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0059, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005d, code lost:
    
        r1.skip(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x005b, code lost:
    
        r5 = r1.f17162b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int v(boolean r13) {
        /*
            r12 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            int r2 = r1 + 1
            long r3 = (long) r2
            Vl.l r5 = r12.f8079g
            boolean r3 = r5.request(r3)
            if (r3 == 0) goto La8
            long r3 = (long) r1
            Vl.j r1 = r12.f8080h
            byte r6 = r1.e(r3)
            r7 = 10
            if (r6 == r7) goto La5
            r7 = 32
            if (r6 == r7) goto La5
            r7 = 13
            if (r6 == r7) goto La5
            r7 = 9
            if (r6 != r7) goto L26
            goto La5
        L26:
            r1.skip(r3)
            Vl.m r2 = Ig.z.f8077p
            r3 = -1
            r7 = 1
            r9 = 47
            if (r6 != r9) goto L8c
            r10 = 2
            boolean r10 = r5.request(r10)
            if (r10 != 0) goto L3d
            goto La4
        L3d:
            r12.m()
            byte r10 = r1.e(r7)
            r11 = 42
            if (r10 == r11) goto L61
            if (r10 == r9) goto L4b
            goto La4
        L4b:
            r1.readByte()
            r1.readByte()
            long r5 = r5.u1(r2)
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L5b
            long r5 = r5 + r7
            goto L5d
        L5b:
            long r5 = r1.f17162b
        L5d:
            r1.skip(r5)
            goto L1
        L61:
            r1.readByte()
            r1.readByte()
            Vl.m r2 = Ig.z.f8078q
            long r5 = r5.i2(r2)
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto L73
            r3 = 1
            goto L74
        L73:
            r3 = r0
        L74:
            if (r3 == 0) goto L7c
            byte[] r2 = r2.f17164a
            int r2 = r2.length
            long r7 = (long) r2
            long r5 = r5 + r7
            goto L7e
        L7c:
            long r5 = r1.f17162b
        L7e:
            r1.skip(r5)
            if (r3 == 0) goto L85
            goto L1
        L85:
            java.lang.String r13 = "Unterminated comment"
            r12.k(r13)
            r13 = 0
            throw r13
        L8c:
            r9 = 35
            if (r6 != r9) goto La4
            r12.m()
            long r5 = r5.u1(r2)
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L9d
            long r5 = r5 + r7
            goto L9f
        L9d:
            long r5 = r1.f17162b
        L9f:
            r1.skip(r5)
            goto L1
        La4:
            return r6
        La5:
            r1 = r2
            goto L2
        La8:
            if (r13 != 0) goto Lac
            r13 = -1
            return r13
        Lac:
            java.io.EOFException r13 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.z.v(boolean):int");
    }

    public z(z zVar) {
        super(zVar);
        this.f8081i = 0;
        Vl.E peek = zVar.f8079g.peek();
        this.f8079g = peek;
        this.f8080h = peek.f17114b;
        this.f8081i = zVar.f8081i;
        this.f8082j = zVar.f8082j;
        this.f8083k = zVar.f8083k;
        this.f8084l = zVar.f8084l;
        try {
            peek.n(zVar.f8080h.f17162b);
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
