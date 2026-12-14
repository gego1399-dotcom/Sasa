package com.google.android.recaptcha.internal;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class D5 extends E5 implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public final long f31592b;

    public D5(long j10) {
        this.f31592b = j10;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final int a() {
        return 64;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final byte[] b() {
        return new byte[]{(byte) this.f31592b, (byte) (r0 >> 8), (byte) (r0 >> 16), (byte) (r0 >> 24), (byte) (r0 >> 32), (byte) (r0 >> 40), (byte) (r0 >> 48), (byte) (r0 >> 56)};
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final int c() {
        return (int) this.f31592b;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final long d() {
        return this.f31592b;
    }

    @Override // com.google.android.recaptcha.internal.E5
    public final boolean f(E5 e52) {
        return this.f31592b == e52.d();
    }
}
