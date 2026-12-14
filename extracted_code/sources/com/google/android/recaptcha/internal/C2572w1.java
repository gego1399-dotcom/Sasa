package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.w1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2572w1 extends T {
    private static final C2572w1 zzg;
    private static volatile InterfaceC2518q0 zzh;
    private int zza;
    private C2554u1 zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C2572w1 c2572w1 = new C2572w1();
        zzg = c2572w1;
        T.m(C2572w1.class, c2572w1);
    }

    public static InterfaceC2518q0 A() {
        return (InterfaceC2518q0) zzg.u(7);
    }

    public static C2563v1 z() {
        return (C2563v1) zzg.i();
    }

    public final /* synthetic */ void B(C2554u1 c2554u1) {
        this.zzd = c2554u1;
        this.zza |= 1;
    }

    public final /* synthetic */ void C(String str) {
        this.zza |= 2;
        this.zze = "18.9.1";
    }

    public final /* synthetic */ void D(String str) {
        this.zza |= 4;
        this.zzf = str;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003ለ\u0002", new Object[]{"zza", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2572w1();
        }
        if (i11 == 4) {
            return new C2563v1(zzg);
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
        synchronized (C2572w1.class) {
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

    public final C2554u1 w() {
        C2554u1 c2554u1 = this.zzd;
        return c2554u1 == null ? C2554u1.H() : c2554u1;
    }

    public final String x() {
        return this.zze;
    }

    public final String y() {
        return this.zzf;
    }
}
