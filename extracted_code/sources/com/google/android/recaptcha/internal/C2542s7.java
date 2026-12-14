package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.s7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2542s7 extends T {
    public static final /* synthetic */ int zza = 0;
    private static final C2542s7 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private String zzd = "";
    private Z zze = C2544t0.f32650e;

    static {
        C2542s7 c2542s7 = new C2542s7();
        zzf = c2542s7;
        T.m(C2542s7.class, c2542s7);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", C2453i7.class});
        }
        if (i11 == 3) {
            return new C2542s7();
        }
        if (i11 == 4) {
            return new O0(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzg;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2542s7.class) {
            try {
                interfaceC2518q0 = zzg;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzf);
                    zzg = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }
}
