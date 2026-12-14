package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class P0 extends T {
    private static final P0 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private int zza;
    private L zzd;
    private int zze;

    static {
        P0 p02 = new P0();
        zzf = p02;
        T.m(P0.class, p02);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"zza", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new P0();
        }
        if (i11 == 4) {
            return new O0(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzg;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (P0.class) {
            try {
                interfaceC2518q0 = zzg;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzf);
                    zzg = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }
}
