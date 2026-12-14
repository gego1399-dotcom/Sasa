package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.q7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2525q7 extends T {
    private static final C2525q7 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private String zza = "";
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C2525q7 c2525q7 = new C2525q7();
        zzg = c2525q7;
        T.m(C2525q7.class, c2525q7);
    }

    public static C2516p7 w() {
        return (C2516p7) zzg.i();
    }

    public final void A(int i10) {
        if (i10 != 1) {
            this.zzf = i10 - 2;
        } else {
            AbstractC2374a0.a();
            throw null;
        }
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2525q7();
        }
        if (i11 == 4) {
            return new C2516p7(zzg);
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
        synchronized (C2525q7.class) {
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
        this.zza = str;
    }

    public final /* synthetic */ void y(int i10) {
        this.zze = i10;
    }

    public final void z(int i10) {
        if (i10 != 1) {
            this.zzd = i10 - 2;
        } else {
            AbstractC2374a0.a();
            throw null;
        }
    }
}
