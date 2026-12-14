package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2261o6 extends AbstractC2245n0 {
    private static final C2261o6 zze;
    private static volatile O0 zzf;
    private G0 zzb = G0.f29670b;

    static {
        C2261o6 c2261o6 = new C2261o6();
        zze = c2261o6;
        AbstractC2245n0.n(C2261o6.class, c2261o6);
    }

    public static C2261o6 t() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zze, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"zzb", AbstractC2241m6.f30319a});
        }
        if (i11 == 3) {
            return new C2261o6();
        }
        if (i11 == 4) {
            return new C2251n6(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzf;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2261o6.class) {
            try {
                o02 = zzf;
                if (o02 == null) {
                    o02 = new C2235m0(zze);
                    zzf = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final C2231l6 s(String str, C2231l6 c2231l6) {
        str.getClass();
        C2231l6 c2231l62 = (C2231l6) this.zzb.get(str);
        return c2231l62 != null ? c2231l62 : c2231l6;
    }

    public final G0 u() {
        G0 g02 = this.zzb;
        if (!g02.f29671a) {
            this.zzb = g02.c();
        }
        return this.zzb;
    }
}
