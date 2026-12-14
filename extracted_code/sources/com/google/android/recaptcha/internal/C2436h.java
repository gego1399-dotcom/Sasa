package com.google.android.recaptcha.internal;

import io.sentry.SentryOptions;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import vi.C5066c;

/* renamed from: com.google.android.recaptcha.internal.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2436h implements Y5 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f32357a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f32358b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f32359c;

    public C2436h(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!AbstractC2550t6.l(1)) {
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Given public key's length is not 32.");
        }
        this.f32357a = (byte[]) bArr.clone();
        this.f32358b = bArr2;
        this.f32359c = bArr3;
        if (AbstractC2416e6.f32294a == null) {
            throw new IllegalStateException("Could not initialize Ed25519.");
        }
    }

    @Override // com.google.android.recaptcha.internal.Y5
    public final void a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f32358b;
        int length = bArr3.length;
        byte[] bArr4 = this.f32359c;
        if (length == 0 && bArr4.length == 0) {
            b(bArr, bArr2);
        } else {
            if (!U6.b(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            if (bArr4.length != 0) {
                bArr2 = M6.i(bArr2, bArr4);
            }
            b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr;
        if (bArr3.length != 64) {
            throw new GeneralSecurityException("The length of the signature is not 64.");
        }
        if (bArr3.length == 64) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr3, 32, 64);
            int i10 = 31;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                int i11 = copyOfRange[i10] & 255;
                int i12 = M6.f31856c[i10] & 255;
                if (i11 == i12) {
                    i10--;
                    bArr3 = bArr;
                } else if (i11 < i12) {
                    MessageDigest messageDigest = (MessageDigest) C2481m.f32500c.f32502a.a("SHA-512");
                    messageDigest.update(bArr3, 0, 32);
                    byte[] bArr4 = this.f32357a;
                    messageDigest.update(bArr4);
                    messageDigest.update(bArr2);
                    byte[] digest = messageDigest.digest();
                    long F5 = M6.F(0, digest) & 2097151;
                    long G5 = M6.G(2, digest) >> 5;
                    long F8 = M6.F(5, digest) >> 2;
                    long G10 = M6.G(7, digest) >> 7;
                    long G11 = M6.G(10, digest) >> 4;
                    long F10 = M6.F(13, digest) >> 1;
                    long G12 = M6.G(15, digest) >> 6;
                    long F11 = M6.F(18, digest) >> 3;
                    long F12 = M6.F(21, digest) & 2097151;
                    long G13 = M6.G(23, digest) >> 5;
                    long F13 = M6.F(26, digest) >> 2;
                    long G14 = M6.G(28, digest) >> 7;
                    long G15 = M6.G(31, digest) >> 4;
                    long F14 = M6.F(34, digest) >> 1;
                    long G16 = M6.G(36, digest) >> 6;
                    long F15 = M6.F(39, digest) >> 3;
                    long F16 = M6.F(42, digest) & 2097151;
                    long G17 = M6.G(44, digest) >> 5;
                    long F17 = (M6.F(47, digest) >> 2) & 2097151;
                    long G18 = (M6.G(49, digest) >> 7) & 2097151;
                    long G19 = (M6.G(52, digest) >> 4) & 2097151;
                    long F18 = (M6.F(55, digest) >> 1) & 2097151;
                    long G20 = (M6.G(57, digest) >> 6) & 2097151;
                    long G21 = M6.G(60, digest) >> 3;
                    long j10 = (G19 * 666643) + F12;
                    long j11 = (G18 * 666643) + F11;
                    long j12 = (F17 * 666643) + (G12 & 2097151);
                    long j13 = (j12 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j14 = j13 << 21;
                    long j15 = (F17 * 654183) + (G18 * 470296) + j10;
                    long j16 = (j15 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j17 = j16 << 21;
                    long j18 = (F17 * 136657) + (((G19 * 654183) + ((F18 * 470296) + ((G20 * 666643) + (F13 & 2097151)))) - (G18 * 997805));
                    long j19 = (j18 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j20 = j19 << 21;
                    long j21 = ((G19 * 136657) + (((G20 * 654183) + ((G21 * 470296) + (G15 & 2097151))) - (F18 * 997805))) - (G18 * 683901);
                    long j22 = (j21 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j23 = ((G20 * 136657) + ((G16 & 2097151) - (G21 * 997805))) - (F18 * 683901);
                    long j24 = (j23 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j25 = j24 << 21;
                    long j26 = F16 - (G21 * 683901);
                    long j27 = (j26 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j28 = (F17 * 470296) + j11 + j13;
                    long j29 = (j28 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j30 = j29 << 21;
                    long j31 = (((G18 * 654183) + ((G19 * 470296) + ((F18 * 666643) + (G13 & 2097151)))) - (F17 * 997805)) + j16;
                    long j32 = (j31 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j33 = j32 << 21;
                    long j34 = (((G18 * 136657) + (((F18 * 654183) + ((G20 * 470296) + ((G21 * 666643) + (G14 & 2097151)))) - (G19 * 997805))) - (F17 * 683901)) + j19;
                    long j35 = (j34 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j36 = j35 << 21;
                    long j37 = (((F18 * 136657) + (((G21 * 654183) + (F14 & 2097151)) - (G20 * 997805))) - (G19 * 683901)) + j22;
                    long j38 = (j37 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j39 = (((G21 * 136657) + F15) - (G20 * 683901)) + j24;
                    long j40 = (j39 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j41 = (j21 - (j22 << 21)) + j35;
                    long j42 = (j41 * 666643) + F5;
                    long j43 = (j42 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j44 = j43 << 21;
                    long j45 = (j23 - j25) + j38;
                    long j46 = j37 - (j38 << 21);
                    long j47 = (j41 * 654183) + (j46 * 470296) + (j45 * 666643) + (F8 & 2097151);
                    long j48 = (j47 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j49 = j48 << 21;
                    long j50 = (j26 - (j27 << 21)) + j40;
                    long j51 = j39 - (j40 << 21);
                    long j52 = (j41 * 136657) + (((j45 * 654183) + ((j51 * 470296) + ((j50 * 666643) + (G11 & 2097151)))) - (j46 * 997805));
                    long j53 = (j52 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j54 = j53 << 21;
                    long j55 = (G17 & 2097151) + j27;
                    long j56 = ((j45 * 136657) + (((j50 * 654183) + ((j55 * 470296) + (j12 - j14))) - (j51 * 997805))) - (j46 * 683901);
                    long j57 = (j56 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j58 = j57 << 21;
                    long j59 = ((j50 * 136657) + (((j15 - j17) + j29) - (j55 * 997805))) - (j51 * 683901);
                    long j60 = (j59 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j61 = j60 << 21;
                    long j62 = ((j18 - j20) + j32) - (j55 * 683901);
                    long j63 = (j62 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j64 = j63 << 21;
                    long j65 = (j41 * 470296) + (j46 * 666643) + (G5 & 2097151) + j43;
                    long j66 = (j65 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j67 = (((j46 * 654183) + ((j45 * 470296) + ((j51 * 666643) + (G10 & 2097151)))) - (j41 * 997805)) + j48;
                    long j68 = (j67 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j69 = (((j46 * 136657) + (((j51 * 654183) + ((j50 * 470296) + ((j55 * 666643) + (F10 & 2097151)))) - (j45 * 997805))) - (j41 * 683901)) + j53;
                    long j70 = (j69 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j71 = (((j51 * 136657) + (((j55 * 654183) + (j28 - j30)) - (j50 * 997805))) - (j45 * 683901)) + j57;
                    long j72 = (j71 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j73 = (((j55 * 136657) + (j31 - j33)) - (j50 * 683901)) + j60;
                    long j74 = (j73 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j75 = (j34 - j36) + j63;
                    long j76 = (j75 + SentryOptions.MAX_EVENT_SIZE_BYTES) >> 21;
                    long j77 = j76 << 21;
                    long j78 = (j76 * 666643) + (j42 - j44);
                    long j79 = j78 >> 21;
                    long j80 = j79 << 21;
                    long j81 = (j76 * 470296) + (j65 - (j66 << 21)) + j79;
                    long j82 = j81 >> 21;
                    long j83 = j82 << 21;
                    long j84 = (j76 * 654183) + (j47 - j49) + j66 + j82;
                    long j85 = j84 >> 21;
                    long j86 = j85 << 21;
                    long j87 = ((j67 - (j68 << 21)) - (j76 * 997805)) + j85;
                    long j88 = j87 >> 21;
                    long j89 = j88 << 21;
                    long j90 = (j76 * 136657) + (j52 - j54) + j68 + j88;
                    long j91 = j90 >> 21;
                    long j92 = j91 << 21;
                    long j93 = ((j69 - (j70 << 21)) - (j76 * 683901)) + j91;
                    long j94 = j93 >> 21;
                    long j95 = j94 << 21;
                    long j96 = (j56 - j58) + j70 + j94;
                    long j97 = j96 >> 21;
                    long j98 = j97 << 21;
                    long j99 = (j71 - (j72 << 21)) + j97;
                    long j100 = j99 >> 21;
                    long j101 = j100 << 21;
                    long j102 = (j59 - j61) + j72 + j100;
                    long j103 = j102 >> 21;
                    long j104 = j103 << 21;
                    long j105 = (j73 - (j74 << 21)) + j103;
                    long j106 = j105 >> 21;
                    long j107 = j106 << 21;
                    long j108 = (j62 - j64) + j74 + j106;
                    long j109 = j108 >> 21;
                    long j110 = j109 << 21;
                    long j111 = (j75 - j77) + j109;
                    long j112 = j111 >> 21;
                    long j113 = j112 << 21;
                    long j114 = (666643 * j112) + (j78 - j80);
                    long j115 = j114 >> 21;
                    long j116 = j115 << 21;
                    long j117 = (470296 * j112) + (j81 - j83) + j115;
                    long j118 = j117 >> 21;
                    long j119 = j118 << 21;
                    long j120 = (654183 * j112) + (j84 - j86) + j118;
                    long j121 = j120 >> 21;
                    long j122 = j121 << 21;
                    long j123 = ((j87 - j89) - (997805 * j112)) + j121;
                    long j124 = j123 >> 21;
                    long j125 = j124 << 21;
                    long j126 = (136657 * j112) + (j90 - j92) + j124;
                    long j127 = j126 >> 21;
                    long j128 = j127 << 21;
                    long j129 = ((j93 - j95) - (j112 * 683901)) + j127;
                    long j130 = j129 >> 21;
                    long j131 = j130 << 21;
                    long j132 = (j96 - j98) + j130;
                    long j133 = j132 >> 21;
                    long j134 = j133 << 21;
                    long j135 = (j99 - j101) + j133;
                    long j136 = j135 >> 21;
                    long j137 = j136 << 21;
                    long j138 = (j102 - j104) + j136;
                    long j139 = j138 >> 21;
                    long j140 = j139 << 21;
                    long j141 = (j105 - j107) + j139;
                    long j142 = j141 >> 21;
                    long j143 = j142 << 21;
                    long j144 = (j108 - j110) + j142;
                    long j145 = j144 >> 21;
                    digest[0] = (byte) (j114 - j116);
                    long j146 = j135 - j137;
                    long j147 = j132 - j134;
                    long j148 = j129 - j131;
                    long j149 = j126 - j128;
                    long j150 = j123 - j125;
                    long j151 = j120 - j122;
                    long j152 = j117 - j119;
                    digest[1] = (byte) (r13 >> 8);
                    digest[2] = (byte) ((r13 >> 16) | (j152 << 5));
                    digest[3] = (byte) (j152 >> 3);
                    digest[4] = (byte) (j152 >> 11);
                    digest[5] = (byte) ((j152 >> 19) | (j151 << 2));
                    digest[6] = (byte) (j151 >> 6);
                    digest[7] = (byte) ((j151 >> 14) | (j150 << 7));
                    digest[8] = (byte) (j150 >> 1);
                    digest[9] = (byte) (j150 >> 9);
                    digest[10] = (byte) ((j150 >> 17) | (j149 << 4));
                    digest[11] = (byte) (j149 >> 4);
                    digest[12] = (byte) (j149 >> 12);
                    digest[13] = (byte) ((j149 >> 20) | (j148 + j148));
                    digest[14] = (byte) (j148 >> 7);
                    digest[15] = (byte) ((j148 >> 15) | (j147 << 6));
                    digest[16] = (byte) (j147 >> 2);
                    digest[17] = (byte) (j147 >> 10);
                    digest[18] = (byte) ((j147 >> 18) | (j146 << 3));
                    long j153 = j144 - (j145 << 21);
                    long j154 = (j111 - j113) + j145;
                    long j155 = j141 - j143;
                    digest[19] = (byte) (j146 >> 5);
                    digest[20] = (byte) (j146 >> 13);
                    digest[21] = (byte) (j138 - j140);
                    digest[22] = (byte) (r9 >> 8);
                    digest[23] = (byte) ((r9 >> 16) | (j155 << 5));
                    digest[24] = (byte) (j155 >> 3);
                    digest[25] = (byte) (j155 >> 11);
                    digest[26] = (byte) ((j155 >> 19) | (j153 << 2));
                    digest[27] = (byte) (j153 >> 6);
                    digest[28] = (byte) ((j153 >> 14) | (j154 << 7));
                    digest[29] = (byte) (j154 >> 1);
                    digest[30] = (byte) (j154 >> 9);
                    digest[31] = (byte) (j154 >> 17);
                    long[] jArr = new long[10];
                    long[] F19 = AbstractC2550t6.F(bArr4);
                    long[] jArr2 = new long[10];
                    jArr2[0] = 1;
                    long[] jArr3 = new long[10];
                    long[] jArr4 = new long[10];
                    long[] jArr5 = new long[10];
                    long[] jArr6 = new long[10];
                    long[] jArr7 = new long[10];
                    AbstractC2550t6.D(jArr4, F19);
                    AbstractC2550t6.B(jArr5, jArr4, AbstractC2416e6.f32294a);
                    AbstractC2550t6.s(jArr4, jArr4, jArr2);
                    AbstractC2550t6.k(jArr5, jArr5, jArr2);
                    long[] jArr8 = new long[10];
                    AbstractC2550t6.D(jArr8, jArr5);
                    AbstractC2550t6.B(jArr8, jArr8, jArr5);
                    AbstractC2550t6.D(jArr, jArr8);
                    AbstractC2550t6.B(jArr, jArr, jArr5);
                    AbstractC2550t6.B(jArr, jArr, jArr4);
                    long[] jArr9 = new long[10];
                    long[] jArr10 = new long[10];
                    long[] jArr11 = new long[10];
                    AbstractC2550t6.D(jArr9, jArr);
                    AbstractC2550t6.D(jArr10, jArr9);
                    AbstractC2550t6.D(jArr10, jArr10);
                    AbstractC2550t6.B(jArr10, jArr, jArr10);
                    AbstractC2550t6.B(jArr9, jArr9, jArr10);
                    AbstractC2550t6.D(jArr9, jArr9);
                    AbstractC2550t6.B(jArr9, jArr10, jArr9);
                    AbstractC2550t6.D(jArr10, jArr9);
                    for (int i13 = 1; i13 < 5; i13++) {
                        AbstractC2550t6.D(jArr10, jArr10);
                    }
                    AbstractC2550t6.B(jArr9, jArr10, jArr9);
                    AbstractC2550t6.D(jArr10, jArr9);
                    for (int i14 = 1; i14 < 10; i14++) {
                        AbstractC2550t6.D(jArr10, jArr10);
                    }
                    AbstractC2550t6.B(jArr10, jArr10, jArr9);
                    AbstractC2550t6.D(jArr11, jArr10);
                    for (int i15 = 1; i15 < 20; i15++) {
                        AbstractC2550t6.D(jArr11, jArr11);
                    }
                    AbstractC2550t6.B(jArr10, jArr11, jArr10);
                    AbstractC2550t6.D(jArr10, jArr10);
                    for (int i16 = 1; i16 < 10; i16++) {
                        AbstractC2550t6.D(jArr10, jArr10);
                    }
                    AbstractC2550t6.B(jArr9, jArr10, jArr9);
                    AbstractC2550t6.D(jArr10, jArr9);
                    for (int i17 = 1; i17 < 50; i17++) {
                        AbstractC2550t6.D(jArr10, jArr10);
                    }
                    AbstractC2550t6.B(jArr10, jArr10, jArr9);
                    AbstractC2550t6.D(jArr11, jArr10);
                    for (int i18 = 1; i18 < 100; i18++) {
                        AbstractC2550t6.D(jArr11, jArr11);
                    }
                    AbstractC2550t6.B(jArr10, jArr11, jArr10);
                    AbstractC2550t6.D(jArr10, jArr10);
                    for (int i19 = 1; i19 < 50; i19++) {
                        AbstractC2550t6.D(jArr10, jArr10);
                    }
                    AbstractC2550t6.B(jArr9, jArr10, jArr9);
                    AbstractC2550t6.D(jArr9, jArr9);
                    AbstractC2550t6.D(jArr9, jArr9);
                    AbstractC2550t6.B(jArr, jArr9, jArr);
                    AbstractC2550t6.B(jArr, jArr, jArr8);
                    AbstractC2550t6.B(jArr, jArr, jArr4);
                    AbstractC2550t6.D(jArr6, jArr);
                    AbstractC2550t6.B(jArr6, jArr6, jArr5);
                    AbstractC2550t6.s(jArr7, jArr6, jArr4);
                    if (M6.v(jArr7)) {
                        AbstractC2550t6.k(jArr7, jArr6, jArr4);
                        if (M6.v(jArr7)) {
                            throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                        }
                        AbstractC2550t6.B(jArr, jArr, AbstractC2416e6.f32296c);
                    }
                    if (!M6.v(jArr) && ((bArr4[31] & 255) >> 7) != 0) {
                        throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
                    }
                    if ((AbstractC2550t6.G(jArr)[0] & 1) == ((bArr4[31] & 255) >> 7)) {
                        for (int i20 = 0; i20 < 10; i20++) {
                            jArr[i20] = -jArr[i20];
                        }
                    }
                    AbstractC2550t6.B(jArr3, jArr, F19);
                    int i21 = 28;
                    C5066c c5066c = new C5066c(jArr, F19, jArr2, i21);
                    C2407d6[] c2407d6Arr = new C2407d6[8];
                    c2407d6Arr[0] = new C2407d6(new Ve.a(i21, c5066c, jArr3, false));
                    V2.r rVar = new V2.r(25, new C5066c(28), new long[10]);
                    M6.B(rVar, c5066c);
                    Ve.a aVar = new Ve.a(rVar);
                    for (int i22 = 1; i22 < 8; i22++) {
                        M6.y(rVar, aVar, c2407d6Arr[i22 - 1]);
                        c2407d6Arr[i22] = new C2407d6(new Ve.a(rVar));
                    }
                    byte[] E10 = M6.E(digest);
                    byte[] E11 = M6.E(copyOfRange);
                    V2.r rVar2 = new V2.r(25, (byte) 0);
                    Ve.a aVar2 = new Ve.a(28);
                    int i23 = 255;
                    while (i23 >= 0 && E10[i23] == 0 && E11[i23] == 0) {
                        i23--;
                    }
                    while (i23 >= 0) {
                        M6.B(rVar2, new C5066c(rVar2));
                        byte b7 = E10[i23];
                        if (b7 > 0) {
                            Ve.a.v(aVar2, rVar2);
                            M6.y(rVar2, aVar2, c2407d6Arr[E10[i23] / 2]);
                        } else if (b7 < 0) {
                            Ve.a.v(aVar2, rVar2);
                            M6.A(rVar2, aVar2, c2407d6Arr[(-E10[i23]) / 2]);
                        }
                        byte b8 = E11[i23];
                        if (b8 > 0) {
                            Ve.a.v(aVar2, rVar2);
                            M6.y(rVar2, aVar2, AbstractC2416e6.f32298e[E11[i23] / 2]);
                        } else if (b8 < 0) {
                            Ve.a.v(aVar2, rVar2);
                            M6.A(rVar2, aVar2, AbstractC2416e6.f32298e[(-E11[i23]) / 2]);
                        }
                        i23--;
                    }
                    byte[] M8 = new C5066c(rVar2).M();
                    for (int i24 = 0; i24 < 32; i24++) {
                        if (M8[i24] == bArr[i24]) {
                        }
                    }
                    return;
                }
            }
        }
        throw new GeneralSecurityException("Signature check failed.");
    }
}
