package com.incognia.internal;

/* loaded from: classes4.dex */
public abstract class MJK {

    /* renamed from: b, reason: collision with root package name */
    public static final String f35900b = (String) wGk.je7.getValue();

    public static String b(int i10, String str) {
        int length = str.toCharArray().length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i11 += (r6[i12] - '0') * i10;
            i10--;
            if (i10 < 2) {
                i10 = 9;
            }
        }
        int i13 = i11 % 11;
        return i13 < 2 ? "0" : String.valueOf(11 - i13);
    }
}
