package io.sentry.vendor.gson.stream;

import j0.f;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Reader;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Reader f49655a;

    /* renamed from: i, reason: collision with root package name */
    public long f49663i;

    /* renamed from: j, reason: collision with root package name */
    public int f49664j;

    /* renamed from: k, reason: collision with root package name */
    public String f49665k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f49666l;
    public String[] n;

    /* renamed from: o, reason: collision with root package name */
    public int[] f49667o;

    /* renamed from: b, reason: collision with root package name */
    public boolean f49656b = false;

    /* renamed from: c, reason: collision with root package name */
    public final char[] f49657c = new char[1024];

    /* renamed from: d, reason: collision with root package name */
    public int f49658d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f49659e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f49660f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f49661g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f49662h = 0;
    public int m = 1;

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f49666l = iArr;
        iArr[0] = 6;
        this.n = new String[32];
        this.f49667o = new int[32];
        this.f49655a = reader;
    }

    public final void a() {
        if (this.f49656b) {
            return;
        }
        m("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0215, code lost:
    
        if (d(r1) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x019d, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0218, code lost:
    
        if (r7 != 2) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x021a, code lost:
    
        if (r13 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0220, code lost:
    
        if (r14 != Long.MIN_VALUE) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0222, code lost:
    
        if (r17 == 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0229, code lost:
    
        if (r14 != r21) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x022b, code lost:
    
        if (r17 != 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022d, code lost:
    
        if (r17 == 0) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0230, code lost:
    
        r14 = -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0231, code lost:
    
        r23.f49663i = r14;
        r23.f49658d += r11;
        r9 = 15;
        r23.f49662h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0225, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x023d, code lost:
    
        if (r7 == r9) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0240, code lost:
    
        if (r7 == 4) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0243, code lost:
    
        if (r7 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0245, code lost:
    
        r23.f49664j = r11;
        r9 = 16;
        r23.f49662h = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x027c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b() {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.a.b():int");
    }

    public final boolean c(int i10) {
        int i11;
        int i12;
        int i13 = this.f49661g;
        int i14 = this.f49658d;
        this.f49661g = i13 - i14;
        int i15 = this.f49659e;
        char[] cArr = this.f49657c;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f49659e = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f49659e = 0;
        }
        this.f49658d = 0;
        do {
            int i17 = this.f49659e;
            int read = this.f49655a.read(cArr, i17, cArr.length - i17);
            if (read == -1) {
                return false;
            }
            i11 = this.f49659e + read;
            this.f49659e = i11;
            if (this.f49660f == 0 && (i12 = this.f49661g) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f49658d++;
                this.f49661g = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49662h = 0;
        this.f49666l[0] = 8;
        this.m = 1;
        this.f49655a.close();
    }

    public final boolean d(char c2) {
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

    public final String e() {
        StringBuilder k10 = f.k(this.f49660f + 1, (this.f49658d - this.f49661g) + 1, " at line ", " column ", " path ");
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.m;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f49666l[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(this.f49667o[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = this.n[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        k10.append(sb2.toString());
        return k10.toString();
    }

    public final int f(boolean z5) {
        char c2;
        int i10 = this.f49658d;
        int i11 = this.f49659e;
        while (true) {
            if (i10 == i11) {
                this.f49658d = i10;
                if (!c(1)) {
                    if (!z5) {
                        return -1;
                    }
                    throw new EOFException("End of input" + e());
                }
                i10 = this.f49658d;
                i11 = this.f49659e;
            }
            int i12 = i10 + 1;
            char[] cArr = this.f49657c;
            c2 = cArr[i10];
            if (c2 == '\n') {
                this.f49660f++;
                this.f49661g = i12;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.f49658d = i12;
                    if (i12 == i11) {
                        this.f49658d = i10;
                        boolean c4 = c(2);
                        this.f49658d++;
                        if (!c4) {
                            break;
                        }
                    }
                    a();
                    int i13 = this.f49658d;
                    char c10 = cArr[i13];
                    if (c10 == '*') {
                        this.f49658d = i13 + 1;
                        while (true) {
                            if (this.f49658d + 2 > this.f49659e && !c(2)) {
                                m("Unterminated comment");
                                throw null;
                            }
                            int i14 = this.f49658d;
                            if (cArr[i14] != '\n') {
                                for (int i15 = 0; i15 < 2; i15++) {
                                    if (cArr[this.f49658d + i15] != "*/".charAt(i15)) {
                                        break;
                                    }
                                }
                                i10 = this.f49658d + 2;
                                i11 = this.f49659e;
                                break;
                            }
                            this.f49660f++;
                            this.f49661g = i14 + 1;
                            this.f49658d++;
                        }
                    } else {
                        if (c10 != '/') {
                            break;
                        }
                        this.f49658d = i13 + 1;
                        l();
                        i10 = this.f49658d;
                        i11 = this.f49659e;
                    }
                } else {
                    if (c2 != '#') {
                        this.f49658d = i12;
                        return c2;
                    }
                    this.f49658d = i12;
                    a();
                    l();
                    i10 = this.f49658d;
                    i11 = this.f49659e;
                }
            }
            i10 = i12;
        }
        return c2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f49658d = r8;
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
        r10.f49658d = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String g(char r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10.f49658d
            int r3 = r10.f49659e
        L6:
            r4 = r3
            r3 = r2
        L8:
            r5 = 16
            r6 = 1
            char[] r7 = r10.f49657c
            if (r2 >= r4) goto L5b
            int r8 = r2 + 1
            char r2 = r7[r2]
            if (r2 != r11) goto L29
            r10.f49658d = r8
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
            r10.f49658d = r8
            int r8 = r8 - r3
            int r2 = r8 + (-1)
            if (r1 != 0) goto L3f
            int r8 = r8 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r8, r5)
            r1.<init>(r4)
        L3f:
            r1.append(r7, r3, r2)
            char r2 = r10.j()
            r1.append(r2)
            int r2 = r10.f49658d
            int r3 = r10.f49659e
            goto L6
        L4e:
            r5 = 10
            if (r2 != r5) goto L59
            int r2 = r10.f49660f
            int r2 = r2 + r6
            r10.f49660f = r2
            r10.f49661g = r8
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
            r10.f49658d = r2
            boolean r2 = r10.c(r6)
            if (r2 == 0) goto L79
            goto L2
        L79:
            java.lang.String r11 = "Unterminated string"
            r10.m(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.a.g(char):java.lang.String");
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
    public final java.lang.String h() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r7.f49658d
            int r4 = r3 + r2
            int r5 = r7.f49659e
            char[] r6 = r7.f49657c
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
            int r3 = r7.f49658d
            r0.append(r6, r3, r2)
            int r3 = r7.f49658d
            int r3 = r3 + r2
            r7.f49658d = r3
            r2 = 1
            boolean r2 = r7.c(r2)
            if (r2 != 0) goto L2
        L7a:
            if (r0 != 0) goto L84
            java.lang.String r0 = new java.lang.String
            int r2 = r7.f49658d
            r0.<init>(r6, r2, r1)
            goto L8d
        L84:
            int r2 = r7.f49658d
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L8d:
            int r2 = r7.f49658d
            int r2 = r2 + r1
            r7.f49658d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.a.h():java.lang.String");
    }

    public final boolean hasNext() {
        int i10 = this.f49662h;
        if (i10 == 0) {
            i10 = b();
        }
        return (i10 == 2 || i10 == 4) ? false : true;
    }

    public final void i(int i10) {
        int i11 = this.m;
        int[] iArr = this.f49666l;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f49666l = Arrays.copyOf(iArr, i12);
            this.f49667o = Arrays.copyOf(this.f49667o, i12);
            this.n = (String[]) Arrays.copyOf(this.n, i12);
        }
        int[] iArr2 = this.f49666l;
        int i13 = this.m;
        this.m = i13 + 1;
        iArr2[i13] = i10;
    }

    public final char j() {
        int i10;
        if (this.f49658d == this.f49659e && !c(1)) {
            m("Unterminated escape sequence");
            throw null;
        }
        int i11 = this.f49658d;
        int i12 = i11 + 1;
        this.f49658d = i12;
        char[] cArr = this.f49657c;
        char c2 = cArr[i11];
        if (c2 == '\n') {
            this.f49660f++;
            this.f49661g = i12;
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
            m("Invalid escape sequence");
            throw null;
        }
        if (i11 + 5 > this.f49659e && !c(4)) {
            m("Unterminated escape sequence");
            throw null;
        }
        int i13 = this.f49658d;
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
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.f49658d, 4)));
                }
                i10 = c10 - '7';
            }
            c4 = (char) (i10 + c11);
            i13++;
        }
        this.f49658d += 4;
        return c4;
    }

    public final void k(char c2) {
        do {
            int i10 = this.f49658d;
            int i11 = this.f49659e;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c4 = this.f49657c[i10];
                if (c4 == c2) {
                    this.f49658d = i12;
                    return;
                }
                if (c4 == '\\') {
                    this.f49658d = i12;
                    j();
                    i10 = this.f49658d;
                    i11 = this.f49659e;
                } else {
                    if (c4 == '\n') {
                        this.f49660f++;
                        this.f49661g = i12;
                    }
                    i10 = i12;
                }
            }
            this.f49658d = i10;
        } while (c(1));
        m("Unterminated string");
        throw null;
    }

    public final void l() {
        char c2;
        do {
            if (this.f49658d >= this.f49659e && !c(1)) {
                return;
            }
            int i10 = this.f49658d;
            int i11 = i10 + 1;
            this.f49658d = i11;
            c2 = this.f49657c[i10];
            if (c2 == '\n') {
                this.f49660f++;
                this.f49661g = i11;
                return;
            }
        } while (c2 != '\r');
    }

    public final String l0() {
        String g8;
        int i10 = this.f49662h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 14) {
            g8 = h();
        } else if (i10 == 12) {
            g8 = g('\'');
        } else {
            if (i10 != 13) {
                throw new IllegalStateException("Expected a name but was " + peek() + e());
            }
            g8 = g('\"');
        }
        this.f49662h = 0;
        this.n[this.m - 1] = g8;
        return g8;
    }

    public final void m(String str) {
        StringBuilder m = f.m(str);
        m.append(e());
        throw new d(m.toString());
    }

    public final double nextDouble() {
        int i10 = this.f49662h;
        if (i10 == 0) {
            i10 = b();
        }
        if (i10 == 15) {
            this.f49662h = 0;
            int[] iArr = this.f49667o;
            int i11 = this.m - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f49663i;
        }
        if (i10 == 16) {
            this.f49665k = new String(this.f49657c, this.f49658d, this.f49664j);
            this.f49658d += this.f49664j;
        } else if (i10 == 8 || i10 == 9) {
            this.f49665k = g(i10 == 8 ? '\'' : '\"');
        } else if (i10 == 10) {
            this.f49665k = h();
        } else if (i10 != 11) {
            throw new IllegalStateException("Expected a double but was " + peek() + e());
        }
        this.f49662h = 11;
        double parseDouble = Double.parseDouble(this.f49665k);
        if (!this.f49656b && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new d("JSON forbids NaN and infinities: " + parseDouble + e());
        }
        this.f49665k = null;
        this.f49662h = 0;
        int[] iArr2 = this.f49667o;
        int i12 = this.m - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return parseDouble;
    }

    public final b peek() {
        int i10 = this.f49662h;
        if (i10 == 0) {
            i10 = b();
        }
        switch (i10) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final String toString() {
        return a.class.getSimpleName() + e();
    }
}
