package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.d1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2402d1 extends T {
    private static final C2402d1 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private Z zzd;
    private Z zze;
    private U0 zzf;

    static {
        C2402d1 c2402d1 = new C2402d1();
        zzg = c2402d1;
        T.m(C2402d1.class, c2402d1);
    }

    public C2402d1() {
        C2544t0 c2544t0 = C2544t0.f32650e;
        this.zzd = c2544t0;
        this.zze = c2544t0;
    }

    public static C2393c1 y() {
        return (C2393c1) zzg.i();
    }

    public final void A(C2447i1 c2447i1) {
        c2447i1.getClass();
        Z z5 = this.zze;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zze = z5.h(size + size);
        }
        this.zze.add(c2447i1);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zza", "zzd", C2384b1.class, "zze", C2447i1.class, "zzf"});
        }
        if (i11 == 3) {
            return new C2402d1();
        }
        if (i11 == 4) {
            return new C2393c1(zzg);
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
        synchronized (C2402d1.class) {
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

    public final int w() {
        return this.zzd.size();
    }

    public final int x() {
        return this.zze.size();
    }

    public final void z(C2384b1 c2384b1) {
        c2384b1.getClass();
        Z z5 = this.zzd;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zzd = z5.h(size + size);
        }
        this.zzd.add(c2384b1);
    }
}
