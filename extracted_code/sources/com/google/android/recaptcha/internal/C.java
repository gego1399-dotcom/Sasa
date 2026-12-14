package com.google.android.recaptcha.internal;

import Ak.C0111h;
import R1.AbstractC0752d0;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class C extends B {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f31556c;

    public C(byte[] bArr) {
        bArr.getClass();
        this.f31556c = bArr;
    }

    @Override // com.google.android.recaptcha.internal.E
    public final String A() {
        return new String(this.f31556c, StandardCharsets.UTF_8);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final boolean B(E e10) {
        boolean z5 = e10 instanceof C;
        byte[] bArr = this.f31556c;
        return z5 ? Arrays.equals(bArr, ((C) e10).f31556c) : e10 instanceof A ? M(e10, 0, bArr.length) : e10.B(this);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final int E(int i10, int i11, int i12) {
        return AbstractC2374a0.b(this.f31556c, i10, i11, i12);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final AbstractC0752d0 F() {
        byte[] bArr = this.f31556c;
        return AbstractC0752d0.m(0, bArr.length, bArr);
    }

    @Override // com.google.android.recaptcha.internal.B
    public final boolean M(E e10, int i10, int i11) {
        int s6 = e10.s();
        byte[] bArr = this.f31556c;
        if (i11 > s6) {
            int length = String.valueOf(i11).length();
            int length2 = bArr.length;
            StringBuilder sb2 = new StringBuilder(length + 18 + String.valueOf(length2).length());
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i12 = i10 + i11;
        if (i12 > e10.s()) {
            int s10 = e10.s();
            int length3 = String.valueOf(i10).length();
            StringBuilder sb3 = new StringBuilder(length3 + 24 + String.valueOf(i11).length() + 2 + String.valueOf(s10).length());
            A.B.x(sb3, "Ran off end of other: ", i10, ", ", i11);
            throw new IllegalArgumentException(A.B.j(s10, ", ", sb3));
        }
        if (e10 instanceof C) {
            return E.n(0, i10, i11, bArr, ((C) e10).f31556c);
        }
        if (!(e10 instanceof A)) {
            return e10.w(i10, i12).equals(w(0, i11));
        }
        A a2 = (A) e10;
        return E.n(0, a2.f31511d + i10, i11, bArr, a2.f31510c);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final byte r(int i10) {
        return this.f31556c[i10];
    }

    @Override // com.google.android.recaptcha.internal.E
    public final int s() {
        return this.f31556c.length;
    }

    @Override // com.google.android.recaptcha.internal.E
    public final E t(int i10, int i11) {
        byte[] bArr = this.f31556c;
        int f6 = E.f(i10, i11, bArr.length);
        return f6 == 0 ? E.f31594b : new A(i10, f6, bArr);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final E w(int i10, int i11) {
        byte[] bArr = this.f31556c;
        int f6 = E.f(i10, i11, bArr.length);
        return f6 == 0 ? E.f31594b : new A(i10, f6, bArr);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final void x(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f31556c, i10, bArr, i11, i12);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final ByteBuffer y() {
        return ByteBuffer.wrap(this.f31556c).asReadOnlyBuffer();
    }

    @Override // com.google.android.recaptcha.internal.E
    public final void z(C0111h c0111h) {
        byte[] bArr = this.f31556c;
        c0111h.b0(0, bArr.length, bArr);
    }
}
