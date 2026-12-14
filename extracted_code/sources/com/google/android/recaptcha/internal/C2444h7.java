package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.h7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2444h7 extends T {
    private static final C2444h7 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private String zza = "";
    private E zzd = E.f31594b;
    private int zze;

    static {
        C2444h7 c2444h7 = new C2444h7();
        zzf = c2444h7;
        T.m(C2444h7.class, c2444h7);
    }

    public static C2435g7 y() {
        return (C2435g7) zzf.i();
    }

    public static C2444h7 z() {
        return zzf;
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zza = str;
    }

    public final /* synthetic */ void B(E e10) {
        e10.getClass();
        this.zzd = e10;
    }

    public final int C() {
        int i10 = this.zze;
        int i11 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? 0 : 6 : 5 : 4 : 3 : 2;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    public final /* synthetic */ void D(int i10) {
        this.zze = i10 - 2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zza", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2444h7();
        }
        if (i11 == 4) {
            return new C2435g7(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzg;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2444h7.class) {
            try {
                interfaceC2518q0 = zzg;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzf);
                    zzg = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final String w() {
        return this.zza;
    }

    public final E x() {
        return this.zzd;
    }
}
