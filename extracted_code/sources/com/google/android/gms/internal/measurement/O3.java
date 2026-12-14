package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class O3 extends AbstractC2245n0 {
    private static final O3 zzi;
    private static volatile O0 zzj;
    private int zzb;
    private boolean zzf;
    private long zzh;
    private String zze = "";
    private String zzg = "";

    static {
        O3 o3 = new O3();
        zzi = o3;
        AbstractC2245n0.n(O3.class, o3);
    }

    public static N3 s() {
        return (N3) zzi.i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new O3();
        }
        if (i11 == 4) {
            return new N3(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzj;
        if (o03 != null) {
            return o03;
        }
        synchronized (O3.class) {
            try {
                o02 = zzj;
                if (o02 == null) {
                    o02 = new C2235m0(zzi);
                    zzj = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final /* synthetic */ void t(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void u() {
        this.zzb |= 2;
        this.zzf = true;
    }

    public final /* synthetic */ void v(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void w(long j10) {
        this.zzb |= 8;
        this.zzh = j10;
    }
}
