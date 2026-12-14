package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.i2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2448i2 extends T {
    private static final C2448i2 zzq;
    private static volatile InterfaceC2518q0 zzr;
    private int zza;
    private int zzg;
    private boolean zzk;
    private boolean zzl;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";

    static {
        C2448i2 c2448i2 = new C2448i2();
        zzq = c2448i2;
        T.m(C2448i2.class, c2448i2);
    }

    public static C2439h2 w() {
        return (C2439h2) zzq.i();
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zzh = str;
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzi = str;
    }

    public final /* synthetic */ void C(String str) {
        this.zzj = str;
    }

    public final /* synthetic */ void D(boolean z5) {
        this.zzk = z5;
    }

    public final /* synthetic */ void E(boolean z5) {
        this.zzl = z5;
    }

    public final /* synthetic */ void F(String str) {
        this.zzm = str;
    }

    public final /* synthetic */ void G(String str) {
        this.zza |= 1;
        this.zzn = str;
    }

    public final /* synthetic */ void H(int i10) {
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
            return new C2553u0(zzq, "\u0000\r\u0000\u0001\u0001\u000e\r\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0006Ȉ\u0007Ȉ\bȈ\t\u0007\n\u0007\u000bȈ\fለ\u0000\rለ\u0001\u000eለ\u0002", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new C2448i2();
        }
        if (i11 == 4) {
            return new C2439h2(zzq);
        }
        if (i11 == 5) {
            return zzq;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzr;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2448i2.class) {
            try {
                interfaceC2518q0 = zzr;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzq);
                    zzr = interfaceC2518q0;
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
