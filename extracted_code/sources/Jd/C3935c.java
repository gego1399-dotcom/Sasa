package jd;

import P4.y;

/* renamed from: jd.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3935c extends C3937e {
    public C3935c(String str, String str2) {
        this(new C3933a(str, str2.toCharArray()), (Character) '=');
    }

    @Override // jd.C3937e
    public final int c(byte[] bArr, CharSequence charSequence) {
        CharSequence j10 = j(charSequence);
        int length = j10.length();
        C3933a c3933a = this.f50047a;
        if (!c3933a.f50042h[length % c3933a.f50039e]) {
            throw new C3936d("Invalid input length " + j10.length());
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < j10.length()) {
            int i12 = i10 + 2;
            int a2 = (c3933a.a(j10.charAt(i10 + 1)) << 12) | (c3933a.a(j10.charAt(i10)) << 18);
            int i13 = i11 + 1;
            bArr[i11] = (byte) (a2 >>> 16);
            if (i12 < j10.length()) {
                int i14 = i10 + 3;
                int a10 = a2 | (c3933a.a(j10.charAt(i12)) << 6);
                int i15 = i11 + 2;
                bArr[i13] = (byte) ((a10 >>> 8) & 255);
                if (i14 < j10.length()) {
                    i10 += 4;
                    i11 += 3;
                    bArr[i15] = (byte) ((a10 | c3933a.a(j10.charAt(i14))) & 255);
                } else {
                    i11 = i15;
                    i10 = i14;
                }
            } else {
                i11 = i13;
                i10 = i12;
            }
        }
        return i11;
    }

    @Override // jd.C3937e
    public final void f(StringBuilder sb2, byte[] bArr, int i10) {
        int i11 = 0;
        y.v(0, i10, bArr.length);
        for (int i12 = i10; i12 >= 3; i12 -= 3) {
            int i13 = i11 + 2;
            int i14 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16);
            i11 += 3;
            int i15 = i14 | (bArr[i13] & 255);
            C3933a c3933a = this.f50047a;
            char[] cArr = c3933a.f50036b;
            char[] cArr2 = c3933a.f50036b;
            sb2.append(cArr[i15 >>> 18]);
            sb2.append(cArr2[(i15 >>> 12) & 63]);
            sb2.append(cArr2[(i15 >>> 6) & 63]);
            sb2.append(cArr2[i15 & 63]);
        }
        if (i11 < i10) {
            e(i11, i10 - i11, sb2, bArr);
        }
    }

    @Override // jd.C3937e
    public final C3937e i(C3933a c3933a, Character ch2) {
        return new C3935c(c3933a, ch2);
    }

    public C3935c(C3933a c3933a, Character ch2) {
        super(c3933a, ch2);
        y.k(c3933a.f50036b.length == 64);
    }
}
