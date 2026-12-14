package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class A7 extends T {
    private static final A7 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private int zza;
    private int zzd;
    private int zze;

    static {
        A7 a72 = new A7();
        zzf = a72;
        T.m(A7.class, a72);
    }

    public static A7 A() {
        return zzf;
    }

    public static C2605z7 z() {
        return (C2605z7) zzf.i();
    }

    public final /* synthetic */ void B(EnumC2426f7 enumC2426f7) {
        this.zza = enumC2426f7.a();
    }

    public final /* synthetic */ void C(EnumC2426f7 enumC2426f7) {
        this.zzd = enumC2426f7.a();
    }

    public final /* synthetic */ void D(int i10) {
        this.zze = i10;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0004", new Object[]{"zza", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new A7();
        }
        if (i11 == 4) {
            return new C2605z7(zzf);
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
        synchronized (A7.class) {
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

    public final EnumC2426f7 x() {
        EnumC2426f7 b7 = EnumC2426f7.b(this.zzd);
        return b7 == null ? EnumC2426f7.UNRECOGNIZED : b7;
    }

    public final int y() {
        return this.zze;
    }
}
