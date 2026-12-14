package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2259o4 extends AbstractC2245n0 {
    private static final C2259o4 zzj;
    private static volatile O0 zzk;
    private int zzb;
    private int zzh;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzi = "";

    static {
        C2259o4 c2259o4 = new C2259o4();
        zzj = c2259o4;
        AbstractC2245n0.n(C2259o4.class, c2259o4);
    }

    public static C2259o4 u() {
        return zzj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2259o4();
        }
        if (i11 == 4) {
            return new V3(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzk;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2259o4.class) {
            try {
                o02 = zzk;
                if (o02 == null) {
                    o02 = new C2235m0(zzj);
                    zzk = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final int s() {
        return this.zzh;
    }

    public final String t() {
        return this.zzi;
    }
}
