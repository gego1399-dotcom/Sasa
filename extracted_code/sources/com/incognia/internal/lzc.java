package com.incognia.internal;

/* loaded from: classes4.dex */
public abstract class lzc {
    public static String b(Throwable th2) {
        try {
            Throwable cause = th2.getCause();
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; cause != null && i10 < 5; i10++) {
                sb2.append(cause.getClass().getName());
                sb2.append(": ");
                sb2.append(cause.getMessage());
                sb2.append("\n");
                cause = cause.getCause();
            }
            return sb2.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
