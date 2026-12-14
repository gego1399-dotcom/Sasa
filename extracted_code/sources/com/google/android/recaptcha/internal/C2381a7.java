package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.a7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2381a7 extends T {
    private static final C2381a7 zzh;
    private static volatile InterfaceC2518q0 zzi;
    private int zza;
    private int zzd;
    private W6 zze;
    private E zzf;
    private E zzg;

    static {
        C2381a7 c2381a7 = new C2381a7();
        zzh = c2381a7;
        T.m(C2381a7.class, c2381a7);
    }

    public C2381a7() {
        C c2 = E.f31594b;
        this.zzf = c2;
        this.zzg = c2;
    }

    public static C2381a7 A(E e10, M m) {
        return (C2381a7) T.p(zzh, e10, m);
    }

    public static Z6 B() {
        return (Z6) zzh.i();
    }

    public static C2381a7 C() {
        return zzh;
    }

    public static InterfaceC2518q0 D() {
        return (InterfaceC2518q0) zzh.u(7);
    }

    public final /* synthetic */ void E(W6 w6) {
        this.zze = w6;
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
            return new C2381a7();
        }
        if (i11 == 4) {
            return new Z6(zzh);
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
        synchronized (C2381a7.class) {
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

    public final W6 x() {
        W6 w6 = this.zze;
        return w6 == null ? W6.y() : w6;
    }

    public final E y() {
        return this.zzf;
    }

    public final E z() {
        return this.zzg;
    }
}
