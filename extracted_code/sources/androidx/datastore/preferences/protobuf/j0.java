package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class j0 extends m0 {
    public j0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final boolean c(long j10, Object obj) {
        return n0.f21313g ? n0.b(j10, obj) : n0.c(j10, obj);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final double d(long j10, Object obj) {
        return Double.longBitsToDouble(g(j10, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final float e(long j10, Object obj) {
        return Float.intBitsToFloat(f(j10, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void j(Object obj, long j10, boolean z5) {
        if (n0.f21313g) {
            n0.k(obj, j10, z5 ? (byte) 1 : (byte) 0);
        } else {
            n0.l(obj, j10, z5 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void k(Object obj, long j10, byte b7) {
        if (n0.f21313g) {
            n0.k(obj, j10, b7);
        } else {
            n0.l(obj, j10, b7);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void l(Object obj, long j10, double d7) {
        o(obj, j10, Double.doubleToLongBits(d7));
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void m(Object obj, long j10, float f6) {
        n(j10, Float.floatToIntBits(f6), obj);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final boolean r() {
        return false;
    }
}
