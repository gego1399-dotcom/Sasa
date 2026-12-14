package com.google.android.recaptcha.internal;

import R1.AbstractC0752d0;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.recaptcha.internal.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2374a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f32155a;

    /* renamed from: b, reason: collision with root package name */
    public static final ByteBuffer f32156b;

    static {
        byte[] bArr = new byte[0];
        f32155a = bArr;
        f32156b = ByteBuffer.wrap(bArr);
        AbstractC0752d0.m(0, 0, bArr);
    }

    public static void a() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static int b(byte[] bArr, int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
