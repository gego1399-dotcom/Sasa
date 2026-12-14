package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.y1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2590y1 extends T {
    private static final C2590y1 zzj;
    private static volatile InterfaceC2518q0 zzk;
    private E zza;
    private String zzd;
    private long zze;
    private E zzf;
    private String zzg;
    private String zzh;
    private boolean zzi;

    static {
        C2590y1 c2590y1 = new C2590y1();
        zzj = c2590y1;
        T.m(C2590y1.class, c2590y1);
    }

    public C2590y1() {
        C c2 = E.f31594b;
        this.zza = c2;
        this.zzd = "";
        this.zzf = c2;
        this.zzg = "";
        this.zzh = "";
    }

    public static C2590y1 C() {
        return zzj;
    }

    public final String A() {
        return this.zzg;
    }

    public final String B() {
        return this.zzh;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzd = str;
    }

    public final /* synthetic */ void E() {
        this.zzd = zzj.zzd;
    }

    public final /* synthetic */ void F(E e10) {
        e10.getClass();
        this.zzf = e10;
    }

    public final /* synthetic */ void G() {
        this.zzf = zzj.zzf;
    }

    public final /* synthetic */ void H(String str) {
        str.getClass();
        this.zzg = str;
    }

    public final /* synthetic */ void I() {
        this.zzg = zzj.zzg;
    }

    public final /* synthetic */ void J(String str) {
        str.getClass();
        this.zzh = str;
    }

    public final /* synthetic */ void K() {
        this.zzh = zzj.zzh;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzj, "\u0004\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003\u0002\u0004\n\u0005Ȉ\u0006Ȉ\u0007\u0007", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2590y1();
        }
        if (i11 == 4) {
            return new C2581x1(zzj);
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
        synchronized (C2590y1.class) {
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

    public final E w() {
        return this.zza;
    }

    public final String x() {
        return this.zzd;
    }

    public final long y() {
        return this.zze;
    }

    public final E z() {
        return this.zzf;
    }
}
