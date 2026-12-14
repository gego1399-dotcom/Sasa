package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.t4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2308t4 extends AbstractC2245n0 {
    private static final C2308t4 zzl;
    private static volatile O0 zzm;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        C2308t4 c2308t4 = new C2308t4();
        zzl = c2308t4;
        AbstractC2245n0.n(C2308t4.class, c2308t4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C2308t4();
        }
        if (i11 == 4) {
            return new V3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzm;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2308t4.class) {
            try {
                o02 = zzm;
                if (o02 == null) {
                    o02 = new C2235m0(zzl);
                    zzm = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }
}
