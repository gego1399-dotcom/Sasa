package com.fingerprintjs.android.fpjs_pro_internal;

/* loaded from: classes3.dex */
public final class cv {
    public int component5;
    public int setPivotYN16904;
    public int vD14832N6715;

    public static void a(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }
}
