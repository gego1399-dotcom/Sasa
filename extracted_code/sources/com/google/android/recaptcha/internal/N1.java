package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class N1 extends T {
    private static final N1 zzo;
    private static volatile InterfaceC2518q0 zzp;
    private int zza;
    private long zze;
    private int zzf;
    private E zzh;
    private String zzi;
    private String zzj;
    private E zzk;
    private String zzl;
    private String zzm;
    private String zzn;
    private String zzd = "";
    private Z zzg = C2544t0.f32650e;

    static {
        N1 n12 = new N1();
        zzo = n12;
        T.m(N1.class, n12);
    }

    public N1() {
        C c2 = E.f31594b;
        this.zzh = c2;
        this.zzi = "";
        this.zzj = "";
        this.zzk = c2;
        this.zzl = "";
        this.zzm = "";
        this.zzn = "";
    }

    public static N1 A() {
        return zzo;
    }

    public final int B() {
        int i10;
        int i11 = this.zzf;
        if (i11 == 15) {
            i10 = 17;
        } else if (i11 != 16) {
            switch (i11) {
                case 0:
                    i10 = 2;
                    break;
                case 1:
                    i10 = 3;
                    break;
                case 2:
                    i10 = 4;
                    break;
                case 3:
                    i10 = 5;
                    break;
                case 4:
                    i10 = 6;
                    break;
                case 5:
                    i10 = 7;
                    break;
                case 6:
                    i10 = 8;
                    break;
                case 7:
                    i10 = 9;
                    break;
                case 8:
                    i10 = 10;
                    break;
                case 9:
                    i10 = 11;
                    break;
                case 10:
                    i10 = 12;
                    break;
                default:
                    i10 = 0;
                    break;
            }
        } else {
            i10 = 18;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzo, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0001\u0000\u0001ለ\u0000\u0002ဂ\u0001\u0004ဌ\u0002\u0005\u001b\u0006ည\u0003\u0007ለ\u0004\bለ\u0005\tည\u0006\nለ\u0007\u000bለ\b\fለ\t", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", O1.class, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new N1();
        }
        if (i11 == 4) {
            return new O0(zzo);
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
        synchronized (N1.class) {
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

    public final String w() {
        return this.zzd;
    }

    public final Z x() {
        return this.zzg;
    }

    public final E y() {
        return this.zzh;
    }

    public final E z() {
        return this.zzk;
    }
}
