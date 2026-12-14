package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.f1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2420f1 extends T {
    private static final C2420f1 zzh;
    private static volatile InterfaceC2518q0 zzi;
    private int zza;
    private L zzd;
    private B0 zze;
    private L zzf;
    private B0 zzg;

    static {
        C2420f1 c2420f1 = new C2420f1();
        zzh = c2420f1;
        T.m(C2420f1.class, c2420f1);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzh, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zza", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2420f1();
        }
        if (i11 == 4) {
            return new O0(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzi;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2420f1.class) {
            try {
                interfaceC2518q0 = zzi;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzh);
                    zzi = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }
}
