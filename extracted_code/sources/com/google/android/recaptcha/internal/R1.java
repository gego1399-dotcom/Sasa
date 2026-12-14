package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class R1 extends T {
    private static final R1 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private int zza;
    private String zzd = "";
    private E zze = E.f31594b;

    static {
        R1 r12 = new R1();
        zzf = r12;
        T.m(R1.class, r12);
    }

    public static R1 y() {
        return zzf;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ည\u0001", new Object[]{"zza", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new R1();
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
        synchronized (R1.class) {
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

    public final String w() {
        return this.zzd;
    }

    public final E x() {
        return this.zze;
    }
}
