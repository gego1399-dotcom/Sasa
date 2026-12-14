package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class E7 extends T {
    private static final E7 zzh;
    private static volatile InterfaceC2518q0 zzi;
    private int zza;
    private int zzd;
    private A7 zze;
    private E zzf;
    private E zzg;

    static {
        E7 e72 = new E7();
        zzh = e72;
        T.m(E7.class, e72);
    }

    public E7() {
        C c2 = E.f31594b;
        this.zzf = c2;
        this.zzg = c2;
    }

    public static E7 A(E e10, M m) {
        return (E7) T.p(zzh, e10, m);
    }

    public static D7 B() {
        return (D7) zzh.i();
    }

    public static E7 C() {
        return zzh;
    }

    public static InterfaceC2518q0 D() {
        return (InterfaceC2518q0) zzh.u(7);
    }

    public final /* synthetic */ void E(int i10) {
        this.zzd = 0;
    }

    public final /* synthetic */ void F(A7 a72) {
        this.zze = a72;
        this.zza |= 1;
    }

    public final /* synthetic */ void G(E e10) {
        e10.getClass();
        this.zzf = e10;
    }

    public final /* synthetic */ void H(C c2) {
        c2.getClass();
        this.zzg = c2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzh, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zza", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new E7();
        }
        if (i11 == 4) {
            return new D7(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzi;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (E7.class) {
            try {
                interfaceC2518q0 = zzi;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzh);
                    zzi = interfaceC2518q0;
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

    public final A7 x() {
        A7 a72 = this.zze;
        return a72 == null ? A7.A() : a72;
    }

    public final E y() {
        return this.zzf;
    }

    public final E z() {
        return this.zzg;
    }
}
