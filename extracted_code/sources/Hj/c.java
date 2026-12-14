package Hj;

import Rh.C;
import androidx.room.I;
import j0.f;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: f, reason: collision with root package name */
    public static final a f6669f;

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f6670g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f6671h;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6672a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6673b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6674c;

    /* renamed from: d, reason: collision with root package name */
    public final b f6675d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6676e;

    static {
        b bVar = b.f6665a;
        f6669f = new a(false, false, -1, bVar);
        f6670g = new byte[]{13, 10};
        f6671h = new c(true, false, -1, bVar);
        new c(false, true, 76, bVar);
        new c(false, true, 64, bVar);
    }

    public c(boolean z5, boolean z6, int i10, b bVar) {
        this.f6672a = z5;
        this.f6673b = z6;
        this.f6674c = i10;
        this.f6675d = bVar;
        if (z5 && z6) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f6676e = i10 / 4;
    }

    public static byte[] a(c cVar, String source) {
        int i10;
        int i11;
        boolean z5;
        int[] iArr;
        int i12;
        int length = source.length();
        cVar.getClass();
        b bVar = cVar.f6675d;
        Intrinsics.d(source, "source");
        int i13 = 0;
        o.c(0, length, source.length());
        String substring = source.substring(0, length);
        Intrinsics.c(substring, "substring(...)");
        byte[] bytes = substring.getBytes(kotlin.text.a.f50921c);
        Intrinsics.c(bytes, "getBytes(...)");
        int length2 = bytes.length;
        boolean z6 = cVar.f6673b;
        o.c(0, length2, bytes.length);
        int i14 = 8;
        char c2 = 6;
        int i15 = -2;
        if (length2 == 0) {
            i11 = 0;
        } else {
            if (length2 == 1) {
                throw new IllegalArgumentException(f.f(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
            }
            if (z6) {
                i10 = length2;
                int i16 = 0;
                while (true) {
                    if (i16 >= length2) {
                        break;
                    }
                    int i17 = d.f6678b[bytes[i16] & 255];
                    if (i17 < 0) {
                        if (i17 == -2) {
                            i10 -= length2 - i16;
                            break;
                        }
                        i10--;
                    }
                    i16++;
                }
            } else if (bytes[length2 - 1] == 61) {
                i10 = length2 - 1;
                if (bytes[length2 - 2] == 61) {
                    i10 = length2 - 2;
                }
            } else {
                i10 = length2;
            }
            i11 = (int) ((i10 * 6) / 8);
        }
        byte[] bArr = new byte[i11];
        int[] iArr2 = cVar.f6672a ? d.f6680d : d.f6678b;
        int i18 = -8;
        int i19 = 0;
        int i20 = 0;
        int i21 = -8;
        while (true) {
            char c4 = c2;
            int i22 = i14;
            if (i19 >= length2) {
                z5 = false;
                break;
            }
            if (i21 != i18 || (i12 = i19 + 3) >= length2) {
                iArr = iArr2;
            } else {
                iArr = iArr2;
                int i23 = i19 + 4;
                int i24 = (iArr[bytes[i19 + 2] & 255] << 6) | (iArr2[bytes[i19 + 1] & 255] << 12) | (iArr2[bytes[i19] & 255] << 18) | iArr[bytes[i12] & 255];
                if (i24 >= 0) {
                    bArr[i13] = (byte) (i24 >> 16);
                    int i25 = i13 + 2;
                    bArr[i13 + 1] = (byte) (i24 >> 8);
                    i13 += 3;
                    bArr[i25] = (byte) i24;
                    c2 = c4;
                    i14 = i22;
                    iArr2 = iArr;
                    i19 = i23;
                    i15 = -2;
                    i18 = -8;
                }
            }
            int i26 = bytes[i19] & 255;
            int i27 = iArr[i26];
            if (i27 >= 0) {
                i19++;
                i20 = (i20 << 6) | i27;
                int i28 = i21 + 6;
                if (i28 >= 0) {
                    bArr[i13] = (byte) (i20 >>> i28);
                    i20 &= (1 << i28) - 1;
                    i21 -= 2;
                    i13++;
                } else {
                    i21 = i28;
                }
                c2 = c4;
                iArr2 = iArr;
                i14 = 8;
            } else if (i27 == -2) {
                if (i21 == -8) {
                    throw new IllegalArgumentException(f.f(i19, "Redundant pad character at index "));
                }
                if (i21 != -6) {
                    if (i21 != -4) {
                        if (i21 != -2) {
                            throw new IllegalStateException("Unreachable");
                        }
                    } else {
                        if (bVar == b.f6666b) {
                            throw new IllegalArgumentException(f.f(i19, "The padding option is set to ABSENT, but the input has a pad character at index "));
                        }
                        int i29 = i19 + 1;
                        if (z6) {
                            while (i29 < length2) {
                                if (d.f6678b[bytes[i29] & 255] != -1) {
                                    break;
                                }
                                i29++;
                            }
                        }
                        if (i29 == length2 || bytes[i29] != 61) {
                            throw new IllegalArgumentException(f.f(i29, "Missing one pad character at index "));
                        }
                        i19 = i29 + 1;
                        z5 = true;
                        i15 = -2;
                    }
                } else if (bVar == b.f6666b) {
                    throw new IllegalArgumentException(f.f(i19, "The padding option is set to ABSENT, but the input has a pad character at index "));
                }
                i19++;
                z5 = true;
                i15 = -2;
            } else {
                if (!z6) {
                    StringBuilder sb2 = new StringBuilder("Invalid symbol '");
                    sb2.append((char) i26);
                    sb2.append("'(");
                    I.P(i22);
                    String num = Integer.toString(i26, i22);
                    Intrinsics.c(num, "toString(...)");
                    sb2.append(num);
                    sb2.append(") at index ");
                    sb2.append(i19);
                    throw new IllegalArgumentException(sb2.toString());
                }
                i19++;
                c2 = c4;
                i14 = i22;
                iArr2 = iArr;
            }
            i15 = -2;
            i18 = -8;
        }
        if (i21 == i15) {
            throw new IllegalArgumentException("The last unit of input does not have enough bits");
        }
        if (i21 != -8 && !z5 && bVar == b.f6665a) {
            throw new IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
        }
        if (i20 != 0) {
            throw new IllegalArgumentException("The pad bits must be zeros");
        }
        if (z6) {
            while (i19 < length2) {
                if (d.f6678b[bytes[i19] & 255] != -1) {
                    break;
                }
                i19++;
            }
        }
        if (i19 >= length2) {
            if (i13 == i11) {
                return bArr;
            }
            throw new IllegalStateException("Check failed.");
        }
        int i30 = bytes[i19] & 255;
        StringBuilder sb3 = new StringBuilder("Symbol '");
        sb3.append((char) i30);
        sb3.append("'(");
        I.P(8);
        String num2 = Integer.toString(i30, 8);
        Intrinsics.c(num2, "toString(...)");
        sb3.append(num2);
        sb3.append(") at index ");
        throw new IllegalArgumentException(C.k(i19 - 1, " is prohibited after the pad character", sb3));
    }

    public static String b(c cVar, byte[] bArr) {
        int i10;
        int length = bArr.length;
        cVar.getClass();
        b bVar = cVar.f6675d;
        o.c(0, length, bArr.length);
        int c2 = cVar.c(length);
        byte[] bArr2 = new byte[c2];
        o.c(0, length, bArr.length);
        int c4 = cVar.c(length);
        if (c2 < 0) {
            throw new IndexOutOfBoundsException(f.f(c2, "destination offset: 0, destination size: "));
        }
        if (c4 < 0 || c4 > c2) {
            throw new IndexOutOfBoundsException(f.g(c2, "The destination array does not have enough capacity, destination offset: 0, destination size: ", c4, ", capacity needed: "));
        }
        byte[] bArr3 = cVar.f6672a ? d.f6679c : d.f6677a;
        int i11 = cVar.f6673b ? cVar.f6676e : Integer.MAX_VALUE;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i10 = i12 + 2;
            if (i10 >= length) {
                break;
            }
            int min = Math.min((length - i12) / 3, i11);
            for (int i14 = 0; i14 < min; i14++) {
                int i15 = bArr[i12] & 255;
                int i16 = i12 + 2;
                int i17 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i18 = (i17 << 8) | (i15 << 16) | (bArr[i16] & 255);
                bArr2[i13] = bArr3[i18 >>> 18];
                bArr2[i13 + 1] = bArr3[(i18 >>> 12) & 63];
                int i19 = i13 + 3;
                bArr2[i13 + 2] = bArr3[(i18 >>> 6) & 63];
                i13 += 4;
                bArr2[i19] = bArr3[i18 & 63];
            }
            if (min == i11 && i12 != length) {
                int i20 = i13 + 1;
                byte[] bArr4 = f6670g;
                bArr2[i13] = bArr4[0];
                i13 += 2;
                bArr2[i20] = bArr4[1];
            }
        }
        int i21 = length - i12;
        if (i21 == 1) {
            int i22 = i12 + 1;
            int i23 = (bArr[i12] & 255) << 4;
            bArr2[i13] = bArr3[i23 >>> 6];
            int i24 = i13 + 2;
            bArr2[i13 + 1] = bArr3[i23 & 63];
            if (bVar == b.f6665a || bVar == b.f6667c) {
                bArr2[i24] = 61;
                bArr2[i13 + 3] = 61;
            }
            i12 = i22;
        } else if (i21 == 2) {
            int i25 = ((bArr[i12 + 1] & 255) << 2) | ((bArr[i12] & 255) << 10);
            bArr2[i13] = bArr3[i25 >>> 12];
            int i26 = i13 + 2;
            bArr2[i13 + 1] = bArr3[(i25 >>> 6) & 63];
            int i27 = i13 + 3;
            bArr2[i26] = bArr3[i25 & 63];
            if (bVar == b.f6665a || bVar == b.f6667c) {
                bArr2[i27] = 61;
            }
            i12 = i10;
        }
        if (i12 == length) {
            return new String(bArr2, kotlin.text.a.f50921c);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int c(int i10) {
        int i11 = i10 / 3;
        int i12 = i10 % 3;
        int i13 = 4;
        int i14 = i11 * 4;
        if (i12 != 0) {
            b bVar = b.f6665a;
            b bVar2 = this.f6675d;
            if (bVar2 != bVar && bVar2 != b.f6667c) {
                i13 = i12 + 1;
            }
            i14 += i13;
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("Input is too big");
        }
        if (this.f6673b) {
            i14 = C.c(i14 - 1, this.f6674c, 2, i14);
        }
        if (i14 >= 0) {
            return i14;
        }
        throw new IllegalArgumentException("Input is too big");
    }
}
