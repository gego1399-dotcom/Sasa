package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.a2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2376a2 extends T {
    private static final C2376a2 zzk;
    private static volatile InterfaceC2518q0 zzl;
    private int zza;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private Y1 zzh;
    private int zzi;
    private C2430g2 zzj;

    static {
        C2376a2 c2376a2 = new C2376a2();
        zzk = c2376a2;
        T.m(C2376a2.class, c2376a2);
    }

    public static Z1 w() {
        return (Z1) zzk.i();
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzk, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\f\u0002\u000b\u0003\f\u0004\f\u0005ဉ\u0000\u0006\u000b\u0007ဉ\u0001", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C2376a2();
        }
        if (i11 == 4) {
            return new Z1(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzl;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2376a2.class) {
            try {
                interfaceC2518q0 = zzl;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzk);
                    zzl = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final /* synthetic */ void x(int i10) {
        this.zzi = i10;
    }

    public final /* synthetic */ void y(int i10) {
        this.zzd = i10 - 2;
    }

    public final /* synthetic */ void z(int i10) {
        this.zzf = i10 - 2;
    }
}
