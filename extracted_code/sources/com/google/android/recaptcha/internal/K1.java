package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class K1 extends T {
    private static final K1 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private int zza;
    private String zzd = "";
    private X1 zze;

    static {
        K1 k12 = new K1();
        zzf = k12;
        T.m(K1.class, k12);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဉ\u0001", new Object[]{"zza", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new K1();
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
        synchronized (K1.class) {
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
