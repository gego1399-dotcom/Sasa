package com.oppwa.mobile.connect.core.nfc;

import A.B;
import com.oppwa.mobile.connect.core.nfc.model.EmvTag;
import com.oppwa.mobile.connect.core.nfc.model.apdu.ResponseApdu;
import java.security.SecureRandom;
import java.util.Locale;

/* loaded from: classes4.dex */
class a {
    public static boolean a(byte b7) {
        return (b7 & 31) == 31;
    }

    public static String b(byte b7) {
        return String.format(Locale.US, "%02X", Byte.valueOf(b7));
    }

    public static boolean a(int i10, EmvTag emvTag) {
        return i10 > 0 && i10 >= emvTag.getMinLength() && i10 <= emvTag.getMaxLength();
    }

    public static String a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b7 : bArr) {
            sb2.append(b(b7));
        }
        return sb2.toString();
    }

    public static byte[] a(String str) {
        int length = str.length();
        if (length == 0 || length % 2 != 0) {
            return null;
        }
        byte[] bArr = new byte[length / 2];
        for (int i10 = 0; i10 < length; i10 += 2) {
            bArr[i10 / 2] = (byte) ((a(str.charAt(i10)) << 4) + a(str.charAt(i10 + 1)));
        }
        return bArr;
    }

    private static int a(char c2) {
        return Character.digit(c2, 16);
    }

    public static byte[] a(int i10) {
        byte[] bArr = new byte[i10];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static String a(ResponseApdu responseApdu) {
        return B.o("[", b(responseApdu.getSw1()), "_", b(responseApdu.getSw2()), "]");
    }
}
