package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2219k4 extends AbstractC2245n0 {
    private static final C2219k4 zze;
    private static volatile O0 zzf;
    private InterfaceC2344x0 zzb = R0.f29943e;

    static {
        C2219k4 c2219k4 = new C2219k4();
        zze = c2219k4;
        AbstractC2245n0.n(C2219k4.class, c2219k4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new C2219k4();
        }
        if (i11 == 4) {
            return new V3(zze);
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
        synchronized (C2219k4.class) {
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
}
