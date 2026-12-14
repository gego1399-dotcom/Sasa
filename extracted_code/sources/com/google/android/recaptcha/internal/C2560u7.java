package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.u7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2560u7 extends T {
    private static final C2560u7 zzd;
    private static volatile InterfaceC2518q0 zze;
    private int zza;

    static {
        C2560u7 c2560u7 = new C2560u7();
        zzd = c2560u7;
        T.m(C2560u7.class, c2560u7);
    }

    public static C2551t7 x() {
        return (C2551t7) zzd.i();
    }

    public static C2560u7 y() {
        return zzd;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzd, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zza"});
        }
        if (i11 == 3) {
            return new C2560u7();
        }
        if (i11 == 4) {
            return new C2551t7(zzd);
        }
        if (i11 == 5) {
            return zzd;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zze;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2560u7.class) {
            try {
                interfaceC2518q0 = zze;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzd);
                    zze = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final EnumC2426f7 w() {
        EnumC2426f7 b7 = EnumC2426f7.b(this.zza);
        return b7 == null ? EnumC2426f7.UNRECOGNIZED : b7;
    }

    public final /* synthetic */ void z(EnumC2426f7 enumC2426f7) {
        this.zza = enumC2426f7.a();
    }
}
