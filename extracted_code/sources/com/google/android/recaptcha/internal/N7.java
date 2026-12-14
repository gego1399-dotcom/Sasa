package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class N7 extends i8 {

    /* renamed from: d, reason: collision with root package name */
    public final Q7 f31881d;

    /* renamed from: e, reason: collision with root package name */
    public final C2446i0 f31882e;

    public N7(Q7 q72, C2446i0 c2446i0) {
        this.f31881d = q72;
        this.f31882e = c2446i0;
    }

    public static N7 I(Q7 q72, C2446i0 c2446i0) {
        int i10;
        C2534s c2534s = (C2534s) c2446i0.f32377a;
        if (c2534s.f32619a.length != 32) {
            int length = c2534s.f32619a.length;
            throw new GeneralSecurityException(A.B.j(length, "Ed25519 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(length).length() + 65)));
        }
        byte[] b7 = q72.f31937e.b();
        byte[] b8 = c2534s.b();
        MessageDigest messageDigest = (MessageDigest) C2481m.f32500c.f32502a.a("SHA-512");
        messageDigest.update(b8, 0, 32);
        byte[] digest = messageDigest.digest();
        digest[0] = (byte) (digest[0] & 248);
        int i11 = digest[31] & Byte.MAX_VALUE;
        digest[31] = (byte) i11;
        digest[31] = (byte) (i11 | 64);
        byte[] bArr = new byte[64];
        int i12 = 0;
        while (true) {
            if (i12 >= 32) {
                break;
            }
            int i13 = i12 + i12;
            bArr[i13] = (byte) (digest[i12] & 15);
            bArr[i13 + 1] = (byte) ((digest[i12] & 255) >> 4);
            i12++;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < 63) {
            byte b10 = (byte) (bArr[i14] + i15);
            bArr[i14] = b10;
            int i16 = (b10 + 8) >> 4;
            bArr[i14] = (byte) (b10 - (i16 << 4));
            i14++;
            i15 = i16;
        }
        bArr[63] = (byte) (bArr[63] + i15);
        V2.r rVar = new V2.r(25, (byte) 0);
        Ve.a aVar = new Ve.a(28);
        for (i10 = 1; i10 < 64; i10 += 2) {
            C2398c6 c2398c6 = new C2398c6();
            M6.D(c2398c6, i10 / 2, bArr[i10]);
            Ve.a.v(aVar, rVar);
            M6.y(rVar, aVar, c2398c6);
        }
        C5066c c5066c = new C5066c(28);
        C5066c.J(rVar, c5066c);
        M6.B(rVar, c5066c);
        C5066c.J(rVar, c5066c);
        M6.B(rVar, c5066c);
        C5066c.J(rVar, c5066c);
        M6.B(rVar, c5066c);
        C5066c.J(rVar, c5066c);
        M6.B(rVar, c5066c);
        for (int i17 = 0; i17 < 64; i17 += 2) {
            C2398c6 c2398c62 = new C2398c6();
            M6.D(c2398c62, i17 / 2, bArr[i17]);
            Ve.a.v(aVar, rVar);
            M6.y(rVar, aVar, c2398c62);
        }
        C5066c c5066c2 = new C5066c(rVar);
        long[] jArr = new long[10];
        AbstractC2550t6.D(jArr, (long[]) c5066c2.f56856b);
        long[] jArr2 = new long[10];
        AbstractC2550t6.D(jArr2, (long[]) c5066c2.f56857c);
        long[] jArr3 = new long[10];
        AbstractC2550t6.D(jArr3, (long[]) c5066c2.f56858d);
        long[] jArr4 = new long[10];
        AbstractC2550t6.D(jArr4, jArr3);
        long[] jArr5 = new long[10];
        AbstractC2550t6.s(jArr5, jArr2, jArr);
        AbstractC2550t6.B(jArr5, jArr5, jArr3);
        long[] jArr6 = new long[10];
        AbstractC2550t6.B(jArr6, jArr, jArr2);
        AbstractC2550t6.B(jArr6, jArr6, AbstractC2416e6.f32294a);
        AbstractC2550t6.k(jArr6, jArr6, jArr4);
        AbstractC2550t6.v(jArr6, jArr6);
        if (!MessageDigest.isEqual(AbstractC2550t6.G(jArr5), AbstractC2550t6.G(jArr6))) {
            throw new IllegalStateException("arithmetic error in scalar multiplication");
        }
        if (Arrays.equals(b7, c5066c2.M())) {
            return new N7(q72, c2446i0);
        }
        throw new GeneralSecurityException("Ed25519 keys mismatch");
    }

    @Override // com.google.android.recaptcha.internal.i8
    public final /* synthetic */ j8 H() {
        return this.f31881d;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final W5 d() {
        return this.f31881d.f31936d;
    }
}
