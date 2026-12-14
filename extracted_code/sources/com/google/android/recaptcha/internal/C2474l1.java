package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.l1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2474l1 extends T {
    private static final C2474l1 zzn;
    private static volatile InterfaceC2518q0 zzo;
    private int zza;
    private int zzg;
    private boolean zzj;
    private boolean zzk;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzi = "";
    private String zzl = "";
    private String zzm = "";

    static {
        C2474l1 c2474l1 = new C2474l1();
        zzn = c2474l1;
        T.m(C2474l1.class, c2474l1);
    }

    public static C2465k1 w() {
        return (C2465k1) zzn.i();
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zza |= 1;
        this.zzh = str;
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzi = str;
    }

    public final /* synthetic */ void C(boolean z5) {
        this.zzj = z5;
    }

    public final /* synthetic */ void D(boolean z5) {
        this.zzk = z5;
    }

    public final /* synthetic */ void E(String str) {
        this.zzl = str;
    }

    public final /* synthetic */ void F(String str) {
        this.zza |= 2;
        this.zzm = str;
    }

    public final /* synthetic */ void G(int i10) {
        this.zzg = i10 - 2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzn, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0005ለ\u0000\u0006Ȉ\u0007\u0007\b\u0007\tȈ\nለ\u0001", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new C2474l1();
        }
        if (i11 == 4) {
            return new C2465k1(zzn);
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
        synchronized (C2474l1.class) {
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
        this.zzd = str;
    }

    public final /* synthetic */ void y(String str) {
        str.getClass();
        this.zze = str;
    }

    public final /* synthetic */ void z(String str) {
        this.zzf = "18.9.1";
    }
}
