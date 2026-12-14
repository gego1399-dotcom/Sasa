package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class Z0 extends T {
    private static final Z0 zzj;
    private static volatile InterfaceC2518q0 zzk;
    private int zza;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzd = "";
    private String zzf = "";
    private String zzh = "";

    static {
        Z0 z02 = new Z0();
        zzj = z02;
        T.m(Z0.class, z02);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzj, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0004\u0004Ȉ\u0005\u0004\u0006Ȉ\u0007\u0004", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new Z0();
        }
        if (i11 == 4) {
            return new O0(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzk;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (Z0.class) {
            try {
                interfaceC2518q0 = zzk;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzj);
                    zzk = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }
}
