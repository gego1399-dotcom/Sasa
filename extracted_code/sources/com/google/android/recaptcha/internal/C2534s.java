package com.google.android.recaptcha.internal;

import java.util.Arrays;

/* renamed from: com.google.android.recaptcha.internal.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2534s {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f32619a;

    public C2534s(int i10, byte[] bArr) {
        byte[] bArr2 = new byte[i10];
        this.f32619a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i10);
    }

    public static C2534s a(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("data must be non-null");
        }
        int length = bArr.length;
        int length2 = bArr.length;
        if (length > length2) {
            length = length2;
        }
        return new C2534s(length, bArr);
    }

    public final byte[] b() {
        byte[] bArr = this.f32619a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2534s) {
            return Arrays.equals(((C2534s) obj).f32619a, this.f32619a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f32619a);
    }

    public final String toString() {
        byte[] bArr = this.f32619a;
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (byte b7 : bArr) {
            sb2.append("0123456789abcdef".charAt((b7 & 255) >> 4));
            sb2.append("0123456789abcdef".charAt(b7 & 15));
        }
        String sb3 = sb2.toString();
        return Rh.C.u(new StringBuilder(sb3.length() + 7), "Bytes(", sb3, ")");
    }
}
