package com.google.android.recaptcha.internal;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public abstract class C6 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2534s f31571a = C2534s.a(new byte[0]);

    public static final C2534s a(int i10) {
        return C2534s.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i10).array());
    }

    public static final C2534s b(int i10) {
        return C2534s.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i10).array());
    }
}
