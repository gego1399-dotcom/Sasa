package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class M5 extends AbstractC2245n0 {
    private static final M5 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        M5 m52 = new M5();
        zzg = m52;
        AbstractC2245n0.n(M5.class, m52);
    }

    public static L5 s() {
        return (L5) zzg.i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new M5();
        }
        if (i11 == 4) {
            return new L5(zzg);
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
        synchronized (M5.class) {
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

    public final /* synthetic */ void t(int i10) {
        this.zze = i10 - 2;
        this.zzb |= 1;
    }

    public final /* synthetic */ void u(int i10) {
        if (i10 == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        this.zzf = i10 - 2;
        this.zzb |= 2;
    }
}
