package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class Y6 extends T {
    private static final Y6 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private int zzd;
    private C2381a7 zze;
    private E zzf = E.f31594b;

    static {
        Y6 y6 = new Y6();
        zzg = y6;
        T.m(Y6.class, y6);
    }

    public static X6 A() {
        return (X6) zzg.i();
    }

    public static InterfaceC2518q0 B() {
        return (InterfaceC2518q0) zzg.u(7);
    }

    public static Y6 z(E e10, M m) {
        return (Y6) T.p(zzg, e10, m);
    }

    public final /* synthetic */ void C(C2381a7 c2381a7) {
        this.zze = c2381a7;
        this.zza |= 1;
    }

    public final /* synthetic */ void D(C c2) {
        c2.getClass();
        this.zzf = c2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new Y6();
        }
        if (i11 == 4) {
            return new X6(zzg);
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
        synchronized (Y6.class) {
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

    public final int w() {
        return this.zzd;
    }

    public final C2381a7 x() {
        C2381a7 c2381a7 = this.zze;
        return c2381a7 == null ? C2381a7.C() : c2381a7;
    }

    public final E y() {
        return this.zzf;
    }
}
