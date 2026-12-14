package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.m7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2489m7 extends T {
    private static final C2489m7 zzh;
    private static volatile InterfaceC2518q0 zzi;
    private int zza;
    private C2444h7 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        C2489m7 c2489m7 = new C2489m7();
        zzh = c2489m7;
        T.m(C2489m7.class, c2489m7);
    }

    public static C2480l7 z() {
        return (C2480l7) zzh.i();
    }

    public final /* synthetic */ void A(C2444h7 c2444h7) {
        this.zzd = c2444h7;
        this.zza |= 1;
    }

    public final /* synthetic */ void B(int i10) {
        this.zzf = i10;
    }

    public final int C() {
        int i10 = this.zze;
        int i11 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final int D() {
        int i10 = this.zzg;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 != 2) {
                i11 = 5;
                if (i10 != 3) {
                    i11 = i10 != 4 ? i10 != 5 ? 0 : 7 : 6;
                }
            } else {
                i11 = 4;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final void E(int i10) {
        if (i10 != 1) {
            this.zze = i10 - 2;
        } else {
            AbstractC2374a0.a();
            throw null;
        }
    }

    public final void F(int i10) {
        if (i10 != 1) {
            this.zzg = i10 - 2;
        } else {
            AbstractC2374a0.a();
            throw null;
        }
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzh, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2489m7();
        }
        if (i11 == 4) {
            return new C2480l7(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzi;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2489m7.class) {
            try {
                interfaceC2518q0 = zzi;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzh);
                    zzi = interfaceC2518q0;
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

    public final C2444h7 x() {
        C2444h7 c2444h7 = this.zzd;
        return c2444h7 == null ? C2444h7.z() : c2444h7;
    }

    public final int y() {
        return this.zzf;
    }
}
