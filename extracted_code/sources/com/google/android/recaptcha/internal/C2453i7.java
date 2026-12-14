package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.i7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2453i7 extends T {
    private static final C2453i7 zzh;
    private static volatile InterfaceC2518q0 zzi;
    private int zze;
    private boolean zzf;
    private String zza = "";
    private String zzd = "";
    private String zzg = "";

    static {
        C2453i7 c2453i7 = new C2453i7();
        zzh = c2453i7;
        T.m(C2453i7.class, c2453i7);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzh, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zza", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2453i7();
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
        synchronized (C2453i7.class) {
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
