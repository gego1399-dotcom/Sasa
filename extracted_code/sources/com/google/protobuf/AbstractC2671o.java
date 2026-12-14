package com.google.protobuf;

import java.io.InputStream;

/* renamed from: com.google.protobuf.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2671o {

    /* renamed from: a, reason: collision with root package name */
    public int f33489a;

    /* renamed from: b, reason: collision with root package name */
    public C2673p f33490b;

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static C2665l f(byte[] bArr, int i10, int i11, boolean z5) {
        C2665l c2665l = new C2665l(bArr, i10, i11, z5);
        try {
            c2665l.i(i11);
            return c2665l;
        } catch (W e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static AbstractC2671o g(InputStream inputStream) {
        if (inputStream != null) {
            return new C2667m(inputStream);
        }
        byte[] bArr = V.f33407b;
        return f(bArr, 0, bArr.length, false);
    }

    public static int s(int i10, InputStream inputStream) {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int read = inputStream.read();
            if (read == -1) {
                throw W.g();
            }
            i11 |= (read & 127) << i12;
            if ((read & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int read2 = inputStream.read();
            if (read2 == -1) {
                throw W.g();
            }
            if ((read2 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw W.d();
    }

    public abstract int A();

    public abstract long B();

    public abstract boolean C(int i10);

    public abstract void a(int i10);

    public abstract int d();

    public abstract boolean e();

    public abstract void h(int i10);

    public abstract int i(int i10);

    public abstract boolean j();

    public abstract C2659i k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();
}
