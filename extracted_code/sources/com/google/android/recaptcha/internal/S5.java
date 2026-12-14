package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* loaded from: classes3.dex */
public class S5 {

    /* renamed from: c, reason: collision with root package name */
    public static final Q5 f32000c = new Q5("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* renamed from: d, reason: collision with root package name */
    public static final Q5 f32001d = new Q5("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");

    /* renamed from: a, reason: collision with root package name */
    public final N5 f32002a;

    /* renamed from: b, reason: collision with root package name */
    public final Character f32003b;

    static {
        new S5("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new S5("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        int i10 = O5.f31894a;
        N5 n52 = new N5("base16()", "0123456789ABCDEF".toCharArray());
        new S5(n52, (Character) null);
        char[] cArr = n52.f31873b;
        char[] cArr2 = new char[512];
        if (!(cArr.length == 16)) {
            throw new IllegalArgumentException();
        }
        for (int i11 = 0; i11 < 256; i11++) {
            cArr2[i11] = cArr[i11 >>> 4];
            cArr2[i11 | 256] = cArr[i11 & 15];
        }
    }

    public S5(N5 n52, Character ch2) {
        this.f32002a = n52;
        if (ch2 != null && n52.f31878g[61] != -1) {
            throw new IllegalArgumentException(AbstractC2550t6.f("Padding character %s was already in alphabet", ch2));
        }
        this.f32003b = ch2;
    }

    public void a(StringBuilder sb2, byte[] bArr, int i10) {
        int i11 = 0;
        M6.x(0, i10, bArr.length);
        while (i11 < i10) {
            int i12 = this.f32002a.f31877f;
            b(i11, Math.min(i12, i10 - i11), sb2, bArr);
            i11 += i12;
        }
    }

    public final void b(int i10, int i11, StringBuilder sb2, byte[] bArr) {
        M6.x(i10, i10 + i11, bArr.length);
        N5 n52 = this.f32002a;
        int i12 = n52.f31877f;
        if (i11 > i12) {
            throw new IllegalArgumentException();
        }
        int i13 = 0;
        long j10 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            j10 = (j10 | (bArr[i10 + i14] & 255)) << 8;
        }
        int i15 = (i11 + 1) * 8;
        int i16 = n52.f31875d;
        while (i13 < i11 * 8) {
            sb2.append(n52.f31873b[n52.f31874c & ((int) (j10 >>> ((i15 - i16) - i13)))]);
            i13 += i16;
        }
        if (this.f32003b != null) {
            while (i13 < i12 * 8) {
                sb2.append('=');
                i13 += i16;
            }
        }
    }

    public final CharSequence c(CharSequence charSequence) {
        charSequence.getClass();
        if (this.f32003b == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final String d(int i10, byte[] bArr) {
        M6.x(0, i10, bArr.length);
        N5 n52 = this.f32002a;
        int i11 = n52.f31877f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(n52.f31876e * AbstractC2550t6.m(i10, i11));
        try {
            a(sb2, bArr, i10);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S5) {
            S5 s52 = (S5) obj;
            if (this.f32002a.equals(s52.f32002a) && Objects.equals(this.f32003b, s52.f32003b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f32002a.hashCode() ^ Objects.hashCode(this.f32003b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        N5 n52 = this.f32002a;
        sb2.append(n52);
        if (8 % n52.f31875d != 0) {
            Character ch2 = this.f32003b;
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

    public S5(String str, String str2) {
        this(new N5(str, str2.toCharArray()), (Character) '=');
    }
}
