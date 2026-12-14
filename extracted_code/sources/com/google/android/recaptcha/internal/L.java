package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class L extends T {
    private static final L zze;
    private static volatile InterfaceC2518q0 zzf;
    private long zza;
    private int zzd;

    static {
        L l10 = new L();
        zze = l10;
        T.m(L.class, l10);
    }

    public static K y() {
        return (K) zze.i();
    }

    public static L z() {
        return zze;
    }

    public final /* synthetic */ void A(long j10) {
        this.zza = j10;
    }

    public final /* synthetic */ void B(int i10) {
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zza", "zzd"});
        }
        if (i11 == 3) {
            return new L();
        }
        if (i11 == 4) {
            return new K(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzf;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (L.class) {
            try {
                interfaceC2518q0 = zzf;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zze);
                    zzf = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final long w() {
        return this.zza;
    }

    public final int x() {
        return this.zzd;
    }
}
