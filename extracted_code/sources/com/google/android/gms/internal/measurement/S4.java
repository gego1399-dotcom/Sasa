package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes3.dex */
public final class S4 extends AbstractC2245n0 {
    private static final S4 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private int zze;
    private InterfaceC2334w0 zzf = D0.s();

    static {
        S4 s42 = new S4();
        zzg = s42;
        AbstractC2245n0.n(S4.class, s42);
    }

    public static R4 x() {
        return (R4) zzg.i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new S4();
        }
        if (i11 == 4) {
            return new R4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzh;
        if (o03 != null) {
            return o03;
        }
        synchronized (S4.class) {
            try {
                o02 = zzh;
                if (o02 == null) {
                    o02 = new C2235m0(zzg);
                    zzh = o02;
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

    public final long w(int i10) {
        return ((D0) this.zzf).n(i10);
    }

    public final /* synthetic */ void y(int i10) {
        this.zzb |= 1;
        this.zze = i10;
    }

    public final void z(List list) {
        List list2 = this.zzf;
        if (!((N) list2).f29837a) {
            int size = list2.size();
            this.zzf = ((D0) list2).h(size + size);
        }
        AbstractC2225l0.b(list, this.zzf);
    }
}
