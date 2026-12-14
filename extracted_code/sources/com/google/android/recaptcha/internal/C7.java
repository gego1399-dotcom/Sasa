package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class C7 extends T {
    private static final C7 zzl;
    private static volatile InterfaceC2518q0 zzm;
    private int zza;
    private int zzd;
    private E7 zze;
    private E zzf;
    private E zzg;
    private E zzh;
    private E zzi;
    private E zzj;
    private E zzk;

    static {
        C7 c72 = new C7();
        zzl = c72;
        T.m(C7.class, c72);
    }

    public C7() {
        C c2 = E.f31594b;
        this.zzf = c2;
        this.zzg = c2;
        this.zzh = c2;
        this.zzi = c2;
        this.zzj = c2;
        this.zzk = c2;
    }

    public static C7 E(E e10, M m) {
        return (C7) T.p(zzl, e10, m);
    }

    public static B7 F() {
        return (B7) zzl.i();
    }

    public static InterfaceC2518q0 G() {
        return (InterfaceC2518q0) zzl.u(7);
    }

    public final E A() {
        return this.zzh;
    }

    public final E B() {
        return this.zzi;
    }

    public final E C() {
        return this.zzj;
    }

    public final E D() {
        return this.zzk;
    }

    public final /* synthetic */ void H() {
        this.zzd = 0;
    }

    public final /* synthetic */ void I(E7 e72) {
        this.zze = e72;
        this.zza |= 1;
    }

    public final /* synthetic */ void J(C c2) {
        c2.getClass();
        this.zzf = c2;
    }

    public final /* synthetic */ void K(C c2) {
        c2.getClass();
        this.zzg = c2;
    }

    public final /* synthetic */ void L(C c2) {
        c2.getClass();
        this.zzh = c2;
    }

    public final /* synthetic */ void M(C c2) {
        c2.getClass();
        this.zzi = c2;
    }

    public final /* synthetic */ void N(C c2) {
        c2.getClass();
        this.zzj = c2;
    }

    public final /* synthetic */ void O(C c2) {
        c2.getClass();
        this.zzk = c2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzl, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C7();
        }
        if (i11 == 4) {
            return new B7(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzm;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C7.class) {
            try {
                interfaceC2518q0 = zzm;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzl);
                    zzm = interfaceC2518q0;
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

    public final E7 x() {
        E7 e72 = this.zze;
        return e72 == null ? E7.C() : e72;
    }

    public final E y() {
        return this.zzf;
    }

    public final E z() {
        return this.zzg;
    }
}
