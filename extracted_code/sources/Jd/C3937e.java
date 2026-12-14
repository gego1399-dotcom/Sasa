package jd;

import A.B;
import P4.y;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* renamed from: jd.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3937e {

    /* renamed from: e, reason: collision with root package name */
    public static final C3935c f50045e;

    /* renamed from: f, reason: collision with root package name */
    public static final C3934b f50046f;

    /* renamed from: a, reason: collision with root package name */
    public final C3933a f50047a;

    /* renamed from: b, reason: collision with root package name */
    public final Character f50048b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C3937e f50049c;

    /* renamed from: d, reason: collision with root package name */
    public volatile C3937e f50050d;

    static {
        new C3935c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        f50045e = new C3935c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new C3937e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new C3937e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f50046f = new C3934b(new C3933a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public C3937e(C3933a c3933a, Character ch2) {
        boolean z5;
        this.f50047a = c3933a;
        if (ch2 != null) {
            char charValue = ch2.charValue();
            byte[] bArr = c3933a.f50041g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z5 = false;
                y.i("Padding character %s was already in alphabet", ch2, z5);
                this.f50048b = ch2;
            }
        }
        z5 = true;
        y.i("Padding character %s was already in alphabet", ch2, z5);
        this.f50048b = ch2;
    }

    public static C3934b a() {
        return f50046f;
    }

    public final byte[] b(String str) {
        try {
            int length = (int) (((this.f50047a.f50038d * r6.length()) + 7) / 8);
            byte[] bArr = new byte[length];
            int c2 = c(bArr, j(str));
            if (c2 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[c2];
            System.arraycopy(bArr, 0, bArr2, 0, c2);
            return bArr2;
        } catch (C3936d e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public int c(byte[] bArr, CharSequence charSequence) {
        CharSequence j10 = j(charSequence);
        int length = j10.length();
        C3933a c3933a = this.f50047a;
        boolean[] zArr = c3933a.f50042h;
        int i10 = c3933a.f50038d;
        int i11 = c3933a.f50039e;
        if (!zArr[length % i11]) {
            throw new C3936d("Invalid input length " + j10.length());
        }
        int i12 = 0;
        for (int i13 = 0; i13 < j10.length(); i13 += i11) {
            long j11 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                j11 <<= i10;
                if (i13 + i15 < j10.length()) {
                    j11 |= c3933a.a(j10.charAt(i14 + i13));
                    i14++;
                }
            }
            int i16 = c3933a.f50040f;
            int i17 = (i16 * 8) - (i14 * i10);
            int i18 = (i16 - 1) * 8;
            while (i18 >= i17) {
                bArr[i12] = (byte) ((j11 >>> i18) & 255);
                i18 -= 8;
                i12++;
            }
        }
        return i12;
    }

    public final String d(byte[] bArr) {
        int length = bArr.length;
        y.v(0, length, bArr.length);
        C3933a c3933a = this.f50047a;
        int i10 = c3933a.f50039e;
        int i11 = c3933a.f50040f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(io.sentry.config.a.A(length, i11) * i10);
        try {
            f(sb2, bArr, length);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void e(int i10, int i11, StringBuilder sb2, byte[] bArr) {
        y.v(i10, i10 + i11, bArr.length);
        C3933a c3933a = this.f50047a;
        int i12 = c3933a.f50040f;
        int i13 = c3933a.f50038d;
        int i14 = 0;
        y.k(i11 <= i12);
        long j10 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            j10 = (j10 | (bArr[i10 + i15] & 255)) << 8;
        }
        int i16 = ((i11 + 1) * 8) - i13;
        while (i14 < i11 * 8) {
            sb2.append(c3933a.f50036b[((int) (j10 >>> (i16 - i14))) & c3933a.f50037c]);
            i14 += i13;
        }
        Character ch2 = this.f50048b;
        if (ch2 != null) {
            while (i14 < c3933a.f50040f * 8) {
                sb2.append(ch2.charValue());
                i14 += i13;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3937e) {
            C3937e c3937e = (C3937e) obj;
            if (this.f50047a.equals(c3937e.f50047a) && Objects.equals(this.f50048b, c3937e.f50048b)) {
                return true;
            }
        }
        return false;
    }

    public void f(StringBuilder sb2, byte[] bArr, int i10) {
        int i11 = 0;
        y.v(0, i10, bArr.length);
        while (i11 < i10) {
            C3933a c3933a = this.f50047a;
            e(i11, Math.min(c3933a.f50040f, i10 - i11), sb2, bArr);
            i11 += c3933a.f50040f;
        }
    }

    public final C3937e g() {
        C3937e c3937e = this.f50050d;
        if (c3937e == null) {
            C3933a b7 = this.f50047a.b();
            c3937e = b7 == this.f50047a ? this : i(b7, this.f50048b);
            this.f50050d = c3937e;
        }
        return c3937e;
    }

    public final C3937e h() {
        boolean z5;
        C3937e c3937e = this.f50049c;
        if (c3937e == null) {
            C3933a c3933a = this.f50047a;
            char[] cArr = c3933a.f50036b;
            int length = cArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (za.f.k0(cArr[i10])) {
                    int length2 = cArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length2) {
                            z5 = false;
                            break;
                        }
                        char c2 = cArr[i11];
                        if (c2 >= 'a' && c2 <= 'z') {
                            z5 = true;
                            break;
                        }
                        i11++;
                    }
                    y.w("Cannot call lowerCase() on a mixed-case alphabet", !z5);
                    char[] cArr2 = new char[cArr.length];
                    for (int i12 = 0; i12 < cArr.length; i12++) {
                        char c4 = cArr[i12];
                        if (za.f.k0(c4)) {
                            c4 = (char) (c4 ^ ' ');
                        }
                        cArr2[i12] = c4;
                    }
                    C3933a c3933a2 = new C3933a(B.q(new StringBuilder(), c3933a.f50035a, ".lowerCase()"), cArr2);
                    c3933a = c3933a.f50043i ? c3933a2.b() : c3933a2;
                } else {
                    i10++;
                }
            }
            c3937e = c3933a == this.f50047a ? this : i(c3933a, this.f50048b);
            this.f50049c = c3937e;
        }
        return c3937e;
    }

    public final int hashCode() {
        return this.f50047a.hashCode() ^ Objects.hashCode(this.f50048b);
    }

    public C3937e i(C3933a c3933a, Character ch2) {
        return new C3937e(c3933a, ch2);
    }

    public final CharSequence j(CharSequence charSequence) {
        charSequence.getClass();
        Character ch2 = this.f50048b;
        if (ch2 == null) {
            return charSequence;
        }
        char charValue = ch2.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == charValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        C3933a c3933a = this.f50047a;
        sb2.append(c3933a);
        if (8 % c3933a.f50038d != 0) {
            Character ch2 = this.f50048b;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public C3937e(String str, String str2) {
        this(new C3933a(str, str2.toCharArray()), (Character) '=');
    }
}
