package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class Q1 extends T {
    private static final Q1 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private String zzd = "";
    private String zze = "";
    private I1 zzf;

    static {
        Q1 q12 = new Q1();
        zzg = q12;
        T.m(Q1.class, q12);
    }

    public static P1 w() {
        return (P1) zzg.i();
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0004\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0000\u0000\u0002ለ\u0000\u0003ለ\u0001\u0004ဉ\u0002", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new Q1();
        }
        if (i11 == 4) {
            return new P1(zzg);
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
        synchronized (Q1.class) {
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

    public final /* synthetic */ void x(String str) {
        str.getClass();
        this.zza |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void y(String str) {
        str.getClass();
        this.zza |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void z(I1 i12) {
        this.zzf = i12;
        this.zza |= 4;
    }
}
