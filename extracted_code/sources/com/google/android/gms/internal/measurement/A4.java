package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class A4 extends AbstractC2245n0 {
    private static final A4 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        A4 a42 = new A4();
        zzg = a42;
        AbstractC2245n0.n(A4.class, a42);
    }

    public static C2368z4 s() {
        return (C2368z4) zzg.i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", W3.f30050h, "zzf", W3.f30051i});
        }
        if (i11 == 3) {
            return new A4();
        }
        if (i11 == 4) {
            return new C2368z4(zzg);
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
        synchronized (A4.class) {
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

    public final int t() {
        int i10;
        int i11 = this.zze;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                if (i11 != 2) {
                    i10 = 4;
                    if (i11 != 3) {
                        i10 = i11 != 4 ? 0 : 5;
                    }
                } else {
                    i10 = 3;
                }
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final int u() {
        int i10;
        int i11 = this.zzf;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                i10 = i11 != 2 ? 0 : 3;
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final /* synthetic */ void v(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void w(int i10) {
        this.zzf = i10 - 1;
        this.zzb |= 2;
    }
}
