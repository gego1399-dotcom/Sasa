package com.google.android.recaptcha.internal;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class X1 extends T {
    private static final X1 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private int zza;
    private String zzd = "";
    private Z zze = C2544t0.f32650e;

    static {
        X1 x12 = new X1();
        zzf = x12;
        T.m(X1.class, x12);
    }

    public static X1 x(C c2) {
        return (X1) T.o(zzf, c2);
    }

    public static X1 y(byte[] bArr) {
        return (X1) T.q(zzf, bArr);
    }

    public static W1 z() {
        return (W1) zzf.i();
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zza |= 1;
        this.zzd = str;
    }

    public final void B(V1 v12) {
        Z z5 = this.zze;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zze = z5.h(size + size);
        }
        this.zze.add(v12);
    }

    public final void C(ArrayList arrayList) {
        Z z5 = this.zze;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zze = z5.h(size + size);
        }
        AbstractC2552u.f(arrayList, this.zze);
    }

    public final void D() {
        this.zze = C2544t0.f32650e;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zza", "zze", V1.class, "zzd"});
        }
        if (i11 == 3) {
            return new X1();
        }
        if (i11 == 4) {
            return new W1(zzf);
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
        synchronized (X1.class) {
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

    public final Z w() {
        return this.zze;
    }
}
