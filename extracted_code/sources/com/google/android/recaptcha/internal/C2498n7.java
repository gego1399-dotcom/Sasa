package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.n7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2498n7 extends T {
    private static final C2498n7 zze;
    private static volatile InterfaceC2518q0 zzf;
    private int zza;
    private Z zzd = C2544t0.f32650e;

    static {
        C2498n7 c2498n7 = new C2498n7();
        zze = c2498n7;
        T.m(C2498n7.class, c2498n7);
    }

    public static C2498n7 A(byte[] bArr, M m) {
        T s6 = T.s(zze, bArr, bArr.length, m);
        T.t(s6);
        return (C2498n7) s6;
    }

    public static C2462j7 B() {
        return (C2462j7) zze.i();
    }

    public final /* synthetic */ void C(int i10) {
        this.zza = i10;
    }

    public final void D(C2489m7 c2489m7) {
        Z z5 = this.zzd;
        if (!((AbstractC2561v) z5).f32686a) {
            int size = z5.size();
            this.zzd = z5.h(size + size);
        }
        this.zzd.add(c2489m7);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzd", C2489m7.class});
        }
        if (i11 == 3) {
            return new C2498n7();
        }
        if (i11 == 4) {
            return new C2462j7(zze);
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
        synchronized (C2498n7.class) {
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

    public final int w() {
        return this.zza;
    }

    public final Z x() {
        return this.zzd;
    }

    public final int y() {
        return this.zzd.size();
    }

    public final C2489m7 z(int i10) {
        return (C2489m7) this.zzd.get(i10);
    }
}
