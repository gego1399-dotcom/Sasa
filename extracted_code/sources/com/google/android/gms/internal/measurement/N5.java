package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class N5 extends AbstractC2245n0 {
    private static final N5 zzh;
    private static volatile O0 zzi;
    private int zzb;
    private M5 zzf;
    private String zze = "";
    private String zzg = "";

    static {
        N5 n52 = new N5();
        zzh = n52;
        AbstractC2245n0.n(N5.class, n52);
    }

    public static K5 t() {
        return (K5) zzh.i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new N5();
        }
        if (i11 == 4) {
            return new K5(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzi;
        if (o03 != null) {
            return o03;
        }
        synchronized (N5.class) {
            try {
                o02 = zzi;
                if (o02 == null) {
                    o02 = new C2235m0(zzh);
                    zzi = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final String s() {
        return this.zze;
    }

    public final /* synthetic */ void u(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void v(M5 m52) {
        this.zzf = m52;
        this.zzb |= 2;
    }

    public final /* synthetic */ void w(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }
}
