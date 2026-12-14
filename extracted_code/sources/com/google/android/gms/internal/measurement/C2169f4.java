package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2169f4 extends AbstractC2245n0 {
    private static final C2169f4 zzh;
    private static volatile O0 zzi;
    private int zzb;
    private String zze = "";
    private InterfaceC2344x0 zzf = R0.f29943e;
    private boolean zzg;

    static {
        C2169f4 c2169f4 = new C2169f4();
        zzh = c2169f4;
        AbstractC2245n0.n(C2169f4.class, c2169f4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zze", "zzf", C2239m4.class, "zzg"});
        }
        if (i11 == 3) {
            return new C2169f4();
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
        synchronized (C2169f4.class) {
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
}
