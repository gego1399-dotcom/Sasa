package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class J4 extends AbstractC2245n0 {
    private static final J4 zzh;
    private static volatile O0 zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private C2308t4 zzg;

    static {
        J4 j42 = new J4();
        zzh = j42;
        AbstractC2245n0.n(J4.class, j42);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new J4();
        }
        if (i11 == 4) {
            return new V3(zzh);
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
        synchronized (J4.class) {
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
}
