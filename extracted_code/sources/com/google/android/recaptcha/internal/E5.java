package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public abstract class E5 {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f31639a = "0123456789abcdef".toCharArray();

    public abstract int a();

    public abstract byte[] b();

    public abstract int c();

    public abstract long d();

    public byte[] e() {
        return b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E5)) {
            return false;
        }
        E5 e52 = (E5) obj;
        return a() == e52.a() && f(e52);
    }

    public abstract boolean f(E5 e52);

    public final int hashCode() {
        if (a() >= 32) {
            return c();
        }
        byte[] e10 = e();
        int i10 = e10[0] & 255;
        for (int i11 = 1; i11 < e10.length; i11++) {
            i10 |= (e10[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] e10 = e();
        int length = e10.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (byte b7 : e10) {
            char[] cArr = f31639a;
            sb2.append(cArr[(b7 >> 4) & 15]);
            sb2.append(cArr[b7 & 15]);
        }
        return sb2.toString();
    }
}
