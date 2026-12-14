package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class Q5 extends S5 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Q5(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            r0 = 61
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            com.google.android.recaptcha.internal.N5 r1 = new com.google.android.recaptcha.internal.N5
            char[] r4 = r4.toCharArray()
            r1.<init>(r3, r4)
            r2.<init>(r1, r0)
            char[] r3 = r1.f31873b
            int r3 = r3.length
            r4 = 64
            if (r3 != r4) goto L1a
            return
        L1a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.Q5.<init>(java.lang.String, java.lang.String):void");
    }

    @Override // com.google.android.recaptcha.internal.S5
    public final void a(StringBuilder sb2, byte[] bArr, int i10) {
        int i11 = 0;
        M6.x(0, i10, bArr.length);
        for (int i12 = i10; i12 >= 3; i12 -= 3) {
            int i13 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16) | (bArr[i11 + 2] & 255);
            char[] cArr = this.f32002a.f31873b;
            sb2.append(cArr[i13 >>> 18]);
            sb2.append(cArr[(i13 >>> 12) & 63]);
            sb2.append(cArr[(i13 >>> 6) & 63]);
            sb2.append(cArr[i13 & 63]);
            i11 += 3;
        }
        if (i11 < i10) {
            b(i11, i10 - i11, sb2, bArr);
        }
    }

    public final int e(byte[] bArr, CharSequence charSequence) {
        CharSequence c2 = c(charSequence);
        int length = c2.length();
        N5 n52 = this.f32002a;
        if (!n52.f31879h[length % n52.f31876e]) {
            int length2 = c2.length();
            throw new R5(A.B.j(length2, "Invalid input length ", new StringBuilder(String.valueOf(length2).length() + 21)));
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < c2.length()) {
            int i12 = i11 + 1;
            int a2 = (n52.a(c2.charAt(i10 + 1)) << 12) | (n52.a(c2.charAt(i10)) << 18);
            bArr[i11] = (byte) (a2 >>> 16);
            int i13 = i10 + 2;
            if (i13 < c2.length()) {
                int i14 = i10 + 3;
                int a10 = a2 | (n52.a(c2.charAt(i13)) << 6);
                int i15 = i11 + 2;
                bArr[i12] = (byte) ((a10 >>> 8) & 255);
                if (i14 < c2.length()) {
                    i10 += 4;
                    i11 += 3;
                    bArr[i15] = (byte) ((a10 | n52.a(c2.charAt(i14))) & 255);
                } else {
                    i11 = i15;
                    i10 = i14;
                }
            } else {
                i10 = i13;
                i11 = i12;
            }
        }
        return i11;
    }
}
