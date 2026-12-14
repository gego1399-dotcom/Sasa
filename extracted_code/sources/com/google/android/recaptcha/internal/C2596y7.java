package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.y7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2596y7 extends T {
    private static final C2596y7 zzh;
    private static volatile InterfaceC2518q0 zzi;
    private int zza;
    private int zzd;
    private C2560u7 zze;
    private E zzf;
    private E zzg;

    static {
        C2596y7 c2596y7 = new C2596y7();
        zzh = c2596y7;
        T.m(C2596y7.class, c2596y7);
    }

    public C2596y7() {
        C c2 = E.f31594b;
        this.zzf = c2;
        this.zzg = c2;
    }

    public static C2596y7 A(E e10, M m) {
        return (C2596y7) T.p(zzh, e10, m);
    }

    public static C2587x7 B() {
        return (C2587x7) zzh.i();
    }

    public static C2596y7 C() {
        return zzh;
    }

    public static InterfaceC2518q0 D() {
        return (InterfaceC2518q0) zzh.u(7);
    }

    public final /* synthetic */ void E(C2560u7 c2560u7) {
        this.zze = c2560u7;
        this.zza |= 1;
    }

    public final /* synthetic */ void F(E e10) {
        e10.getClass();
        this.zzf = e10;
    }

    public final /* synthetic */ void G(E e10) {
        e10.getClass();
        this.zzg = e10;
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
            return new C2596y7();
        }
        if (i11 == 4) {
            return new C2587x7(zzh);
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
        synchronized (C2596y7.class) {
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

    public final C2560u7 x() {
        C2560u7 c2560u7 = this.zze;
        return c2560u7 == null ? C2560u7.y() : c2560u7;
    }

    public final E y() {
        return this.zzf;
    }

    public final E z() {
        return this.zzg;
    }
}
