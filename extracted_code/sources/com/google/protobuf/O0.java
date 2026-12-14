package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class O0 extends B0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33404c;

    public /* synthetic */ O0(int i10) {
        this.f33404c = i10;
    }

    public static int c0(long j10, byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            B0 b0 = Q0.f33405a;
            if (i10 > -12) {
                return -1;
            }
            return i10;
        }
        if (i11 == 1) {
            return Q0.d(i10, N0.g(j10, bArr));
        }
        if (i11 == 2) {
            return Q0.e(i10, N0.g(j10, bArr), N0.g(j10 + 1, bArr));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    @Override // com.google.protobuf.B0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String I(int r8, int r9, byte[] r10) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.O0.I(int, int, byte[]):java.lang.String");
    }

    @Override // com.google.protobuf.B0
    public final String K(int i10, ByteBuffer byteBuffer, int i11) {
        long j10;
        byte e10;
        byte e11;
        switch (this.f33404c) {
            case 0:
                return B0.J(i10, byteBuffer, i11);
            default:
                if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
                }
                long j11 = N0.f33398c.j(N0.f33402g, byteBuffer) + i10;
                long j12 = i11 + j11;
                char[] cArr = new char[i11];
                int i12 = 0;
                while (true) {
                    j10 = 1;
                    if (j11 < j12 && (e11 = N0.f33398c.e(j11)) >= 0) {
                        j11++;
                        cArr[i12] = (char) e11;
                        i12++;
                    }
                }
                int i13 = i12;
                while (j11 < j12) {
                    long j13 = j11 + j10;
                    M0 m02 = N0.f33398c;
                    byte e12 = m02.e(j11);
                    if (e12 >= 0) {
                        int i14 = i13 + 1;
                        cArr[i13] = (char) e12;
                        while (j13 < j12 && (e10 = N0.f33398c.e(j13)) >= 0) {
                            j13 += j10;
                            cArr[i14] = (char) e10;
                            i14++;
                        }
                        i13 = i14;
                        j11 = j13;
                    } else if (e12 < -32) {
                        if (j13 >= j12) {
                            throw W.b();
                        }
                        j11 += 2;
                        B0.b(e12, m02.e(j13), cArr, i13);
                        i13++;
                    } else if (e12 < -16) {
                        if (j13 >= j12 - j10) {
                            throw W.b();
                        }
                        long j14 = j11 + 2;
                        j11 += 3;
                        B0.c(e12, m02.e(j13), m02.e(j14), cArr, i13);
                        i13++;
                    } else {
                        if (j13 >= j12 - 2) {
                            throw W.b();
                        }
                        byte e13 = m02.e(j13);
                        long j15 = j11 + 3;
                        byte e14 = m02.e(j11 + 2);
                        j11 += 4;
                        B0.a(e12, e13, e14, m02.e(j15), cArr, i13);
                        i13 += 2;
                    }
                    j10 = 1;
                }
                return new String(cArr, 0, i13);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return r27 + r3;
     */
    @Override // com.google.protobuf.B0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Q(java.lang.String r25, byte[] r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.O0.Q(java.lang.String, byte[], int, int):int");
    }

    @Override // com.google.protobuf.B0
    public final int Z(int i10, int i11, byte[] bArr) {
        int i12;
        long j10;
        int i13 = i10;
        switch (this.f33404c) {
            case 0:
                break;
            default:
                if ((i13 | i11 | (bArr.length - i11)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i13), Integer.valueOf(i11)));
                }
                long j11 = i13;
                int i14 = (int) (i11 - j11);
                long j12 = 1;
                if (i14 < 16) {
                    i12 = 0;
                } else {
                    int i15 = 8 - (((int) j11) & 7);
                    long j13 = j11;
                    i12 = 0;
                    while (true) {
                        if (i12 < i15) {
                            long j14 = j13 + 1;
                            if (N0.g(j13, bArr) >= 0) {
                                i12++;
                                j13 = j14;
                            }
                        } else {
                            while (true) {
                                int i16 = i12 + 8;
                                if (i16 <= i14) {
                                    if ((N0.f33398c.j(N0.f33401f + j13, bArr) & (-9187201950435737472L)) == 0) {
                                        j13 += 8;
                                        i12 = i16;
                                    }
                                }
                            }
                            while (true) {
                                if (i12 < i14) {
                                    long j15 = j13 + 1;
                                    if (N0.g(j13, bArr) >= 0) {
                                        i12++;
                                        j13 = j15;
                                    }
                                } else {
                                    i12 = i14;
                                }
                            }
                        }
                    }
                }
                int i17 = i14 - i12;
                long j16 = j11 + i12;
                while (true) {
                    byte b7 = 0;
                    while (true) {
                        if (i17 > 0) {
                            long j17 = j16 + j12;
                            b7 = N0.g(j16, bArr);
                            if (b7 >= 0) {
                                i17--;
                                j16 = j17;
                            } else {
                                j16 = j17;
                            }
                        }
                    }
                    if (i17 == 0) {
                        return 0;
                    }
                    int i18 = i17 - 1;
                    if (b7 < -32) {
                        if (i18 == 0) {
                            return b7;
                        }
                        i17 -= 2;
                        if (b7 >= -62) {
                            long j18 = j16 + j12;
                            if (N0.g(j16, bArr) <= -65) {
                                j10 = j12;
                                j16 = j18;
                                j12 = j10;
                            }
                        }
                    } else if (b7 >= -16) {
                        j10 = j12;
                        if (i18 < 3) {
                            return c0(j16, bArr, b7, i18);
                        }
                        i17 -= 4;
                        long j19 = j16 + j10;
                        byte g8 = N0.g(j16, bArr);
                        if (g8 <= -65) {
                            if ((((g8 + 112) + (b7 << 28)) >> 30) == 0) {
                                long j20 = 2 + j16;
                                if (N0.g(j19, bArr) <= -65) {
                                    j16 += 3;
                                    if (N0.g(j20, bArr) <= -65) {
                                        j12 = j10;
                                    }
                                }
                            }
                        }
                    } else {
                        if (i18 < 2) {
                            return c0(j16, bArr, b7, i18);
                        }
                        i17 -= 3;
                        j10 = j12;
                        long j21 = j16 + j10;
                        byte g9 = N0.g(j16, bArr);
                        if (g9 <= -65 && ((b7 != -32 || g9 >= -96) && (b7 != -19 || g9 < -96))) {
                            j16 += 2;
                            if (N0.g(j21, bArr) <= -65) {
                                j12 = j10;
                            }
                        }
                    }
                }
                return -1;
        }
        while (i13 < i11 && bArr[i13] >= 0) {
            i13++;
        }
        if (i13 < i11) {
            while (i13 < i11) {
                int i19 = i13 + 1;
                byte b8 = bArr[i13];
                if (b8 < 0) {
                    if (b8 < -32) {
                        if (i19 >= i11) {
                            return b8;
                        }
                        if (b8 >= -62) {
                            i13 += 2;
                            if (bArr[i19] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b8 < -16) {
                        if (i19 >= i11 - 1) {
                            return Q0.a(i19, i11, bArr);
                        }
                        int i20 = i13 + 2;
                        byte b10 = bArr[i19];
                        if (b10 <= -65 && ((b8 != -32 || b10 >= -96) && (b8 != -19 || b10 < -96))) {
                            i13 += 3;
                            if (bArr[i20] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i19 >= i11 - 2) {
                        return Q0.a(i19, i11, bArr);
                    }
                    int i21 = i13 + 2;
                    byte b11 = bArr[i19];
                    if (b11 <= -65) {
                        if ((((b11 + 112) + (b8 << 28)) >> 30) == 0) {
                            int i22 = i13 + 3;
                            if (bArr[i21] <= -65) {
                                i13 += 4;
                                if (bArr[i22] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                i13 = i19;
            }
        }
        return 0;
    }
}
