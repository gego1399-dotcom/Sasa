package com.google.android.gms.internal.measurement;

import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    public int f30081a;

    /* renamed from: b, reason: collision with root package name */
    public int f30082b;

    /* renamed from: c, reason: collision with root package name */
    public Object f30083c;

    public static int a(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long b(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static Y j(int i10, InputStream inputStream) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("bufferSize must be > 0");
        }
        if (inputStream != null) {
            return new X(i10, inputStream);
        }
        W w6 = new W(AbstractC2324v0.f30464a);
        try {
            w6.c(0);
            return w6;
        } catch (C2364z0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int l(int i10) {
        return (i10 >>> 1) ^ (-(i10 & 1));
    }

    public static long m(long j10) {
        return (j10 >>> 1) ^ (-(1 & j10));
    }

    public abstract U A();

    public abstract byte[] B();

    public abstract int C();

    public abstract int D();

    public abstract int E();

    public abstract long F();

    public abstract int G();

    public abstract long H();

    public abstract int I();

    public abstract long J();

    public abstract int c(int i10);

    public abstract void d(int i10);

    public abstract int e();

    public abstract boolean f();

    public abstract int g();

    public abstract int h(int i10, int i11, byte[] bArr);

    public abstract void i(int i10);

    public void k() {
        int n;
        do {
            n = n();
            if (n == 0) {
                return;
            }
            int i10 = this.f30081a;
            int i11 = this.f30082b;
            if (i10 + i11 >= 100) {
                throw new C2364z0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f30082b = i11 + 1;
            this.f30082b--;
        } while (p(n));
    }

    public abstract int n();

    public abstract void o(int i10);

    public abstract boolean p(int i10);

    public abstract double q();

    public abstract float r();

    public abstract long s();

    public abstract long t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract boolean x();

    public abstract String y();

    public abstract String z();
}
