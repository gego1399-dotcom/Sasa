package com.google.android.recaptcha.internal;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class C5 extends E5 implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f31570b;

    public C5(byte[] bArr) {
        bArr.getClass();
        this.f31570b = bArr;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final int a() {
        return this.f31570b.length * 8;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final byte[] b() {
        return (byte[]) this.f31570b.clone();
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final int c() {
        byte[] bArr = this.f31570b;
        int length = bArr.length;
        if (!(length >= 4)) {
            throw new IllegalStateException(AbstractC2550t6.f("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final long d() {
        byte[] bArr = this.f31570b;
        int length = bArr.length;
        if (!(length >= 8)) {
            throw new IllegalStateException(AbstractC2550t6.f("HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        long j10 = bArr[0] & 255;
        for (int i10 = 1; i10 < Math.min(bArr.length, 8); i10++) {
            j10 |= (bArr[i10] & 255) << (i10 * 8);
        }
        return j10;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final byte[] e() {
        return this.f31570b;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final boolean f(E5 e52) {
        int length = e52.e().length;
        byte[] bArr = this.f31570b;
        if (bArr.length != length) {
            return false;
        }
        boolean z5 = true;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            z5 &= bArr[i10] == e52.e()[i10];
        }
        return z5;
    }
}
