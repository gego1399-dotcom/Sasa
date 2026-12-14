package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class W0 extends T {
    private static final W0 zzj;
    private static volatile InterfaceC2518q0 zzk;
    private int zze;
    private int zzh;
    private int zzi;
    private String zza = "";
    private String zzd = "";
    private String zzf = "";
    private String zzg = "";

    static {
        W0 w02 = new W0();
        zzj = w02;
        T.m(W0.class, w02);
    }

    public static V0 w() {
        return (V0) zzj.i();
    }

    public final /* synthetic */ void A(int i10) {
        this.zzi = i10;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzj, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0004\u0004\u0005Ȉ\u0006Ȉ\u0007\u0004", new Object[]{"zza", "zze", "zzg", "zzh", "zzd", "zzf", "zzi"});
        }
        if (i11 == 3) {
            return new W0();
        }
        if (i11 == 4) {
            return new V0(zzj);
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
        synchronized (W0.class) {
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
        this.zza = str;
    }

    public final /* synthetic */ void y(int i10) {
        this.zze = i10;
    }

    public final /* synthetic */ void z(String str) {
        this.zzg = str;
    }
}
