package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2135c0 extends kotlin.jvm.internal.j {

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f30164b = AbstractC2156e1.f30194d;

    /* renamed from: a, reason: collision with root package name */
    public V2 f30165a;

    public static int n0(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int o0(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public abstract void A0(int i10, byte[] bArr);

    public abstract void B0(M m);

    public abstract void C0(byte b7);

    public abstract void D0(int i10);

    public abstract void E0(int i10);

    public abstract void F0(int i10);

    public abstract void G0(long j10);

    public abstract void H0(long j10);

    public abstract void I0(String str);

    public abstract int J0();

    public final void p0() {
        if (J0() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (J0() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    public abstract void q0(int i10, int i11);

    public abstract void r0(int i10, int i11);

    public abstract void s0(int i10, int i11);

    public abstract void t0(int i10, int i11);

    public abstract void u0(int i10, long j10);

    public abstract void v0(int i10, long j10);

    public abstract void w0(int i10, boolean z5);

    public abstract void x0(int i10, String str);

    public abstract void y0(int i10, V v10);

    public abstract void z0(V v10);
}
