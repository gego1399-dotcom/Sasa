package com.google.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class J0 extends M0 {
    public J0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.protobuf.M0
    public final void c(long j10, long j11, byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.M0
    public final boolean d(long j10, Object obj) {
        return N0.f33403h ? N0.h(j10, obj) != 0 : N0.i(j10, obj) != 0;
    }

    @Override // com.google.protobuf.M0
    public final byte e(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.M0
    public final byte f(long j10, Object obj) {
        return N0.f33403h ? N0.h(j10, obj) : N0.i(j10, obj);
    }

    @Override // com.google.protobuf.M0
    public final double g(long j10, Object obj) {
        return Double.longBitsToDouble(j(j10, obj));
    }

    @Override // com.google.protobuf.M0
    public final float h(long j10, Object obj) {
        return Float.intBitsToFloat(i(j10, obj));
    }

    @Override // com.google.protobuf.M0
    public final void m(Object obj, long j10, boolean z5) {
        if (N0.f33403h) {
            N0.l(obj, j10, z5 ? (byte) 1 : (byte) 0);
        } else {
            N0.m(obj, j10, z5 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.protobuf.M0
    public final void n(Object obj, long j10, byte b7) {
        if (N0.f33403h) {
            N0.l(obj, j10, b7);
        } else {
            N0.m(obj, j10, b7);
        }
    }

    @Override // com.google.protobuf.M0
    public final void o(Object obj, long j10, double d7) {
        r(obj, j10, Double.doubleToLongBits(d7));
    }

    @Override // com.google.protobuf.M0
    public final void p(Object obj, long j10, float f6) {
        q(j10, Float.floatToIntBits(f6), obj);
    }

    @Override // com.google.protobuf.M0
    public final boolean u() {
        return false;
    }
}
