package com.shakebugs.shake.internal;

/* loaded from: classes4.dex */
public abstract class e9 {
    public static boolean a(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NullPointerException | NumberFormatException unused) {
            return false;
        }
    }
}
