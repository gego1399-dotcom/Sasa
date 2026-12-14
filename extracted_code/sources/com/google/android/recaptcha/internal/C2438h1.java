package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.h1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2438h1 extends T {
    private static final C2438h1 zzj;
    private static volatile InterfaceC2518q0 zzk;
    private int zza;
    private X0 zze;
    private T0 zzf;
    private Y0 zzg;
    private String zzd = "";
    private String zzh = "";
    private String zzi = "";

    static {
        C2438h1 c2438h1 = new C2438h1();
        zzj = c2438h1;
        T.m(C2438h1.class, c2438h1);
    }

    public static C2429g1 w() {
        return (C2429g1) zzj.i();
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zzi = str;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzj, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005Ȉ\u0006Ȉ", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2438h1();
        }
        if (i11 == 4) {
            return new C2429g1(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzk;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2438h1.class) {
            try {
                interfaceC2518q0 = zzk;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzj);
                    zzk = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final /* synthetic */ void x(String str) {
        str.getClass();
        this.zzd = str;
    }

    public final /* synthetic */ void y(T0 t02) {
        this.zzf = t02;
        this.zza |= 2;
    }

    public final /* synthetic */ void z(String str) {
        str.getClass();
        this.zzh = str;
    }
}
