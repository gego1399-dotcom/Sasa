package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.m2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2484m2 extends T {
    private static final C2484m2 zze;
    private static volatile InterfaceC2518q0 zzf;
    private int zza = 0;
    private Object zzd;

    static {
        C2484m2 c2484m2 = new C2484m2();
        zze = c2484m2;
        T.m(C2484m2.class, c2484m2);
    }

    public static C2484m2 y(byte[] bArr) {
        return (C2484m2) T.q(zze, bArr);
    }

    public static C2475l2 z() {
        return (C2475l2) zze.i();
    }

    public final /* synthetic */ void A(C2384b1 c2384b1) {
        this.zzd = c2384b1;
        this.zza = 1;
    }

    public final int B() {
        int i10 = this.zza;
        if (i10 == 0) {
            return 3;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                return 0;
            }
        }
        return i11;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zzd", "zza", C2384b1.class, C2447i1.class});
        }
        if (i11 == 3) {
            return new C2484m2();
        }
        if (i11 == 4) {
            return new C2475l2(zze);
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
        synchronized (C2484m2.class) {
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

    public final C2384b1 w() {
        return this.zza == 1 ? (C2384b1) this.zzd : C2384b1.B();
    }

    public final C2447i1 x() {
        return this.zza == 2 ? (C2447i1) this.zzd : C2447i1.w();
    }
}
