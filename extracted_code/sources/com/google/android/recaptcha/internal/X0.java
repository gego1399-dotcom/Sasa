package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class X0 extends T {
    private static final X0 zzi;
    private static volatile InterfaceC2518q0 zzj;
    private String zza = "";
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        X0 x02 = new X0();
        zzi = x02;
        T.m(X0.class, x02);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzi, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new X0();
        }
        if (i11 == 4) {
            return new O0(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzj;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (X0.class) {
            try {
                interfaceC2518q0 = zzj;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzi);
                    zzj = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }
}
