package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class S1 extends T {
    private static final S1 zzk;
    private static volatile InterfaceC2518q0 zzl;
    private int zza;
    private long zzd;
    private long zze;
    private int zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        S1 s12 = new S1();
        zzk = s12;
        T.m(S1.class, s12);
    }

    public static S1 z(byte[] bArr) {
        return (S1) T.q(zzk, bArr);
    }

    public final int A() {
        int i10 = this.zzh;
        int i11 = i10 != 0 ? i10 != 1 ? i10 != 2 ? 0 : 4 : 3 : 2;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final int B() {
        int i10 = this.zzi;
        int i11 = i10 != 0 ? i10 != 1 ? i10 != 2 ? 0 : 4 : 3 : 2;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final int C() {
        int i10 = this.zzj;
        int i11 = i10 != 0 ? i10 != 1 ? i10 != 2 ? 0 : 4 : 3 : 2;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003င\u0002\u0004ဂ\u0003\u0005ဌ\u0004\u0006ဌ\u0005\u0007ဌ\u0006", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new S1();
        }
        if (i11 == 4) {
            return new O0(zzk);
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
        synchronized (S1.class) {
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

    public final long w() {
        return this.zze;
    }

    public final int x() {
        return this.zzf;
    }

    public final long y() {
        return this.zzg;
    }
}
