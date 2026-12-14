package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class A1 extends T {
    private static final A1 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private X1 zze;
    private String zzd = "";
    private E zzf = E.f31594b;

    static {
        A1 a12 = new A1();
        zzg = a12;
        T.m(A1.class, a12);
    }

    public static C2599z1 w() {
        return (C2599z1) zzg.i();
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ለ\u0000\u0002ဉ\u0001\u0003ည\u0002", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new A1();
        }
        if (i11 == 4) {
            return new C2599z1(zzg);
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
        synchronized (A1.class) {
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

    public final /* synthetic */ void x(X1 x12) {
        this.zze = x12;
        this.zza |= 2;
    }

    public final /* synthetic */ void y(E e10) {
        e10.getClass();
        this.zza |= 4;
        this.zzf = e10;
    }
}
