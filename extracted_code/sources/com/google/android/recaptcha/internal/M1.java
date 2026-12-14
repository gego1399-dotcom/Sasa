package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class M1 extends T {
    private static final M1 zzn;
    private static volatile InterfaceC2518q0 zzo;
    private int zza;
    private I1 zzk;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzl = "";
    private String zzm = "";

    static {
        M1 m12 = new M1();
        zzn = m12;
        T.m(M1.class, m12);
    }

    public static L1 w() {
        return (L1) zzn.i();
    }

    public final /* synthetic */ void A(String str) {
        this.zza |= 8;
        this.zzg = str;
    }

    public final /* synthetic */ void B(I1 i12) {
        i12.getClass();
        this.zzk = i12;
        this.zza |= 128;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzn, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\bဉ\u0007\tለ\b\nለ\t", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new M1();
        }
        if (i11 == 4) {
            return new L1(zzn);
        }
        if (i11 == 5) {
            return zzn;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzo;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (M1.class) {
            try {
                interfaceC2518q0 = zzo;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzn);
                    zzo = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final /* synthetic */ void x(String str) {
        str.getClass();
        this.zza |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void y(String str) {
        str.getClass();
        this.zza |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void z(String str) {
        str.getClass();
        this.zza |= 4;
        this.zzf = str;
    }
}
