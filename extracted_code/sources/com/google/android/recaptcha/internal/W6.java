package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class W6 extends T {
    private static final W6 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private int zza;
    private int zzd;
    private int zze;

    static {
        W6 w6 = new W6();
        zzf = w6;
        T.m(W6.class, w6);
    }

    public static V6 x() {
        return (V6) zzf.i();
    }

    public static W6 y() {
        return zzf;
    }

    public final int A() {
        int i10 = this.zzd;
        int i11 = i10 != 0 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? 0 : 7 : 6 : 5 : 4 : 2;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final int B() {
        int i10 = this.zze;
        int i11 = i10 != 0 ? i10 != 1 ? i10 != 2 ? 0 : 4 : 3 : 2;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final void C(int i10) {
        if (i10 != 1) {
            this.zzd = i10 - 2;
        } else {
            AbstractC2374a0.a();
            throw null;
        }
    }

    public final void D(int i10) {
        if (i10 != 1) {
            this.zze = i10 - 2;
        } else {
            AbstractC2374a0.a();
            throw null;
        }
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zza", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new W6();
        }
        if (i11 == 4) {
            return new V6(zzf);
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
        synchronized (W6.class) {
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

    public final EnumC2426f7 w() {
        EnumC2426f7 b7 = EnumC2426f7.b(this.zza);
        return b7 == null ? EnumC2426f7.UNRECOGNIZED : b7;
    }

    public final /* synthetic */ void z(EnumC2426f7 enumC2426f7) {
        this.zza = enumC2426f7.a();
    }
}
