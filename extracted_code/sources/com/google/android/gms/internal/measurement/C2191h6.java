package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.h6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2191h6 extends AbstractC2245n0 {
    private static final C2191h6 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private String zze = "";
    private long zzf;

    static {
        C2191h6 c2191h6 = new C2191h6();
        zzg = c2191h6;
        AbstractC2245n0.n(C2191h6.class, c2191h6);
    }

    public static C2191h6 u() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2191h6();
        }
        if (i11 == 4) {
            return new V3(23);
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
        synchronized (C2191h6.class) {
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

    public final String s() {
        return this.zze;
    }

    public final long t() {
        return this.zzf;
    }
}
