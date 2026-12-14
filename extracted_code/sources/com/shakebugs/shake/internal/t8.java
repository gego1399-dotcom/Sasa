package com.shakebugs.shake.internal;

import java.util.Arrays;

/* loaded from: classes4.dex */
public abstract class t8 {
    public static String a(String str) {
        return str == null ? "" : str;
    }

    public static boolean b(String str) {
        if (str == null) {
            return true;
        }
        return str.isEmpty();
    }

    public static String a(String str, int i10) {
        byte[] bytes = str.getBytes();
        return bytes.length <= i10 ? str : new String(Arrays.copyOfRange(bytes, 0, i10));
    }
}
