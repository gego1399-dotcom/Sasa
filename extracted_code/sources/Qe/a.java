package Qe;

import A.B;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Reader;
import java.util.Arrays;
import x5.f;

/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Reader f12874a;

    /* renamed from: i, reason: collision with root package name */
    public long f12882i;

    /* renamed from: j, reason: collision with root package name */
    public int f12883j;

    /* renamed from: k, reason: collision with root package name */
    public String f12884k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f12885l;
    public String[] n;

    /* renamed from: o, reason: collision with root package name */
    public int[] f12886o;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12875b = false;

    /* renamed from: c, reason: collision with root package name */
    public final char[] f12876c = new char[1024];

    /* renamed from: d, reason: collision with root package name */
    public int f12877d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f12878e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f12879f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f12880g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f12881h = 0;
    public int m = 1;

    static {
        f.f57416c = new f(5);
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f12885l = iArr;
        iArr[0] = 6;
        this.n = new String[32];
        this.f12886o = new int[32];
        this.f12874a = reader;
    }

    public final void D() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 1) {
            m(3);
            this.f12881h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + B.E(l()) + f());
        }
    }

    public final void F() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + B.E(l()) + f());
        }
        int i11 = this.m;
        int i12 = i11 - 1;
        this.m = i12;
        this.n[i12] = null;
        int[] iArr = this.f12886o;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f12881h = 0;
    }

    public final void I0() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + B.E(l()) + f());
        }
        int i11 = this.m;
        this.m = i11 - 1;
        int[] iArr = this.f12886o;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f12881h = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i10 = 0;
        do {
            int i11 = this.f12881h;
            if (i11 == 0) {
                i11 = b();
            }
            switch (i11) {
                case 1:
                    m(3);
                    i10++;
                    this.f12881h = 0;
                    break;
                case 2:
                    if (i10 == 0) {
                        this.n[this.m - 1] = null;
                    }
                    this.m--;
                    i10--;
                    this.f12881h = 0;
                    break;
                case 3:
                    m(1);
                    i10++;
                    this.f12881h = 0;
                    break;
                case 4:
                    this.m--;
                    i10--;
                    this.f12881h = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f12881h = 0;
                    break;
                case 8:
                    p('\'');
                    this.f12881h = 0;
                    break;
                case 9:
                    p('\"');
                    this.f12881h = 0;
                    break;
                case 10:
                    u();
                    this.f12881h = 0;
                    break;
                case 12:
                    p('\'');
                    if (i10 == 0) {
                        this.n[this.m - 1] = "<skipped>";
                    }
                    this.f12881h = 0;
                    break;
                case 13:
                    p('\"');
                    if (i10 == 0) {
                        this.n[this.m - 1] = "<skipped>";
                    }
                    this.f12881h = 0;
                    break;
                case 14:
                    u();
                    if (i10 == 0) {
                        this.n[this.m - 1] = "<skipped>";
                    }
                    this.f12881h = 0;
                    break;
                case 16:
                    this.f12877d += this.f12883j;
                    this.f12881h = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i10 > 0);
        int[] iArr = this.f12886o;
        int i12 = this.m - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    public final void N0() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 3) {
            m(1);
            this.f12886o[this.m - 1] = 0;
            this.f12881h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + B.E(l()) + f());
        }
    }

    public final String W0() {
        String str;
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 10) {
            str = k();
        } else if (i10 == 8) {
            str = j('\'');
        } else if (i10 == 9) {
            str = j('\"');
        } else if (i10 == 11) {
            str = this.f12884k;
            this.f12884k = null;
        } else if (i10 == 15) {
            str = Long.toString(this.f12882i);
        } else {
            if (i10 != 16) {
                throw new IllegalStateException("Expected a string but was " + B.E(l()) + f());
            }
            str = new String(this.f12876c, this.f12877d, this.f12883j);
            this.f12877d += this.f12883j;
        }
        this.f12881h = 0;
        int[] iArr = this.f12886o;
        int i11 = this.m - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    public final void a() {
        if (this.f12875b) {
            return;
        }
        v("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x020f, code lost:
    
        if (e(r12) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01a0, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0212, code lost:
    
        if (r5 != 2) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0214, code lost:
    
        if (r10 == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x021a, code lost:
    
        if (r1 != Long.MIN_VALUE) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x021c, code lost:
    
        if (r17 == 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0223, code lost:
    
        if (r1 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0225, code lost:
    
        if (r17 != 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0227, code lost:
    
        if (r17 == 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022a, code lost:
    
        r1 = -r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x022b, code lost:
    
        r24.f12882i = r1;
        r24.f12877d += r7;
        r9 = 15;
        r24.f12881h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x021f, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0237, code lost:
    
        if (r5 == r13) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x023a, code lost:
    
        if (r5 == 4) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023d, code lost:
    
        if (r5 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x023f, code lost:
    
        r24.f12883j = r7;
        r9 = 16;
        r24.f12881h = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0267 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b() {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qe.a.b():int");
    }

    public final boolean c(int i10) {
        int i11;
        int i12;
        int i13 = this.f12880g;
        int i14 = this.f12877d;
        this.f12880g = i13 - i14;
        int i15 = this.f12878e;
        char[] cArr = this.f12876c;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f12878e = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f12878e = 0;
        }
        this.f12877d = 0;
        do {
            int i17 = this.f12878e;
            int read = this.f12874a.read(cArr, i17, cArr.length - i17);
            if (read == -1) {
                return false;
            }
            i11 = this.f12878e + read;
            this.f12878e = i11;
            if (this.f12879f == 0 && (i12 = this.f12880g) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f12877d++;
                this.f12880g = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12881h = 0;
        this.f12885l[0] = 8;
        this.m = 1;
        this.f12874a.close();
    }

    public final String d(boolean z5) {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = 0;
        while (true) {
            int i11 = this.m;
            if (i10 >= i11) {
                return sb2.toString();
            }
            int i12 = this.f12885l[i10];
            if (i12 == 1 || i12 == 2) {
                int i13 = this.f12886o[i10];
                if (z5 && i13 > 0 && i10 == i11 - 1) {
                    i13--;
                }
                sb2.append('[');
                sb2.append(i13);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = this.n[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i10++;
        }
    }

    public final boolean e(char c2) {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        a();
        return false;
    }

    public final String f() {
        StringBuilder k10 = j0.f.k(this.f12879f + 1, (this.f12877d - this.f12880g) + 1, " at line ", " column ", " path ");
        k10.append(d(false));
        return k10.toString();
    }

    public final boolean g() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 5) {
            this.f12881h = 0;
            int[] iArr = this.f12886o;
            int i11 = this.m - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (i10 != 6) {
            throw new IllegalStateException("Expected a boolean but was " + B.E(l()) + f());
        }
        this.f12881h = 0;
        int[] iArr2 = this.f12886o;
        int i12 = this.m - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return false;
    }

    public final int h(boolean z5) {
        char c2;
        int i10 = this.f12877d;
        int i11 = this.f12878e;
        while (true) {
            if (i10 == i11) {
                this.f12877d = i10;
                if (!c(1)) {
                    if (!z5) {
                        return -1;
                    }
                    throw new EOFException("End of input" + f());
                }
                i10 = this.f12877d;
                i11 = this.f12878e;
            }
            int i12 = i10 + 1;
            char[] cArr = this.f12876c;
            c2 = cArr[i10];
            if (c2 == '\n') {
                this.f12879f++;
                this.f12880g = i12;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.f12877d = i12;
                    if (i12 == i11) {
                        this.f12877d = i10;
                        boolean c4 = c(2);
                        this.f12877d++;
                        if (!c4) {
                            break;
                        }
                    }
                    a();
                    int i13 = this.f12877d;
                    char c10 = cArr[i13];
                    if (c10 == '*') {
                        this.f12877d = i13 + 1;
                        while (true) {
                            if (this.f12877d + 2 > this.f12878e && !c(2)) {
                                v("Unterminated comment");
                                throw null;
                            }
                            int i14 = this.f12877d;
                            if (cArr[i14] != '\n') {
                                for (int i15 = 0; i15 < 2; i15++) {
                                    if (cArr[this.f12877d + i15] != "*/".charAt(i15)) {
                                        break;
                                    }
                                }
                                i10 = this.f12877d + 2;
                                i11 = this.f12878e;
                                break;
                            }
                            this.f12879f++;
                            this.f12880g = i14 + 1;
                            this.f12877d++;
                        }
                    } else {
                        if (c10 != '/') {
                            break;
                        }
                        this.f12877d = i13 + 1;
                        q();
                        i10 = this.f12877d;
                        i11 = this.f12878e;
                    }
                } else {
                    if (c2 != '#') {
                        this.f12877d = i12;
                        return c2;
                    }
                    this.f12877d = i12;
                    a();
                    q();
                    i10 = this.f12877d;
                    i11 = this.f12878e;
                }
            }
            i10 = i12;
        }
        return c2;
    }

    public final boolean hasNext() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        return (i10 == 2 || i10 == 4 || i10 == 17) ? false : true;
    }

    public final void i() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 != 7) {
            throw new IllegalStateException("Expected null but was " + B.E(l()) + f());
        }
        this.f12881h = 0;
        int[] iArr = this.f12886o;
        int i11 = this.m - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f12877d = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        r1.append(r7, r3, r2 - r3);
        r10.f12877d = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String j(char r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10.f12877d
            int r3 = r10.f12878e
        L6:
            r4 = r3
            r3 = r2
        L8:
            r5 = 16
            r6 = 1
            char[] r7 = r10.f12876c
            if (r2 >= r4) goto L5b
            int r8 = r2 + 1
            char r2 = r7[r2]
            if (r2 != r11) goto L29
            r10.f12877d = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L21
            java.lang.String r11 = new java.lang.String
            r11.<init>(r7, r3, r8)
            return r11
        L21:
            r1.append(r7, r3, r8)
            java.lang.String r11 = r1.toString()
            return r11
        L29:
            r9 = 92
            if (r2 != r9) goto L4e
            r10.f12877d = r8
            int r8 = r8 - r3
            int r2 = r8 + (-1)
            if (r1 != 0) goto L3f
            int r8 = r8 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r8, r5)
            r1.<init>(r4)
        L3f:
            r1.append(r7, r3, r2)
            char r2 = r10.o()
            r1.append(r2)
            int r2 = r10.f12877d
            int r3 = r10.f12878e
            goto L6
        L4e:
            r5 = 10
            if (r2 != r5) goto L59
            int r2 = r10.f12879f
            int r2 = r2 + r6
            r10.f12879f = r2
            r10.f12880g = r8
        L59:
            r2 = r8
            goto L8
        L5b:
            if (r1 != 0) goto L6b
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6b:
            int r4 = r2 - r3
            r1.append(r7, r3, r4)
            r10.f12877d = r2
            boolean r2 = r10.c(r6)
            if (r2 == 0) goto L79
            goto L2
        L79:
            java.lang.String r11 = "Unterminated string"
            r10.v(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Qe.a.j(char):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        a();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String k() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r7.f12877d
            int r4 = r3 + r2
            int r5 = r7.f12878e
            char[] r6 = r7.f12876c
            if (r4 >= r5) goto L4e
            int r3 = r3 + r2
            char r3 = r6[r3]
            r4 = 9
            if (r3 == r4) goto L5a
            r4 = 10
            if (r3 == r4) goto L5a
            r4 = 12
            if (r3 == r4) goto L5a
            r4 = 13
            if (r3 == r4) goto L5a
            r4 = 32
            if (r3 == r4) goto L5a
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5a
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5a
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5a
            r4 = 58
            if (r3 == r4) goto L5a
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5a;
                case 92: goto L4a;
                case 93: goto L5a;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r7.a()
            goto L5a
        L4e:
            int r3 = r6.length
            if (r2 >= r3) goto L5c
            int r3 = r2 + 1
            boolean r3 = r7.c(r3)
            if (r3 == 0) goto L5a
            goto L3
        L5a:
            r1 = r2
            goto L7a
        L5c:
            if (r0 != 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L69:
            int r3 = r7.f12877d
            r0.append(r6, r3, r2)
            int r3 = r7.f12877d
            int r3 = r3 + r2
            r7.f12877d = r3
            r2 = 1
            boolean r2 = r7.c(r2)
            if (r2 != 0) goto L2
        L7a:
            if (r0 != 0) goto L84
            java.lang.String r0 = new java.lang.String
            int r2 = r7.f12877d
            r0.<init>(r6, r2, r1)
            goto L8d
        L84:
            int r2 = r7.f12877d
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L8d:
            int r2 = r7.f12877d
            int r2 = r2 + r1
            r7.f12877d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Qe.a.k():java.lang.String");
    }

    public final int l() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        switch (i10) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final String l0() {
        String j10;
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 14) {
            j10 = k();
        } else if (i10 == 12) {
            j10 = j('\'');
        } else {
            if (i10 != 13) {
                throw new IllegalStateException("Expected a name but was " + B.E(l()) + f());
            }
            j10 = j('\"');
        }
        this.f12881h = 0;
        this.n[this.m - 1] = j10;
        return j10;
    }

    public final void m(int i10) {
        int i11 = this.m;
        int[] iArr = this.f12885l;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f12885l = Arrays.copyOf(iArr, i12);
            this.f12886o = Arrays.copyOf(this.f12886o, i12);
            this.n = (String[]) Arrays.copyOf(this.n, i12);
        }
        int[] iArr2 = this.f12885l;
        int i13 = this.m;
        this.m = i13 + 1;
        iArr2[i13] = i10;
    }

    public final double nextDouble() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 15) {
            this.f12881h = 0;
            int[] iArr = this.f12886o;
            int i11 = this.m - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f12882i;
        }
        if (i10 == 16) {
            this.f12884k = new String(this.f12876c, this.f12877d, this.f12883j);
            this.f12877d += this.f12883j;
        } else if (i10 == 8 || i10 == 9) {
            this.f12884k = j(i10 == 8 ? '\'' : '\"');
        } else if (i10 == 10) {
            this.f12884k = k();
        } else if (i10 != 11) {
            throw new IllegalStateException("Expected a double but was " + B.E(l()) + f());
        }
        this.f12881h = 11;
        double parseDouble = Double.parseDouble(this.f12884k);
        if (!this.f12875b && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new c("JSON forbids NaN and infinities: " + parseDouble + f());
        }
        this.f12884k = null;
        this.f12881h = 0;
        int[] iArr2 = this.f12886o;
        int i12 = this.m - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return parseDouble;
    }

    public final int nextInt() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 15) {
            long j10 = this.f12882i;
            int i11 = (int) j10;
            if (j10 != i11) {
                throw new NumberFormatException("Expected an int but was " + this.f12882i + f());
            }
            this.f12881h = 0;
            int[] iArr = this.f12886o;
            int i12 = this.m - 1;
            iArr[i12] = iArr[i12] + 1;
            return i11;
        }
        if (i10 == 16) {
            this.f12884k = new String(this.f12876c, this.f12877d, this.f12883j);
            this.f12877d += this.f12883j;
        } else {
            if (i10 != 8 && i10 != 9 && i10 != 10) {
                throw new IllegalStateException("Expected an int but was " + B.E(l()) + f());
            }
            if (i10 == 10) {
                this.f12884k = k();
            } else {
                this.f12884k = j(i10 == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.f12884k);
                this.f12881h = 0;
                int[] iArr2 = this.f12886o;
                int i13 = this.m - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12881h = 11;
        double parseDouble = Double.parseDouble(this.f12884k);
        int i14 = (int) parseDouble;
        if (i14 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f12884k + f());
        }
        this.f12884k = null;
        this.f12881h = 0;
        int[] iArr3 = this.f12886o;
        int i15 = this.m - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    public final long nextLong() {
        int i10 = this.f12881h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 15) {
            this.f12881h = 0;
            int[] iArr = this.f12886o;
            int i11 = this.m - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f12882i;
        }
        if (i10 == 16) {
            this.f12884k = new String(this.f12876c, this.f12877d, this.f12883j);
            this.f12877d += this.f12883j;
        } else {
            if (i10 != 8 && i10 != 9 && i10 != 10) {
                throw new IllegalStateException("Expected a long but was " + B.E(l()) + f());
            }
            if (i10 == 10) {
                this.f12884k = k();
            } else {
                this.f12884k = j(i10 == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = Long.parseLong(this.f12884k);
                this.f12881h = 0;
                int[] iArr2 = this.f12886o;
                int i12 = this.m - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12881h = 11;
        double parseDouble = Double.parseDouble(this.f12884k);
        long j10 = (long) parseDouble;
        if (j10 != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f12884k + f());
        }
        this.f12884k = null;
        this.f12881h = 0;
        int[] iArr3 = this.f12886o;
        int i13 = this.m - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return j10;
    }

    public final char o() {
        int i10;
        if (this.f12877d == this.f12878e && !c(1)) {
            v("Unterminated escape sequence");
            throw null;
        }
        int i11 = this.f12877d;
        int i12 = i11 + 1;
        this.f12877d = i12;
        char[] cArr = this.f12876c;
        char c2 = cArr[i11];
        if (c2 == '\n') {
            this.f12879f++;
            this.f12880g = i12;
            return c2;
        }
        if (c2 == '\"' || c2 == '\'' || c2 == '/' || c2 == '\\') {
            return c2;
        }
        if (c2 == 'b') {
            return '\b';
        }
        if (c2 == 'f') {
            return '\f';
        }
        if (c2 == 'n') {
            return '\n';
        }
        if (c2 == 'r') {
            return '\r';
        }
        if (c2 == 't') {
            return '\t';
        }
        if (c2 != 'u') {
            v("Invalid escape sequence");
            throw null;
        }
        if (i11 + 5 > this.f12878e && !c(4)) {
            v("Unterminated escape sequence");
            throw null;
        }
        int i13 = this.f12877d;
        int i14 = i13 + 4;
        char c4 = 0;
        while (i13 < i14) {
            char c10 = cArr[i13];
            char c11 = (char) (c4 << 4);
            if (c10 >= '0' && c10 <= '9') {
                i10 = c10 - '0';
            } else if (c10 >= 'a' && c10 <= 'f') {
                i10 = c10 - 'W';
            } else {
                if (c10 < 'A' || c10 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.f12877d, 4)));
                }
                i10 = c10 - '7';
            }
            c4 = (char) (i10 + c11);
            i13++;
        }
        this.f12877d += 4;
        return c4;
    }

    public final void p(char c2) {
        do {
            int i10 = this.f12877d;
            int i11 = this.f12878e;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c4 = this.f12876c[i10];
                if (c4 == c2) {
                    this.f12877d = i12;
                    return;
                }
                if (c4 == '\\') {
                    this.f12877d = i12;
                    o();
                    i10 = this.f12877d;
                    i11 = this.f12878e;
                } else {
                    if (c4 == '\n') {
                        this.f12879f++;
                        this.f12880g = i12;
                    }
                    i10 = i12;
                }
            }
            this.f12877d = i10;
        } while (c(1));
        v("Unterminated string");
        throw null;
    }

    public final void q() {
        char c2;
        do {
            if (this.f12877d >= this.f12878e && !c(1)) {
                return;
            }
            int i10 = this.f12877d;
            int i11 = i10 + 1;
            this.f12877d = i11;
            c2 = this.f12876c[i10];
            if (c2 == '\n') {
                this.f12879f++;
                this.f12880g = i11;
                return;
            }
        } while (c2 != '\r');
    }

    public final String toString() {
        return a.class.getSimpleName() + f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        a();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u() {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f12877d
            int r2 = r1 + r0
            int r3 = r4.f12878e
            if (r2 >= r3) goto L51
            char[] r2 = r4.f12876c
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.a()
        L4b:
            int r1 = r4.f12877d
            int r1 = r1 + r0
            r4.f12877d = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f12877d = r1
            r0 = 1
            boolean r0 = r4.c(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Qe.a.u():void");
    }

    public final void v(String str) {
        StringBuilder m = j0.f.m(str);
        m.append(f());
        throw new c(m.toString());
    }
}
