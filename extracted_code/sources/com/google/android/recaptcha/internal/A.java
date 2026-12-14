package com.google.android.recaptcha.internal;

import Ak.C0111h;
import R1.AbstractC0752d0;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes3.dex */
public final class A extends B {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f31510c;

    /* renamed from: d, reason: collision with root package name */
    public final int f31511d;

    /* renamed from: e, reason: collision with root package name */
    public final int f31512e;

    public A(int i10, int i11, byte[] bArr) {
        E.f(i10, i10 + i11, bArr.length);
        this.f31510c = bArr;
        this.f31511d = i10;
        this.f31512e = i11;
    }

    @Override // com.google.android.recaptcha.internal.E
    public final String A() {
        Charset charset = StandardCharsets.UTF_8;
        return new String(this.f31510c, this.f31511d, this.f31512e, charset);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final boolean B(E e10) {
        return ((e10 instanceof C) || (e10 instanceof A)) ? M(e10, 0, this.f31512e) : e10.B(this);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final int E(int i10, int i11, int i12) {
        return AbstractC2374a0.b(this.f31510c, i10, this.f31511d + i11, i12);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final AbstractC0752d0 F() {
        return AbstractC0752d0.m(this.f31511d, this.f31512e, this.f31510c);
    }

    @Override // com.google.android.recaptcha.internal.B
    public final boolean M(E e10, int i10, int i11) {
        if (i11 > e10.s()) {
            int length = String.valueOf(i11).length();
            int i12 = this.f31512e;
            StringBuilder sb2 = new StringBuilder(length + 18 + String.valueOf(i12).length());
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(i12);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i13 = i10 + i11;
        if (i13 > e10.s()) {
            int s6 = e10.s();
            int length2 = String.valueOf(i10).length();
            StringBuilder sb3 = new StringBuilder(length2 + 24 + String.valueOf(i11).length() + 2 + String.valueOf(s6).length());
            A.B.x(sb3, "Ran off end of other: ", i10, ", ", i11);
            throw new IllegalArgumentException(A.B.j(s6, ", ", sb3));
        }
        boolean z5 = e10 instanceof C;
        byte[] bArr = this.f31510c;
        int i14 = this.f31511d;
        if (z5) {
            return E.n(i14, i10, i11, bArr, ((C) e10).f31556c);
        }
        if (!(e10 instanceof A)) {
            return e10.w(i10, i13).equals(w(i14, i11 + i14));
        }
        A a2 = (A) e10;
        return E.n(i14, a2.f31511d + i10, i11, bArr, a2.f31510c);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final byte r(int i10) {
        return this.f31510c[this.f31511d + i10];
    }

    @Override // com.google.android.recaptcha.internal.E
    public final int s() {
        return this.f31512e;
    }

    @Override // com.google.android.recaptcha.internal.E
    public final E t(int i10, int i11) {
        int f6 = E.f(i10, i11, this.f31512e);
        return f6 == 0 ? E.f31594b : new A(this.f31511d + i10, f6, this.f31510c);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final E w(int i10, int i11) {
        int f6 = E.f(i10, i11, this.f31512e);
        return f6 == 0 ? E.f31594b : new A(this.f31511d + i10, f6, this.f31510c);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final void x(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f31510c, this.f31511d + i10, bArr, i11, i12);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final ByteBuffer y() {
        return ByteBuffer.wrap(this.f31510c, this.f31511d, this.f31512e).asReadOnlyBuffer();
    }

    @Override // com.google.android.recaptcha.internal.E
    public final void z(C0111h c0111h) {
        c0111h.b0(this.f31511d, this.f31512e, this.f31510c);
    }
}
