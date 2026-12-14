package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.o1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2501o1 extends T {
    private static final C2501o1 zzi;
    private static volatile InterfaceC2518q0 zzj;
    private int zza;
    private String zzd = "";
    private E zze;
    private String zzf;
    private String zzg;
    private E zzh;

    static {
        C2501o1 c2501o1 = new C2501o1();
        zzi = c2501o1;
        T.m(C2501o1.class, c2501o1);
    }

    public C2501o1() {
        C c2 = E.f31594b;
        this.zze = c2;
        this.zzf = "";
        this.zzg = "";
        this.zzh = c2;
    }

    public static C2492n1 B() {
        return (C2492n1) zzi.i();
    }

    public static InterfaceC2518q0 C() {
        return (InterfaceC2518q0) zzi.u(7);
    }

    public final E A() {
        return this.zzh;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zza |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void E(E e10) {
        e10.getClass();
        this.zza |= 2;
        this.zze = e10;
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zza |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zza |= 8;
        this.zzg = str;
    }

    public final /* synthetic */ void H(E e10) {
        e10.getClass();
        this.zza |= 16;
        this.zzh = e10;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ለ\u0000\u0002ည\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ည\u0004", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C2501o1();
        }
        if (i11 == 4) {
            return new C2492n1(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzj;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2501o1.class) {
            try {
                interfaceC2518q0 = zzj;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzi);
                    zzj = interfaceC2518q0;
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

    public final String y() {
        return this.zzf;
    }

    public final String z() {
        return this.zzg;
    }
}
