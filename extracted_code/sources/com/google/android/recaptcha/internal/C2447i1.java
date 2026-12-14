package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.i1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2447i1 extends T {
    private static final C2447i1 zzm;
    private static volatile InterfaceC2518q0 zzn;
    private int zza;
    private int zzd;
    private int zze;
    private L zzh;
    private B0 zzi;
    private int zzj;
    private Z0 zzk;
    private String zzf = "";
    private String zzg = "";
    private Z zzl = C2544t0.f32650e;

    static {
        C2447i1 c2447i1 = new C2447i1();
        zzm = c2447i1;
        T.m(C2447i1.class, c2447i1);
    }

    public static C2447i1 w() {
        return zzm;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzm, "\u0000\t\u0000\u0001\u0001\u000b\t\u0000\u0001\u0000\u0001\u0004\u0003ဉ\u0000\u0004ဉ\u0001\u0005\f\u0007\u001b\b\f\tȈ\nȈ\u000bဉ\u0002", new Object[]{"zza", "zzd", "zzh", "zzi", "zzj", "zzl", C2411e1.class, "zze", "zzf", "zzg", "zzk"});
        }
        if (i11 == 3) {
            return new C2447i1();
        }
        if (i11 == 4) {
            return new O0(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzn;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2447i1.class) {
            try {
                interfaceC2518q0 = zzn;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzm);
                    zzn = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }
}
