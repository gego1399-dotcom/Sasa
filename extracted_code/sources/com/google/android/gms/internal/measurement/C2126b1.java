package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.measurement.b1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2126b1 extends AbstractC2146d1 {
    public C2126b1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void a(Object obj, long j10, byte b7) {
        if (AbstractC2156e1.f30196f) {
            AbstractC2156e1.b(obj, j10, b7);
        } else {
            AbstractC2156e1.c(obj, j10, b7);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final boolean b(long j10, Object obj) {
        return AbstractC2156e1.f30196f ? AbstractC2156e1.n(j10, obj) : AbstractC2156e1.o(j10, obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void e(Object obj, long j10, boolean z5) {
        if (AbstractC2156e1.f30196f) {
            AbstractC2156e1.b(obj, j10, z5 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC2156e1.c(obj, j10, z5 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final float f(long j10, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.f30181a).getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void h(Object obj, long j10, float f6) {
        ((Unsafe) this.f30181a).putInt(obj, j10, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final double i(long j10, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.f30181a).getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void j(Object obj, long j10, double d7) {
        ((Unsafe) this.f30181a).putLong(obj, j10, Double.doubleToLongBits(d7));
    }
}
