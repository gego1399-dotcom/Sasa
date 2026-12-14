package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.u1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2554u1 extends T {
    private static final C2554u1 zzr;
    private static volatile InterfaceC2518q0 zzs;
    private int zza;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private Y zzj = C2437h0.f32361e;
    private E zzk = E.f31594b;
    private C2590y1 zzl;
    private C2536s1 zzm;
    private B1 zzn;
    private boolean zzo;
    private long zzp;
    private boolean zzq;

    static {
        C2554u1 c2554u1 = new C2554u1();
        zzr = c2554u1;
        T.m(C2554u1.class, c2554u1);
    }

    public static C2554u1 H() {
        return zzr;
    }

    public final boolean A() {
        return (this.zza & 256) != 0;
    }

    public final C2536s1 B() {
        C2536s1 c2536s1 = this.zzm;
        return c2536s1 == null ? C2536s1.x() : c2536s1;
    }

    public final boolean C() {
        return (this.zza & 512) != 0;
    }

    public final B1 D() {
        B1 b12 = this.zzn;
        return b12 == null ? B1.y() : b12;
    }

    public final boolean E() {
        return this.zzo;
    }

    public final long F() {
        return this.zzp;
    }

    public final boolean G() {
        return this.zzq;
    }

    public final /* synthetic */ void I(C2590y1 c2590y1) {
        this.zzl = c2590y1;
        this.zza |= 128;
    }

    public final /* synthetic */ void J(C2536s1 c2536s1) {
        this.zzm = c2536s1;
        this.zza |= 256;
    }

    public final /* synthetic */ void K(B1 b12) {
        b12.getClass();
        this.zzn = b12;
        this.zza |= 512;
    }

    public final /* synthetic */ void L() {
        this.zzn = null;
        this.zza &= -513;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzr, "\u0004\u000e\u0000\u0001\u0001\u0010\u000e\u0000\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007%\bည\u0006\u000bဉ\u0007\fဉ\b\rဉ\t\u000eဇ\n\u000fဂ\u000b\u0010ဇ\f", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq"});
        }
        if (i11 == 3) {
            return new C2554u1();
        }
        if (i11 == 4) {
            return new C2545t1(zzr);
        }
        if (i11 == 5) {
            return zzr;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzs;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2554u1.class) {
            try {
                interfaceC2518q0 = zzs;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzr);
                    zzs = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final String w() {
        return this.zzf;
    }

    public final String x() {
        return this.zzh;
    }

    public final boolean y() {
        return (this.zza & 128) != 0;
    }

    public final C2590y1 z() {
        C2590y1 c2590y1 = this.zzl;
        return c2590y1 == null ? C2590y1.C() : c2590y1;
    }
}
