package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.c7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2399c7 extends T {
    private static final C2399c7 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private int zzd;
    private E zze = E.f31594b;
    private C2417e7 zzf;

    static {
        C2399c7 c2399c7 = new C2399c7();
        zzg = c2399c7;
        T.m(C2399c7.class, c2399c7);
    }

    public static C2390b7 A() {
        return (C2390b7) zzg.i();
    }

    public static InterfaceC2518q0 B() {
        return (InterfaceC2518q0) zzg.u(7);
    }

    public static C2399c7 z(E e10, M m) {
        return (C2399c7) T.p(zzg, e10, m);
    }

    public final /* synthetic */ void C(C c2) {
        c2.getClass();
        this.zze = c2;
    }

    public final /* synthetic */ void D(C2417e7 c2417e7) {
        this.zzf = c2417e7;
        this.zza |= 1;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2399c7();
        }
        if (i11 == 4) {
            return new C2390b7(zzg);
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
        synchronized (C2399c7.class) {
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

    public final E x() {
        return this.zze;
    }

    public final C2417e7 y() {
        C2417e7 c2417e7 = this.zzf;
        return c2417e7 == null ? C2417e7.A() : c2417e7;
    }
}
