package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes3.dex */
public final class I6 extends AbstractC2245n0 {
    private static final I6 zze;
    private static volatile O0 zzf;
    private InterfaceC2344x0 zzb = R0.f29943e;

    static {
        I6 i62 = new I6();
        zze = i62;
        AbstractC2245n0.n(I6.class, i62);
    }

    public static I6 t(byte[] bArr, C2155e0 c2155e0) {
        return (I6) AbstractC2245n0.c(zze, bArr, c2155e0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new I6();
        }
        if (i11 == 4) {
            return new V3(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzf;
        if (o03 != null) {
            return o03;
        }
        synchronized (I6.class) {
            try {
                o02 = zzf;
                if (o02 == null) {
                    o02 = new C2235m0(zze);
                    zzf = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final List s() {
        return this.zzb;
    }
}
