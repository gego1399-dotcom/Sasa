package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.s1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2536s1 extends T {
    private static final C2536s1 zzd;
    private static volatile InterfaceC2518q0 zze;
    private E zza = E.f31594b;

    static {
        C2536s1 c2536s1 = new C2536s1();
        zzd = c2536s1;
        T.m(C2536s1.class, c2536s1);
    }

    public static C2536s1 x() {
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
            return new C2553u0(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"zza"});
        }
        if (i11 == 3) {
            return new C2536s1();
        }
        if (i11 == 4) {
            return new C2527r1(zzd);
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
        synchronized (C2536s1.class) {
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

    public final E w() {
        return this.zza;
    }

    public final /* synthetic */ void y(E e10) {
        e10.getClass();
        this.zza = e10;
    }

    public final /* synthetic */ void z() {
        this.zza = zzd.zza;
    }
}
