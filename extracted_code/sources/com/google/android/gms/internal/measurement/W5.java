package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class W5 extends AbstractC2245n0 {
    private static final W5 zzj;
    private static volatile O0 zzk;
    private int zzb;
    private long zzh;
    private G0 zzi = G0.f29670b;
    private String zze = "";
    private V zzf = V.f30011b;
    private String zzg = "";

    static {
        W5 w52 = new W5();
        zzj = w52;
        AbstractC2245n0.n(W5.class, w52);
    }

    public static W5 y(Y y6, C2155e0 c2155e0) {
        AbstractC2245n0 g8 = zzj.g();
        try {
            T0 a2 = Q0.f29935c.a(g8.getClass());
            C2.x xVar = (C2.x) y6.f30083c;
            if (xVar == null) {
                xVar = new C2.x(y6);
            }
            a2.e(g8, xVar, c2155e0);
            a2.d(g8);
            AbstractC2245n0.q(g8);
            return (W5) g8;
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

    public static W5 z() {
        return zzj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", V5.f30022a});
        }
        if (i11 == 3) {
            return new W5();
        }
        if (i11 == 4) {
            return new V3(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzk;
        if (o03 != null) {
            return o03;
        }
        synchronized (W5.class) {
            try {
                o02 = zzk;
                if (o02 == null) {
                    o02 = new C2235m0(zzj);
                    zzk = o02;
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

    public final V t() {
        return this.zzf;
    }

    public final String u() {
        return this.zzg;
    }

    public final long v() {
        return this.zzh;
    }

    public final int w() {
        return this.zzi.size();
    }

    public final Map x() {
        return Collections.unmodifiableMap(this.zzi);
    }
}
