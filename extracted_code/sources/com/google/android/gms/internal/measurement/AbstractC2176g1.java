package com.google.android.gms.internal.measurement;

import java.nio.charset.StandardCharsets;

/* renamed from: com.google.android.gms.internal.measurement.g1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2176g1 {
    static {
        int i10 = O.f29847a;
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

    public static int b(String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = str.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                try {
                    int length2 = str.length();
                    while (i11 < length2) {
                        char charAt2 = str.charAt(i11);
                        if (charAt2 < 2048) {
                            i10 += (127 - charAt2) >>> 31;
                        } else {
                            i10 += 2;
                            if (charAt2 >= 55296 && charAt2 <= 57343) {
                                if (Character.codePointAt(str, i11) < 65536) {
                                    throw new C2166f1(P.c(length2, i11, (byte) 32, "Unpaired surrogate at index ", " of "));
                                }
                                i11++;
                            }
                        }
                        i11++;
                    }
                    i12 += i10;
                } catch (C2166f1 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
        }
        if (i12 >= length) {
            return i12;
        }
        long j10 = i12 + 4294967296L;
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 34);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(j10);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        return r13 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(java.lang.String r11, byte[] r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC2176g1.c(java.lang.String, byte[], int, int):int");
    }

    public static String d(int i10, int i11, byte[] bArr) {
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
                            throw new C2364z0("Protocol message had invalid UTF-8.");
                        }
                        byte b11 = bArr[i14];
                        int i15 = i10 + 3;
                        byte b12 = bArr[i10 + 2];
                        i10 += 4;
                        byte b13 = bArr[i15];
                        if (!za.i.w0(b11)) {
                            if ((((b11 + 112) + (b8 << 28)) >> 30) == 0 && !za.i.w0(b12) && !za.i.w0(b13)) {
                                int i16 = ((b11 & 63) << 12) | ((b8 & 7) << 18) | ((b12 & 63) << 6) | (b13 & 63);
                                cArr[i13] = (char) ((i16 >>> 10) + 55232);
                                cArr[i13 + 1] = (char) ((i16 & 1023) + 56320);
                                i13 += 2;
                            }
                        }
                        throw new C2364z0("Protocol message had invalid UTF-8.");
                    }
                    if (i14 >= i12 - 1) {
                        throw new C2364z0("Protocol message had invalid UTF-8.");
                    }
                    int i17 = i13 + 1;
                    int i18 = i10 + 2;
                    byte b14 = bArr[i14];
                    i10 += 3;
                    byte b15 = bArr[i18];
                    if (!za.i.w0(b14)) {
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
                        if (!za.i.w0(b15)) {
                            cArr[i13] = (char) (((b14 & 63) << 6) | ((b8 & 15) << 12) | (b15 & 63));
                            i13 = i17;
                        }
                    }
                    throw new C2364z0("Protocol message had invalid UTF-8.");
                }
                if (i14 >= i12) {
                    throw new C2364z0("Protocol message had invalid UTF-8.");
                }
                int i19 = i13 + 1;
                i10 += 2;
                byte b16 = bArr[i14];
                if (b8 < -62 || za.i.w0(b16)) {
                    throw new C2364z0("Protocol message had invalid UTF-8.");
                }
                cArr[i13] = (char) ((b16 & 63) | ((b8 & 31) << 6));
                i13 = i19;
            }
        }
        return new String(cArr, 0, i13);
    }
}
