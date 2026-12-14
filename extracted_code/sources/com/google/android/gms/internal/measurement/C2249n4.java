package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.n4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2249n4 extends AbstractC2245n0 {
    private static final C2249n4 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private String zze = "";
    private String zzf = "";

    static {
        C2249n4 c2249n4 = new C2249n4();
        zzg = c2249n4;
        AbstractC2245n0.n(C2249n4.class, c2249n4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2249n4();
        }
        if (i11 == 4) {
            return new V3(zzg);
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
        synchronized (C2249n4.class) {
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

    public final String t() {
        return this.zzf;
    }
}
