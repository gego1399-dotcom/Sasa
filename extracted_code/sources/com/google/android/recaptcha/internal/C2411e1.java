package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.e1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2411e1 extends T {
    private static final C2411e1 zzj;
    private static volatile InterfaceC2518q0 zzk;
    private int zza;
    private int zzd = 0;
    private Object zze;
    private C2420f1 zzf;
    private int zzg;
    private W0 zzh;
    private Z0 zzi;

    static {
        C2411e1 c2411e1 = new C2411e1();
        zzj = c2411e1;
        T.m(C2411e1.class, c2411e1);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzj, "\u0000.\u0001\u0001\u0001..\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004?\u0000\u0005?\u0000\u0006?\u0000\u0007?\u0000\b?\u0000\t?\u0000\n?\u0000\u000b?\u0000\f?\u0000\r?\u0000\u000e?\u0000\u000f?\u0000\u0010?\u0000\u0011?\u0000\u0012?\u0000\u0013?\u0000\u0014?\u0000\u0015?\u0000\u0016?\u0000\u0017?\u0000\u0018?\u0000\u0019ဉ\u0002\u001a?\u0000\u001b?\u0000\u001c?\u0000\u001d?\u0000\u001e?\u0000\u001f?\u0000 ?\u0000!?\u0000\"?\u0000#?\u0000$?\u0000%?\u0000&?\u0000'?\u0000(?\u0000)?\u0000*?\u0000+?\u0000,?\u0000-?\u0000.?\u0000", new Object[]{"zze", "zzd", "zza", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2411e1();
        }
        if (i11 == 4) {
            return new O0(zzj);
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
        synchronized (C2411e1.class) {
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
}
