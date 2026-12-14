package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class G0 extends H0 {
    @Override // com.google.android.recaptcha.internal.H0
    public final boolean a(long j10, Object obj) {
        return I0.f31777e ? I0.j(j10, obj) : I0.k(j10, obj);
    }

    @Override // com.google.android.recaptcha.internal.H0
    public final void b(Object obj, long j10, boolean z5) {
        if (I0.f31777e) {
            I0.l(obj, j10, z5);
        } else {
            I0.m(obj, j10, z5);
        }
    }

    @Override // com.google.android.recaptcha.internal.H0
    public final float c(long j10, Object obj) {
        return Float.intBitsToFloat(this.f31749a.getInt(obj, j10));
    }

    @Override // com.google.android.recaptcha.internal.H0
    public final void d(Object obj, long j10, float f6) {
        this.f31749a.putInt(obj, j10, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.recaptcha.internal.H0
    public final double e(long j10, Object obj) {
        return Double.longBitsToDouble(this.f31749a.getLong(obj, j10));
    }

    @Override // com.google.android.recaptcha.internal.H0
    public final void f(Object obj, long j10, double d7) {
        this.f31749a.putLong(obj, j10, Double.doubleToLongBits(d7));
    }
}
