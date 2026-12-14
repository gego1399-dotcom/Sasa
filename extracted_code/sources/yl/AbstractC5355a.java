package yl;

import kotlin.jvm.internal.Intrinsics;
import r3.AbstractC4694c;

/* renamed from: yl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5355a {

    /* renamed from: a, reason: collision with root package name */
    public int f58595a;

    /* renamed from: b, reason: collision with root package name */
    public final Ll.g f58596b;

    /* renamed from: c, reason: collision with root package name */
    public String f58597c;

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f58598d;

    public AbstractC5355a() {
        Ll.g gVar = new Ll.g();
        gVar.f9910c = new Object[8];
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        gVar.f9911d = iArr;
        gVar.f9909b = -1;
        this.f58596b = gVar;
        this.f58598d = new StringBuilder();
    }

    public static /* synthetic */ void r(AbstractC5355a abstractC5355a, String str, int i10, String str2, int i11) {
        if ((i11 & 2) != 0) {
            i10 = abstractC5355a.f58595a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        abstractC5355a.q(i10, str, str2);
        throw null;
    }

    public static boolean u(char c2) {
        return (c2 == ',' || c2 == ':' || c2 == ']' || c2 == '}') ? false : true;
    }

    public String A(int i10, int i11) {
        return t().subSequence(i10, i11).toString();
    }

    public final boolean B() {
        int z5 = z();
        CharSequence t9 = t();
        if (z5 >= t9.length() || z5 == -1 || t9.charAt(z5) != ',') {
            return false;
        }
        this.f58595a++;
        return true;
    }

    public final boolean C(boolean z5) {
        int y6 = y(z());
        int length = t().length() - y6;
        if (length >= 4 && y6 != -1) {
            int i10 = 0;
            while (true) {
                if (i10 < 4) {
                    if ("null".charAt(i10) != t().charAt(y6 + i10)) {
                        break;
                    }
                    i10++;
                } else if (length <= 4 || s.b(t().charAt(y6 + 4)) != 0) {
                    if (z5) {
                        this.f58595a = y6 + 4;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void D(char c2) {
        int i10 = this.f58595a;
        if (i10 > 0 && c2 == '\"') {
            try {
                this.f58595a = i10 - 1;
                String l10 = l();
                this.f58595a = i10;
                if (Intrinsics.areEqual(l10, "null")) {
                    q(this.f58595a - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th2) {
                this.f58595a = i10;
                throw th2;
            }
        }
        String h6 = s.h(s.b(c2));
        int i11 = this.f58595a;
        int i12 = i11 - 1;
        r(this, A.B.o("Expected ", h6, ", but had '", (i11 == t().length() || i12 < 0) ? "EOF" : String.valueOf(t().charAt(i12)), "' instead"), i12, null, 4);
        throw null;
    }

    public final int a(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.f58598d.append((char) (s(charSequence, i10 + 3) + (s(charSequence, i10) << 12) + (s(charSequence, i10 + 1) << 8) + (s(charSequence, i10 + 2) << 4)));
            return i11;
        }
        this.f58595a = i10;
        o();
        if (this.f58595a + 4 < charSequence.length()) {
            return a(charSequence, this.f58595a);
        }
        r(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void b(int i10, int i11) {
        this.f58598d.append(t(), i10, i11);
    }

    public abstract boolean c();

    public final void d(int i10, String str) {
        if (t().length() - i10 < str.length()) {
            r(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (t().charAt(i10 + i11) | ' ')) {
                r(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f58595a = str.length() + i10;
    }

    public abstract String e();

    public abstract byte f();

    public final byte g(byte b7) {
        byte f6 = f();
        if (f6 == b7) {
            return f6;
        }
        String h6 = s.h(b7);
        int i10 = this.f58595a;
        int i11 = i10 - 1;
        r(this, A.B.o("Expected ", h6, ", but had '", (i10 == t().length() || i11 < 0) ? "EOF" : String.valueOf(t().charAt(i11)), "' instead"), i11, null, 4);
        throw null;
    }

    public abstract void h(char c2);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0191, code lost:
    
        r(r21, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01aa, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ab, code lost:
    
        r(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b1, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0173, code lost:
    
        if (r8 != 1) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0175, code lost:
    
        r5 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01b7, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01b8, code lost:
    
        if (r13 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ba, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01bf, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c2, code lost:
    
        return -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01c3, code lost:
    
        r(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c9, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ca, code lost:
    
        r(r21, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01cf, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0130, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x010e, code lost:
    
        r(r21, "Unexpected symbol '" + r7 + "' in numeric literal", r6, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0127, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x012c, code lost:
    
        if (r11 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x012e, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0131, code lost:
    
        if (r1 == r11) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0133, code lost:
    
        if (r13 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0137, code lost:
    
        if (r1 == (r11 - 1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x013f, code lost:
    
        if (r19 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0141, code lost:
    
        if (r2 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x014d, code lost:
    
        if (t().charAt(r11) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014f, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0152, code lost:
    
        r(r21, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x015a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015b, code lost:
    
        r(r21, "EOF", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0161, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0162, code lost:
    
        r21.f58595a = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0164, code lost:
    
        if (r20 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0166, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0169, code lost:
    
        if (r8 != 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x016b, code lost:
    
        r5 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x017a, code lost:
    
        r1 = r1 * r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x017f, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0185, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018d, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018f, code lost:
    
        r14 = (long) r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long i() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.AbstractC5355a.i():long");
    }

    public final String j() {
        String str = this.f58597c;
        if (str == null) {
            return e();
        }
        Intrinsics.checkNotNull(str);
        this.f58597c = null;
        return str;
    }

    public final String k(CharSequence source, int i10, int i11) {
        Intrinsics.d(source, "source");
        char charAt = source.charAt(i11);
        boolean z5 = false;
        while (charAt != '\"') {
            if (charAt == '\\') {
                b(i10, i11);
                int y6 = y(i11 + 1);
                if (y6 == -1) {
                    r(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int i12 = y6 + 1;
                char charAt2 = t().charAt(y6);
                if (charAt2 == 'u') {
                    i12 = a(t(), i12);
                } else {
                    char c2 = charAt2 < 'u' ? C5361g.f58609a[charAt2] : (char) 0;
                    if (c2 == 0) {
                        r(this, "Invalid escaped char '" + charAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    this.f58598d.append(c2);
                }
                i10 = y(i12);
                if (i10 == -1) {
                    r(this, "Unexpected EOF", i10, null, 4);
                    throw null;
                }
            } else {
                i11++;
                if (i11 >= source.length()) {
                    b(i10, i11);
                    i10 = y(i11);
                    if (i10 == -1) {
                        r(this, "Unexpected EOF", i10, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                    charAt = source.charAt(i11);
                }
            }
            i11 = i10;
            z5 = true;
            charAt = source.charAt(i11);
        }
        String A9 = !z5 ? A(i10, i11) : n(i10, i11);
        this.f58595a = i11 + 1;
        return A9;
    }

    public final String l() {
        String str = this.f58597c;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            this.f58597c = null;
            return str;
        }
        int z5 = z();
        if (z5 >= t().length() || z5 == -1) {
            r(this, "EOF", z5, null, 4);
            throw null;
        }
        byte b7 = s.b(t().charAt(z5));
        if (b7 == 1) {
            return j();
        }
        if (b7 != 0) {
            r(this, "Expected beginning of the string, but got " + t().charAt(z5), 0, null, 6);
            throw null;
        }
        boolean z6 = false;
        while (s.b(t().charAt(z5)) == 0) {
            z5++;
            if (z5 >= t().length()) {
                b(this.f58595a, z5);
                int y6 = y(z5);
                if (y6 == -1) {
                    this.f58595a = z5;
                    return n(0, 0);
                }
                z5 = y6;
                z6 = true;
            }
        }
        String A9 = !z6 ? A(this.f58595a, z5) : n(this.f58595a, z5);
        this.f58595a = z5;
        return A9;
    }

    public final String m() {
        String l10 = l();
        if (!Intrinsics.areEqual(l10, "null") || t().charAt(this.f58595a - 1) == '\"') {
            return l10;
        }
        r(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public final String n(int i10, int i11) {
        b(i10, i11);
        StringBuilder sb2 = this.f58598d;
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        sb2.setLength(0);
        return sb3;
    }

    public void o() {
    }

    public final void p() {
        if (f() == 10) {
            return;
        }
        r(this, "Expected EOF after parsing, but had " + t().charAt(this.f58595a - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final void q(int i10, String message, String hint) {
        Intrinsics.d(message, "message");
        Intrinsics.d(hint, "hint");
        String concat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder o3 = j0.f.o(message, " at path: ");
        o3.append(this.f58596b.f());
        o3.append(concat);
        throw AbstractC4694c.d(i10, t(), o3.toString());
    }

    public final int s(CharSequence charSequence, int i10) {
        char charAt = charSequence.charAt(i10);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        r(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence t();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JsonReader(source='");
        sb2.append((Object) t());
        sb2.append("', currentPosition=");
        return j0.f.j(sb2, this.f58595a, ')');
    }

    public abstract String v(String str, boolean z5);

    public byte w() {
        CharSequence t9 = t();
        int i10 = this.f58595a;
        while (true) {
            int y6 = y(i10);
            if (y6 == -1) {
                this.f58595a = y6;
                return (byte) 10;
            }
            char charAt = t9.charAt(y6);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                this.f58595a = y6;
                return s.b(charAt);
            }
            i10 = y6 + 1;
        }
    }

    public final String x(boolean z5) {
        String j10;
        byte w6 = w();
        if (z5) {
            if (w6 != 1 && w6 != 0) {
                return null;
            }
            j10 = l();
        } else {
            if (w6 != 1) {
                return null;
            }
            j10 = j();
        }
        this.f58597c = j10;
        return j10;
    }

    public abstract int y(int i10);

    public abstract int z();
}
