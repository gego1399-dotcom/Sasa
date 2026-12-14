package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.c4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2139c4 extends AbstractC2245n0 {
    private static final C2139c4 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        C2139c4 c2139c4 = new C2139c4();
        zzg = c2139c4;
        AbstractC2245n0.n(C2139c4.class, c2139c4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            W3 w32 = W3.f30047e;
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", w32, "zzf", w32});
        }
        if (i11 == 3) {
            return new C2139c4();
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
        synchronized (C2139c4.class) {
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

    public final int s() {
        int X10 = Hf.c.X(this.zze);
        if (X10 == 0) {
            return 1;
        }
        return X10;
    }

    public final int t() {
        int X10 = Hf.c.X(this.zzf);
        if (X10 == 0) {
            return 1;
        }
        return X10;
    }
}
