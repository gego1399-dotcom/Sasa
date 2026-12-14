package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes3.dex */
public final class Y4 extends AbstractC2245n0 {
    private static final Y4 zze;
    private static volatile O0 zzf;
    private InterfaceC2344x0 zzb = R0.f29943e;

    static {
        Y4 y42 = new Y4();
        zze = y42;
        AbstractC2245n0.n(Y4.class, y42);
    }

    public static Y4 u() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", Z4.class});
        }
        if (i11 == 3) {
            return new Y4();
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
        synchronized (Y4.class) {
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

    public final int t() {
        return this.zzb.size();
    }
}
