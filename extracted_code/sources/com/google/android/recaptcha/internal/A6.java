package com.google.android.recaptcha.internal;

import android.util.Base64;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public abstract class A6 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f31541a;

    static {
        int i10 = (((((~1722060049) & 1087578896) | 70644109) + ((1722060049 & 1625428690) | 673239279)) - 1747544103) ^ (860516127 % 777720504);
        int i11 = (((((~114723506) & 52765200) | 1504827370) + ((114723506 & 100966712) | 1017237868)) - (-1748371200)) ^ (1737518944 % 282828202);
        int i12 = (((((~231602422) & 1981743248) | 619185297) + ((231602422 & 1394017288) | 694738366)) - 848430431) ^ (555996658 % 324763920);
        int i13 = (((((~349517445) & 1770783989) | 1585637523) + ((349517445 & 828130404) | 441534467)) - 1774508072) ^ (1876855542 % 1069755936);
        int i14 = (((((~1516266761) & 1782097396) | 344332582) + ((1516266761 & (-84368174)) | (-1782381821))) - 1275643770) ^ (1941690360 % 410409117);
        int[] iArr = new int[i13];
        iArr[0] = i12;
        iArr[1] = i11;
        iArr[i10] = i14;
        iArr[(((((~941804289) & 1357939303) | 957737644) + ((941804289 & 1122967875) | 857694484)) - (-1789630799)) ^ (1983228458 % 1584710873)] = (((((~19485054) & 2051640702) | 149180849) + ((19485054 & 1913244879) | 25584561)) - 774730301) ^ (521035021 % 40610537);
        f31541a = iArr;
    }

    public static String a(String str) {
        int i10;
        int i11 = 0;
        byte[] decode = Base64.decode(str, 0);
        byte[] bArr = new byte[8];
        int i12 = 0;
        while (i12 < decode.length) {
            int i13 = i12 % 8;
            if (i13 == 0) {
                int i14 = i12 >>> 3;
                int i15 = 766531234;
                int i16 = i11;
                int i17 = i16;
                int i18 = i17;
                int i19 = i18;
                int i20 = i19;
                int i21 = i20;
                int i22 = i21;
                int i23 = i22;
                int i24 = i23;
                int i25 = i24;
                int i26 = i25;
                int i27 = i26;
                int i28 = i27;
                i10 = i28;
                int i29 = i10;
                int i30 = i29;
                int i31 = i30;
                while (i15 != 404765852) {
                    if (i15 == 444298960) {
                        int i32 = (-39533108) + i15;
                        i15 += 346719694;
                        if (i11 >= i16) {
                            i15 = i32;
                        }
                    } else if (i15 != 791018654) {
                        i15 -= 322232274;
                        i23 = 3;
                        i26 = 5;
                        i18 = 255;
                        i21 = 2;
                        i31 = 11;
                        i30 = 1340169305;
                        i24 = 4;
                        i16 = 64;
                        i17 = -236335227;
                        i22 = 16;
                        i27 = 6;
                        i28 = 7;
                        i25 = i14;
                        i11 = i10;
                        i29 = i11;
                        i19 = 24;
                        i20 = 8;
                    } else {
                        int i33 = i25 >>> i26;
                        int[] iArr = f31541a;
                        i17 += ((i25 << i24) ^ (i33 + i25)) ^ (i29 + iArr[i29 & i23]);
                        i29 += i30;
                        i25 += ((i17 << i24) ^ (i33 + i17)) ^ (i29 + iArr[(i29 >> i31) & i23]);
                        i11++;
                        i15 -= 346719694;
                    }
                }
                bArr[i10] = (byte) (((i17 & i18) << i19) >> i19);
                bArr[1] = (byte) ((((i17 >> i20) & i18) << i19) >> i19);
                bArr[i21] = (byte) ((((i17 >> i22) & i18) << i19) >> i19);
                bArr[i23] = (byte) (i17 >> i19);
                bArr[i24] = (byte) (((i25 & i18) << i19) >> i19);
                bArr[i26] = (byte) ((((i25 >> i20) & i18) << i19) >> i19);
                bArr[i27] = (byte) ((((i25 >> i22) & i18) << i19) >> i19);
                bArr[i28] = (byte) (i25 >> i19);
                i13 = i10;
            } else {
                i10 = i11;
            }
            decode[i12] = (byte) (((decode[i12] ^ bArr[i13]) << 24) >> 24);
            i12++;
            i11 = i10;
        }
        return new String(decode, Charset.defaultCharset());
    }
}
