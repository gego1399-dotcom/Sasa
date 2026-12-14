package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class O4 extends AbstractC2245n0 {
    private static final O4 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private int zze = 1;
    private InterfaceC2344x0 zzf = R0.f29943e;

    static {
        O4 o42 = new O4();
        zzg = o42;
        AbstractC2245n0.n(O4.class, o42);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zze", W3.f30053k, "zzf", G4.class});
        }
        if (i11 == 3) {
            return new O4();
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
        synchronized (O4.class) {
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
}
