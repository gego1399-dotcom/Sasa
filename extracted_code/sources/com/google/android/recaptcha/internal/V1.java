package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class V1 extends T {
    private static final V1 zzl;
    private static volatile InterfaceC2518q0 zzm;
    private int zza;
    private String zzd = "";
    private String zze = "";
    private E zzf;
    private E zzg;
    private E zzh;
    private X zzi;
    private int zzj;
    private int zzk;

    static {
        V1 v12 = new V1();
        zzl = v12;
        T.m(V1.class, v12);
    }

    public V1() {
        C c2 = E.f31594b;
        this.zzf = c2;
        this.zzg = c2;
        this.zzh = c2;
        this.zzi = U.f32041e;
    }

    public static T1 C() {
        return (T1) zzl.i();
    }

    public final boolean A() {
        return (this.zza & 4) != 0;
    }

    public final E B() {
        return this.zzf;
    }

    public final /* synthetic */ void D() {
        this.zza &= -2;
        this.zzd = zzl.zzd;
    }

    public final /* synthetic */ void E() {
        this.zza &= -3;
        this.zze = zzl.zze;
    }

    public final /* synthetic */ void F(E e10) {
        e10.getClass();
        this.zza |= 4;
        this.zzf = e10;
    }

    public final /* synthetic */ void G(E e10) {
        e10.getClass();
        this.zza |= 8;
        this.zzg = e10;
    }

    public final /* synthetic */ void H(C c2) {
        c2.getClass();
        this.zza |= 16;
        this.zzh = c2;
    }

    public final /* synthetic */ void I() {
        this.zzj = 2;
        this.zza |= 32;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003'\u0004᠌\u0005\u0005င\u0006\u0006ည\u0002\u0007ည\u0003\bည\u0004", new Object[]{"zza", "zzd", "zze", "zzi", "zzj", U1.f32044a, "zzk", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new V1();
        }
        if (i11 == 4) {
            return new T1(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzm;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (V1.class) {
            try {
                interfaceC2518q0 = zzm;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzl);
                    zzm = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final String x() {
        return this.zzd;
    }

    public final boolean y() {
        return (this.zza & 2) != 0;
    }

    public final String z() {
        return this.zze;
    }
}
