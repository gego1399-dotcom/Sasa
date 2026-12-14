package com.google.android.recaptcha.internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.nio.charset.Charset;
import java.util.Arrays;

/* renamed from: com.google.android.recaptcha.internal.k7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2471k7 {

    /* renamed from: b, reason: collision with root package name */
    public static final C2471k7 f32479b = new C2471k7(new byte[0]);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f32480a;

    public C2471k7(byte[] bArr) {
        this.f32480a = bArr;
    }

    public static C2471k7 e(byte[] bArr) {
        byte[] bArr2;
        int length = bArr.length;
        if (length == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, 0, bArr3, 0, length);
            bArr2 = bArr3;
        }
        return new C2471k7(bArr2);
    }

    public static int f(byte b7) {
        int[] iArr = {358984857, 11257410, 369424407, 615188036, 873771167, 1734030349, 488663950, 1985433483, 395279207};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        return b7 & ((iArr[7] % 395279207) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
    }

    public final byte[] a() {
        byte[] bArr = this.f32480a;
        int length = bArr.length;
        if (length == 0) {
            return new byte[0];
        }
        if (length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final byte b(int i10) {
        int i11 = ((((~1635905385) & 436500160) | 1627617040) + ((1635905385 & 1527677400) | 1092341018)) - (-1251599269);
        int i12 = 1253207672 % 570073850;
        int i13 = ((((~1280321648) & 1509448256) | 1074834751) + ((1280321648 & 434689637) | 67544103)) - 1396684710;
        int i14 = 1309383303 % 1129033333;
        byte[] bArr = this.f32480a;
        int length = bArr.length;
        if (((length - (i10 + 1)) | i10) >= 0) {
            return bArr[i10];
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + (i11 ^ i12));
            sb2.append(A6.a("Akelqh1fajntGgo="));
            sb2.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(length).length() + String.valueOf(i10).length() + (i13 ^ i14));
        sb3.append(A6.a("Akelqh1faDmxRUSK1T9GeQ=="));
        sb3.append(i10);
        sb3.append(A6.a("Zwk="));
        sb3.append(length);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    public final String c() {
        Charset forName = Charset.forName(A6.a("Hn2H4l0="));
        byte[] bArr = this.f32480a;
        return new String(bArr, 0, bArr.length, forName);
    }

    public final C2471k7 d(C2471k7 c2471k7) {
        byte[] bArr = c2471k7.f32480a;
        int length = bArr.length;
        byte[] bArr2 = this.f32480a;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2 + length];
        System.arraycopy(bArr2, 0, bArr3, 0, length2);
        System.arraycopy(bArr, 0, bArr3, length2, length);
        return e(bArr3);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2471k7) {
            return Arrays.equals(this.f32480a, ((C2471k7) obj).f32480a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(Arrays.hashCode(this.f32480a));
    }

    public final String toString() {
        int[] iArr = {95266356, 568641516, 183483904, 553669100, 504469011, 966284502, 91904737, 2026478004, 1659239833};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        String arrays = Arrays.toString(this.f32480a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(arrays).length() + ((i17 % 1659239833) ^ u));
        sb2.append(A6.a("CVC1qiQNJHikW0iU1TIPZA=="));
        sb2.append(arrays);
        sb2.append(A6.a("Ng=="));
        return sb2.toString();
    }
}
