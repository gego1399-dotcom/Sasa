package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class U0 extends T {
    private static final U0 zzk;
    private static volatile InterfaceC2518q0 zzl;
    private E zza;
    private String zzd;
    private E zze;
    private String zzf;
    private String zzg;
    private E zzh;
    private String zzi;
    private E zzj;

    static {
        U0 u02 = new U0();
        zzk = u02;
        T.m(U0.class, u02);
    }

    public U0() {
        C c2 = E.f31594b;
        this.zza = c2;
        this.zzd = "";
        this.zze = c2;
        this.zzf = "";
        this.zzg = "";
        this.zzh = c2;
        this.zzi = "";
        this.zzj = c2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzk, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003\n\u0004Ȉ\u0005Ȉ\u0006\n\u0007Ȉ\b\n", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new U0();
        }
        if (i11 == 4) {
            return new O0(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzl;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (U0.class) {
            try {
                interfaceC2518q0 = zzl;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzk);
                    zzl = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }
}
