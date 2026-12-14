package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public abstract class K0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f31801a = 0;

    static {
        int i10 = AbstractC2570w.f32705a;
    }

    public static boolean a(int i10, int i11, byte[] bArr) {
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i11) {
            return true;
        }
        while (i10 < i11) {
            int i12 = i10 + 1;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                i10 = i12;
            } else {
                if (b7 < -32) {
                    if (i12 < i11 && b7 >= -62) {
                        i10 += 2;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return false;
                }
                if (b7 >= -16) {
                    if (i12 >= i11 - 2) {
                        return false;
                    }
                    int i13 = i10 + 2;
                    byte b8 = bArr[i12];
                    if (b8 <= -65) {
                        if ((((b8 + 112) + (b7 << 28)) >> 30) == 0) {
                            int i14 = i10 + 3;
                            if (bArr[i13] <= -65) {
                                i10 += 4;
                                if (bArr[i14] > -65) {
                                }
                            }
                        }
                    }
                    return false;
                }
                if (i12 >= i11 - 1) {
                    return false;
                }
                int i15 = i10 + 2;
                byte b10 = bArr[i12];
                if (b10 > -65 || (b7 == -32 && b10 < -96)) {
                    return false;
                }
                if (b7 == -19 && b10 >= -96) {
                    return false;
                }
                i10 += 3;
                if (bArr[i15] > -65) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        return r13 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b(java.lang.String r11, byte[] r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.K0.b(java.lang.String, byte[], int, int):int");
    }

    public static String c(int i10, int i11, byte[] bArr) {
        if (i11 == 0) {
            return "";
        }
        int length = bArr.length;
        if ((((length - i10) - i11) | i10 | i11) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        int i12 = i10 + i11;
        char[] cArr = new char[i11];
        int i13 = 0;
        while (i10 < i12) {
            byte b7 = bArr[i10];
            if (b7 < 0) {
                break;
            }
            i10++;
            cArr[i13] = (char) b7;
            i13++;
        }
        while (i10 < i12) {
            int i14 = i10 + 1;
            byte b8 = bArr[i10];
            if (b8 >= 0) {
                cArr[i13] = (char) b8;
                i13++;
                i10 = i14;
                while (i10 < i12) {
                    byte b10 = bArr[i10];
                    if (b10 >= 0) {
                        i10++;
                        cArr[i13] = (char) b10;
                        i13++;
                    }
                }
            } else {
                if (b8 >= -32) {
                    if (b8 >= -16) {
                        if (i14 >= i12 - 2) {
                            throw new C2392c0("Protocol message had invalid UTF-8.");
                        }
                        byte b11 = bArr[i14];
                        int i15 = i10 + 3;
                        byte b12 = bArr[i10 + 2];
                        i10 += 4;
                        byte b13 = bArr[i15];
                        if (!M6.u(b11)) {
                            if ((((b11 + 112) + (b8 << 28)) >> 30) == 0 && !M6.u(b12) && !M6.u(b13)) {
                                int i16 = ((b11 & 63) << 12) | ((b8 & 7) << 18) | ((b12 & 63) << 6) | (b13 & 63);
                                cArr[i13] = (char) ((i16 >>> 10) + 55232);
                                cArr[i13 + 1] = (char) ((i16 & 1023) + 56320);
                                i13 += 2;
                            }
                        }
                        throw new C2392c0("Protocol message had invalid UTF-8.");
                    }
                    if (i14 >= i12 - 1) {
                        throw new C2392c0("Protocol message had invalid UTF-8.");
                    }
                    int i17 = i13 + 1;
                    int i18 = i10 + 2;
                    byte b14 = bArr[i14];
                    i10 += 3;
                    byte b15 = bArr[i18];
                    if (!M6.u(b14)) {
                        if (b8 == -32) {
                            if (b14 >= -96) {
                                b8 = -32;
                            }
                        }
                        if (b8 == -19) {
                            if (b14 < -96) {
                                b8 = -19;
                            }
                        }
                        if (!M6.u(b15)) {
                            cArr[i13] = (char) (((b14 & 63) << 6) | ((b8 & 15) << 12) | (b15 & 63));
                            i13 = i17;
                        }
                    }
                    throw new C2392c0("Protocol message had invalid UTF-8.");
                }
                if (i14 >= i12) {
                    throw new C2392c0("Protocol message had invalid UTF-8.");
                }
                int i19 = i13 + 1;
                i10 += 2;
                byte b16 = bArr[i14];
                if (b8 < -62 || M6.u(b16)) {
                    throw new C2392c0("Protocol message had invalid UTF-8.");
                }
                cArr[i13] = (char) ((b16 & 63) | ((b8 & 31) << 6));
                i13 = i19;
            }
        }
        return new String(cArr, 0, i13);
    }
}
