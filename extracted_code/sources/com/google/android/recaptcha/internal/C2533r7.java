package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.r7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2533r7 extends T {
    private static final C2533r7 zze;
    private static volatile InterfaceC2518q0 zzf;
    private int zza;
    private Z zzd = C2544t0.f32650e;

    static {
        C2533r7 c2533r7 = new C2533r7();
        zze = c2533r7;
        T.m(C2533r7.class, c2533r7);
    }

    public static C2507o7 w() {
        return (C2507o7) zze.i();
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzd", C2525q7.class});
        }
        if (i11 == 3) {
            return new C2533r7();
        }
        if (i11 == 4) {
            return new C2507o7(zze);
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
        synchronized (C2533r7.class) {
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

    public final /* synthetic */ void x(int i10) {
        this.zza = i10;
    }

    public final void y(C2525q7 c2525q7) {
        Z z5 = this.zzd;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zzd = z5.h(size + size);
        }
        this.zzd.add(c2525q7);
    }
}
