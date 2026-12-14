package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class F1 extends T {
    private static final F1 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private B1 zzd;
    private String zze = "";
    private String zzf = "";

    static {
        F1 f12 = new F1();
        zzg = f12;
        T.m(F1.class, f12);
    }

    public static InterfaceC2518q0 A() {
        return (InterfaceC2518q0) zzg.u(7);
    }

    public static E1 z() {
        return (E1) zzg.i();
    }

    public final /* synthetic */ void B(B1 b12) {
        b12.getClass();
        this.zzd = b12;
        this.zza |= 1;
    }

    public final /* synthetic */ void C(String str) {
        this.zza |= 2;
        this.zze = "18.9.1";
    }

    public final /* synthetic */ void D(String str) {
        this.zza |= 4;
        this.zzf = str;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003ለ\u0002", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new F1();
        }
        if (i11 == 4) {
            return new E1(zzg);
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
        synchronized (F1.class) {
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

    public final B1 w() {
        B1 b12 = this.zzd;
        return b12 == null ? B1.y() : b12;
    }

    public final String x() {
        return this.zze;
    }

    public final String y() {
        return this.zzf;
    }
}
