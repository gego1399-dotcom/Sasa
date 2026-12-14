package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2151d6 extends AbstractC2245n0 {
    private static final C2151d6 zzf;
    private static volatile O0 zzg;
    private int zzb;
    private boolean zze;

    static {
        C2151d6 c2151d6 = new C2151d6();
        zzf = c2151d6;
        AbstractC2245n0.n(C2151d6.class, c2151d6);
    }

    public static C2151d6 t() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i11 == 3) {
            return new C2151d6();
        }
        if (i11 == 4) {
            return new V3(21);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzg;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2151d6.class) {
            try {
                o02 = zzg;
                if (o02 == null) {
                    o02 = new C2235m0(zzf);
                    zzg = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final boolean s() {
        return this.zze;
    }
}
