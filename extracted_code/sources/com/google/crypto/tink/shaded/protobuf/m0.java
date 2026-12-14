package com.google.crypto.tink.shaded.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class m0 extends p0 {
    public m0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final boolean c(long j10, Object obj) {
        return q0.f32971g ? q0.h(j10, obj) != 0 : q0.i(j10, obj) != 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final byte d(long j10, Object obj) {
        return q0.f32971g ? q0.h(j10, obj) : q0.i(j10, obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final double e(long j10, Object obj) {
        return Double.longBitsToDouble(h(j10, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final float f(long j10, Object obj) {
        return Float.intBitsToFloat(g(j10, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void k(Object obj, long j10, boolean z5) {
        if (q0.f32971g) {
            q0.l(obj, j10, z5 ? (byte) 1 : (byte) 0);
        } else {
            q0.m(obj, j10, z5 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void l(Object obj, long j10, byte b7) {
        if (q0.f32971g) {
            q0.l(obj, j10, b7);
        } else {
            q0.m(obj, j10, b7);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void m(Object obj, long j10, double d7) {
        p(obj, j10, Double.doubleToLongBits(d7));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void n(Object obj, long j10, float f6) {
        o(j10, Float.floatToIntBits(f6), obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final boolean s() {
        return false;
    }
}
