package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class Z3 extends AbstractC2245n0 {
    private static final Z3 zzk;
    private static volatile O0 zzl;
    private int zzb;
    private int zze;
    private String zzf = "";
    private U3 zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        Z3 z32 = new Z3();
        zzk = z32;
        AbstractC2245n0.n(Z3.class, z32);
    }

    public static Y3 A() {
        return (Y3) zzk.i();
    }

    public final /* synthetic */ void B(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new Z3();
        }
        if (i11 == 4) {
            return new Y3(zzk);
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
        synchronized (Z3.class) {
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

    public final int t() {
        return this.zze;
    }

    public final String u() {
        return this.zzf;
    }

    public final U3 v() {
        U3 u32 = this.zzg;
        return u32 == null ? U3.A() : u32;
    }

    public final boolean w() {
        return this.zzh;
    }

    public final boolean x() {
        return this.zzi;
    }

    public final boolean y() {
        return (this.zzb & 32) != 0;
    }

    public final boolean z() {
        return this.zzj;
    }
}
