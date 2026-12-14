package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2181g6 extends AbstractC2245n0 {
    private static final C2181g6 zzo;
    private static volatile O0 zzp;
    private int zzb;
    private boolean zzf;
    private InterfaceC2344x0 zzh;
    private InterfaceC2344x0 zzi;
    private InterfaceC2294s0 zzj;
    private C2191h6 zzk;
    private boolean zzl;
    private boolean zzm;
    private C2151d6 zzn;
    private V zze = V.f30011b;
    private String zzg = "";

    static {
        C2181g6 c2181g6 = new C2181g6();
        zzo = c2181g6;
        AbstractC2245n0.n(C2181g6.class, c2181g6);
    }

    public C2181g6() {
        R0 r02 = R0.f29943e;
        this.zzh = r02;
        this.zzi = r02;
        this.zzj = C2255o0.f30335e;
    }

    public static C2181g6 s() {
        return zzo;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzo, "\u0004\n\u0000\u0001\u0001\f\n\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005\u001a\u0007ࠬ\bဉ\u0003\nဇ\u0004\u000bဇ\u0005\fဉ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", J.f29750a, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new C2181g6();
        }
        if (i11 == 4) {
            return new V3(zzo);
        }
        if (i11 == 5) {
            return zzo;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzp;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2181g6.class) {
            try {
                o02 = zzp;
                if (o02 == null) {
                    o02 = new C2235m0(zzo);
                    zzp = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }
}
