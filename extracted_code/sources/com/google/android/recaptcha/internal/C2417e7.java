package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.e7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2417e7 extends T {
    private static final C2417e7 zze;
    private static volatile InterfaceC2518q0 zzf;
    private int zza;
    private E zzd = E.f31594b;

    static {
        C2417e7 c2417e7 = new C2417e7();
        zze = c2417e7;
        T.m(C2417e7.class, c2417e7);
    }

    public static C2417e7 A() {
        return zze;
    }

    public static InterfaceC2518q0 B() {
        return (InterfaceC2518q0) zze.u(7);
    }

    public static C2417e7 y(E e10, M m) {
        return (C2417e7) T.p(zze, e10, m);
    }

    public static C2408d7 z() {
        return (C2408d7) zze.i();
    }

    public final /* synthetic */ void C(C c2) {
        c2.getClass();
        this.zzd = c2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zza", "zzd"});
        }
        if (i11 == 3) {
            return new C2417e7();
        }
        if (i11 == 4) {
            return new C2408d7(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzf;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2417e7.class) {
            try {
                interfaceC2518q0 = zzf;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zze);
                    zzf = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final int w() {
        return this.zza;
    }

    public final E x() {
        return this.zzd;
    }
}
