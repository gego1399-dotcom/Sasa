package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class L6 extends AbstractC2245n0 {
    private static final L6 zzl;
    private static volatile O0 zzm;
    private int zzb;
    private boolean zzf;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private InterfaceC2344x0 zzg = R0.f29943e;

    static {
        L6 l62 = new L6();
        zzl = l62;
        AbstractC2245n0.n(L6.class, l62);
    }

    public static L6 u(InputStream inputStream, C2155e0 c2155e0) {
        L6 l62 = zzl;
        Y j10 = Y.j(4096, inputStream);
        AbstractC2245n0 g8 = l62.g();
        try {
            T0 a2 = Q0.f29935c.a(g8.getClass());
            C2.x xVar = (C2.x) j10.f30083c;
            if (xVar == null) {
                xVar = new C2.x(j10);
            }
            a2.e(g8, xVar, c2155e0);
            a2.d(g8);
            AbstractC2245n0.q(g8);
            return (L6) g8;
        } catch (X0 e10) {
            throw e10.a();
        } catch (C2364z0 e11) {
            if (e11.f30513a) {
                throw new C2364z0(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2364z0) {
                throw ((C2364z0) e12.getCause());
            }
            throw new C2364z0(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C2364z0) {
                throw ((C2364z0) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001a\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", J.f29750a, "zzi", "zzk", "zzj"});
        }
        if (i11 == 3) {
            return new L6();
        }
        if (i11 == 4) {
            return new V3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzm;
        if (o03 != null) {
            return o03;
        }
        synchronized (L6.class) {
            try {
                o02 = zzm;
                if (o02 == null) {
                    o02 = new C2235m0(zzl);
                    zzm = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return this.zzf;
    }
}
