package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class X4 extends AbstractC2245n0 {
    private static final X4 zzk;
    private static volatile O0 zzl;
    private int zzb;
    private long zze;
    private String zzf = "";
    private String zzg = "";
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        X4 x42 = new X4();
        zzk = x42;
        AbstractC2245n0.n(X4.class, x42);
    }

    public static W4 D() {
        return (W4) zzk.i();
    }

    public final float A() {
        return this.zzi;
    }

    public final boolean B() {
        return (this.zzb & 32) != 0;
    }

    public final double C() {
        return this.zzj;
    }

    public final /* synthetic */ void E(long j10) {
        this.zzb |= 1;
        this.zze = j10;
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void H() {
        this.zzb &= -5;
        this.zzg = zzk.zzg;
    }

    public final /* synthetic */ void I(long j10) {
        this.zzb |= 8;
        this.zzh = j10;
    }

    public final /* synthetic */ void J() {
        this.zzb &= -9;
        this.zzh = 0L;
    }

    public final /* synthetic */ void K(double d7) {
        this.zzb |= 32;
        this.zzj = d7;
    }

    public final /* synthetic */ void L() {
        this.zzb &= -33;
        this.zzj = 0.0d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new X4();
        }
        if (i11 == 4) {
            return new W4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzl;
        if (o03 != null) {
            return o03;
        }
        synchronized (X4.class) {
            try {
                o02 = zzl;
                if (o02 == null) {
                    o02 = new C2235m0(zzk);
                    zzl = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final long t() {
        return this.zze;
    }

    public final String u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 4) != 0;
    }

    public final String w() {
        return this.zzg;
    }

    public final boolean x() {
        return (this.zzb & 8) != 0;
    }

    public final long y() {
        return this.zzh;
    }

    public final boolean z() {
        return (this.zzb & 16) != 0;
    }
}
