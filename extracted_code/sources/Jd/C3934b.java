package jd;

import P4.y;

/* renamed from: jd.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3934b extends C3937e {

    /* renamed from: g, reason: collision with root package name */
    public final char[] f50044g;

    public C3934b(C3933a c3933a) {
        super(c3933a, (Character) null);
        this.f50044g = new char[512];
        char[] cArr = c3933a.f50036b;
        y.k(cArr.length == 16);
        for (int i10 = 0; i10 < 256; i10++) {
            char[] cArr2 = this.f50044g;
            cArr2[i10] = cArr[i10 >>> 4];
            cArr2[i10 | 256] = cArr[i10 & 15];
        }
    }

    @Override // jd.C3937e
    public final int c(byte[] bArr, CharSequence charSequence) {
        if (charSequence.length() % 2 == 1) {
            throw new C3936d("Invalid input length " + charSequence.length());
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < charSequence.length()) {
            char charAt = charSequence.charAt(i10);
            C3933a c3933a = this.f50047a;
            bArr[i11] = (byte) ((c3933a.a(charAt) << 4) | c3933a.a(charSequence.charAt(i10 + 1)));
            i10 += 2;
            i11++;
        }
        return i11;
    }

    @Override // jd.C3937e
    public final void f(StringBuilder sb2, byte[] bArr, int i10) {
        y.v(0, i10, bArr.length);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = bArr[i11] & 255;
            char[] cArr = this.f50044g;
            sb2.append(cArr[i12]);
            sb2.append(cArr[i12 | 256]);
        }
    }

    @Override // jd.C3937e
    public final C3937e i(C3933a c3933a, Character ch2) {
        return new C3934b(c3933a);
    }
}
