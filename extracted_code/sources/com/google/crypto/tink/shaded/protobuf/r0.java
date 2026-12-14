package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes.dex */
public final class r0 extends P4.y {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f32974k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(int i10) {
        super(15);
        this.f32974k = i10;
    }

    public static int O0(int i10, long j10, byte[] bArr) {
        int i11 = 0;
        if (i10 < 16) {
            return 0;
        }
        while (true) {
            int i12 = i11 + 8;
            if (i12 > i10) {
                break;
            }
            if ((q0.f32967c.h(q0.f32970f + j10, bArr) & (-9187201950435737472L)) != 0) {
                break;
            }
            j10 += 8;
            i11 = i12;
        }
        while (i11 < i10) {
            long j11 = 1 + j10;
            if (q0.g(j10, bArr) < 0) {
                return i11;
            }
            i11++;
            j10 = j11;
        }
        return i10;
    }

    public static int P0(long j10, byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            P4.y yVar = t0.f32975a;
            if (i10 > -12) {
                return -1;
            }
            return i10;
        }
        if (i11 == 1) {
            return t0.c(i10, q0.g(j10, bArr));
        }
        if (i11 == 2) {
            return t0.d(i10, q0.g(j10, bArr), q0.g(j10 + 1, bArr));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x010c  */
    @Override // P4.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String M(int r11, int r12, byte[] r13) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.r0.M(int, int, byte[]):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return r27 + r3;
     */
    @Override // P4.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int O(java.lang.String r25, byte[] r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.r0.O(java.lang.String, byte[], int, int):int");
    }

    @Override // P4.y
    public final int w0(int i10, int i11, byte[] bArr) {
        switch (this.f32974k) {
            case 0:
                break;
            default:
                if ((i10 | i11 | (bArr.length - i11)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
                }
                long j10 = i10;
                int i12 = (int) (i11 - j10);
                int O02 = O0(i12, j10, bArr);
                int i13 = i12 - O02;
                long j11 = j10 + O02;
                while (true) {
                    byte b7 = 0;
                    while (true) {
                        if (i13 > 0) {
                            long j12 = j11 + 1;
                            b7 = q0.g(j11, bArr);
                            if (b7 >= 0) {
                                i13--;
                                j11 = j12;
                            } else {
                                j11 = j12;
                            }
                        }
                    }
                    if (i13 != 0) {
                        int i14 = i13 - 1;
                        if (b7 >= -32) {
                            if (b7 >= -16) {
                                if (i14 >= 3) {
                                    i13 -= 4;
                                    long j13 = 1 + j11;
                                    byte g8 = q0.g(j11, bArr);
                                    if (g8 > -65) {
                                        break;
                                    } else {
                                        if ((((g8 + 112) + (b7 << 28)) >> 30) != 0) {
                                            break;
                                        } else {
                                            long j14 = 2 + j11;
                                            if (q0.g(j13, bArr) > -65) {
                                                break;
                                            } else {
                                                j11 += 3;
                                                if (q0.g(j14, bArr) > -65) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    return P0(j11, bArr, b7, i14);
                                }
                            } else {
                                if (i14 < 2) {
                                    return P0(j11, bArr, b7, i14);
                                }
                                i13 -= 3;
                                long j15 = 1 + j11;
                                byte g9 = q0.g(j11, bArr);
                                if (g9 <= -65 && ((b7 != -32 || g9 >= -96) && (b7 != -19 || g9 < -96))) {
                                    j11 += 2;
                                    if (q0.g(j15, bArr) > -65) {
                                        break;
                                    }
                                }
                            }
                        } else if (i14 != 0) {
                            i13 -= 2;
                            if (b7 < -62) {
                                break;
                            } else {
                                long j16 = 1 + j11;
                                if (q0.g(j11, bArr) > -65) {
                                    break;
                                } else {
                                    j11 = j16;
                                }
                            }
                        } else {
                            return b7;
                        }
                    } else {
                        return 0;
                    }
                }
                break;
        }
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 < i11) {
            while (i10 < i11) {
                int i15 = i10 + 1;
                byte b8 = bArr[i10];
                if (b8 < 0) {
                    if (b8 < -32) {
                        if (i15 >= i11) {
                            return b8;
                        }
                        if (b8 >= -62) {
                            i10 += 2;
                            if (bArr[i15] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b8 < -16) {
                        if (i15 >= i11 - 1) {
                            return t0.a(i15, i11, bArr);
                        }
                        int i16 = i10 + 2;
                        byte b10 = bArr[i15];
                        if (b10 <= -65 && ((b8 != -32 || b10 >= -96) && (b8 != -19 || b10 < -96))) {
                            i10 += 3;
                            if (bArr[i16] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i15 >= i11 - 2) {
                        return t0.a(i15, i11, bArr);
                    }
                    int i17 = i10 + 2;
                    byte b11 = bArr[i15];
                    if (b11 <= -65) {
                        if ((((b11 + 112) + (b8 << 28)) >> 30) == 0) {
                            int i18 = i10 + 3;
                            if (bArr[i17] <= -65) {
                                i10 += 4;
                                if (bArr[i18] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                i10 = i15;
            }
        }
        return 0;
    }
}
