package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class I1 extends T {
    private static final I1 zzo;
    private static volatile InterfaceC2518q0 zzp;
    private int zza;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private K1 zzi;
    private A1 zzj;
    private J1 zzk;
    private C2519q1 zzl;
    private D1 zzm;
    private C2483m1 zzn;

    static {
        I1 i12 = new I1();
        zzo = i12;
        T.m(I1.class, i12);
    }

    public static G1 w() {
        return (G1) zzo.i();
    }

    public static I1 x() {
        return zzo;
    }

    public final /* synthetic */ void A(A1 a12) {
        this.zzj = a12;
        this.zza |= 64;
    }

    public final /* synthetic */ void B(C2519q1 c2519q1) {
        this.zzl = c2519q1;
        this.zza |= 256;
    }

    public final /* synthetic */ void C(D1 d12) {
        this.zzm = d12;
        this.zza |= 512;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzo, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new I1();
        }
        if (i11 == 4) {
            return new G1(zzo);
        }
        if (i11 == 5) {
            return zzo;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzp;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (I1.class) {
            try {
                interfaceC2518q0 = zzp;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzo);
                    zzp = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final /* synthetic */ void y(String str) {
        str.getClass();
        this.zza |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void z() {
        this.zza &= -2;
        this.zzd = zzo.zzd;
    }
}
