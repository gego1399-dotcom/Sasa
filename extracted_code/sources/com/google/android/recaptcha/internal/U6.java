package com.google.android.recaptcha.internal;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public abstract class U6 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f32085a = 0;

    static {
        Charset.forName(Constants.ENCODING);
    }

    public static final C2534s a(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt < '!' || charAt > '~') {
                StringBuilder sb2 = new StringBuilder(String.valueOf(charAt).length() + 33);
                sb2.append("Not a printable ASCII character: ");
                sb2.append(charAt);
                throw new T6(sb2.toString());
            }
            bArr[i10] = (byte) charAt;
        }
        return C2534s.a(bArr);
    }

    public static boolean b(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr2[i10] != bArr[i10]) {
                return false;
            }
        }
        return true;
    }
}
