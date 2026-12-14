package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.f2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2421f2 extends T {
    private static final C2421f2 zze;
    private static volatile InterfaceC2518q0 zzf;
    private Z zza = C2544t0.f32650e;
    private int zzd;

    static {
        C2421f2 c2421f2 = new C2421f2();
        zze = c2421f2;
        T.m(C2421f2.class, c2421f2);
    }

    public static C2421f2 w(E e10) {
        return (C2421f2) T.o(zze, e10);
    }

    public static C2394c2 x() {
        return (C2394c2) zze.i();
    }

    public final /* synthetic */ void A(int i10) {
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u000b", new Object[]{"zza", C2412e2.class, "zzd"});
        }
        if (i11 == 3) {
            return new C2421f2();
        }
        if (i11 == 4) {
            return new C2394c2(zze);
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
        synchronized (C2421f2.class) {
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

    public final void y(C2412e2 c2412e2) {
        Z z5 = this.zza;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zza = z5.h(size + size);
        }
        this.zza.add(c2412e2);
    }

    public final void z(Iterable iterable) {
        Z z5 = this.zza;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zza = z5.h(size + size);
        }
        AbstractC2552u.f(iterable, this.zza);
    }
}
