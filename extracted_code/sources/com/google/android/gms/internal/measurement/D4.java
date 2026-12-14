package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class D4 extends AbstractC2245n0 {
    private static final D4 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private int zze;
    private long zzf;

    static {
        D4 d42 = new D4();
        zzg = d42;
        AbstractC2245n0.n(D4.class, d42);
    }

    public static C4 w() {
        return (C4) zzg.i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new D4();
        }
        if (i11 == 4) {
            return new C4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzh;
        if (o03 != null) {
            return o03;
        }
        synchronized (D4.class) {
            try {
                o02 = zzh;
                if (o02 == null) {
                    o02 = new C2235m0(zzg);
                    zzh = o02;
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

    public final int t() {
        return this.zze;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final long v() {
        return this.zzf;
    }

    public final /* synthetic */ void x(int i10) {
        this.zzb |= 1;
        this.zze = i10;
    }

    public final /* synthetic */ void y(long j10) {
        this.zzb |= 2;
        this.zzf = j10;
    }
}
