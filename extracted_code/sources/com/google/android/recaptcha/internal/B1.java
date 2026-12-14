package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class B1 extends T {
    private static final B1 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private E zzd;
    private E zze;
    private boolean zzf;

    static {
        B1 b12 = new B1();
        zzg = b12;
        T.m(B1.class, b12);
    }

    public B1() {
        C c2 = E.f31594b;
        this.zzd = c2;
        this.zze = c2;
    }

    public static B1 y() {
        return zzg;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\n\u0003ဇ\u0000", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new B1();
        }
        if (i11 == 4) {
            return new O0(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzh;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (B1.class) {
            try {
                interfaceC2518q0 = zzh;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzg);
                    zzh = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final E w() {
        return this.zzd;
    }

    public final E x() {
        return this.zze;
    }
}
