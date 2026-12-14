package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public final class H0 extends I0 {
    @Override // com.google.android.gms.internal.auth.I0
    public final double a(long j10, Object obj) {
        return Double.longBitsToDouble(this.f29357a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final float b(long j10, Object obj) {
        return Float.intBitsToFloat(this.f29357a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final void c(Object obj, long j10, boolean z5) {
        if (J0.f29364f) {
            J0.f(obj, j10, z5);
        } else {
            J0.g(obj, j10, z5);
        }
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final void d(Object obj, long j10, double d7) {
        this.f29357a.putLong(obj, j10, Double.doubleToLongBits(d7));
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final void e(Object obj, long j10, float f6) {
        this.f29357a.putInt(obj, j10, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final boolean f(long j10, Object obj) {
        return J0.f29364f ? J0.k(j10, obj) : J0.l(j10, obj);
    }
}
