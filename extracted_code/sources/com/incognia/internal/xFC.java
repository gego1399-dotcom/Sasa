package com.incognia.internal;

import kotlin.UByte;
import kotlin.text.a;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class xFC {
    public static final Number W(byte[] bArr) {
        long j10 = 0;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            j10 += (UByte.m77constructorimpl(bArr[i10]) & 255) << (i10 * 7);
        }
        return (-128 > j10 || j10 > 127) ? (-32768 > j10 || j10 > 32767) ? (-2147483648L > j10 || j10 > 2147483647L) ? Long.valueOf(j10) : Integer.valueOf((int) j10) : Short.valueOf((short) j10) : Byte.valueOf((byte) j10);
    }

    public static final byte[] b(byte[] bArr, byte[] bArr2) {
        int min = Math.min(bArr.length, bArr2.length);
        byte[] bArr3 = new byte[min];
        for (int i10 = 0; i10 < min; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }

    public static final JSONObject b(byte[] bArr) {
        return new JSONObject(new String(bArr, a.f50919a));
    }
}
