package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.m1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2483m1 extends T {
    private static final C2483m1 zze;
    private static volatile InterfaceC2518q0 zzf;
    private int zza;
    private X1 zzd;

    static {
        C2483m1 c2483m1 = new C2483m1();
        zze = c2483m1;
        T.m(C2483m1.class, c2483m1);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zza", "zzd"});
        }
        if (i11 == 3) {
            return new C2483m1();
        }
        if (i11 == 4) {
            return new O0(zze);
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
        synchronized (C2483m1.class) {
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
}
