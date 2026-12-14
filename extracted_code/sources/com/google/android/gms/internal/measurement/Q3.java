package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.List;

/* loaded from: classes3.dex */
public final class Q3 extends AbstractC2245n0 {
    private static final Q3 zzj;
    private static volatile O0 zzk;
    private int zzb;
    private int zze;
    private InterfaceC2344x0 zzf;
    private InterfaceC2344x0 zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        Q3 q32 = new Q3();
        zzj = q32;
        AbstractC2245n0.n(Q3.class, q32);
    }

    public Q3() {
        R0 r02 = R0.f29943e;
        this.zzf = r02;
        this.zzg = r02;
    }

    public final void A(int i10, Z3 z32) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzf;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzf = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzf.set(i10, z32);
    }

    public final void B(int i10, S3 s32) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzg;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzg = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzg.set(i10, s32);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zze", "zzf", Z3.class, "zzg", S3.class, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new Q3();
        }
        if (i11 == 4) {
            return new P3(zzj);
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
        synchronized (Q3.class) {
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

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final int t() {
        return this.zze;
    }

    public final List u() {
        return this.zzf;
    }

    public final int v() {
        return this.zzf.size();
    }

    public final Z3 w(int i10) {
        return (Z3) this.zzf.get(i10);
    }

    public final InterfaceC2344x0 x() {
        return this.zzg;
    }

    public final int y() {
        return this.zzg.size();
    }

    public final S3 z(int i10) {
        return (S3) this.zzg.get(i10);
    }
}
