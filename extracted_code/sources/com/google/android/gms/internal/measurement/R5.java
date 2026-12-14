package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class R5 extends AbstractC2245n0 {
    private static final R5 zzh;
    private static volatile O0 zzi;
    private int zzb;
    private Object zzf;
    private int zze = 0;
    private String zzg = "";

    static {
        R5 r5 = new R5();
        zzh = r5;
        AbstractC2245n0.n(R5.class, r5);
    }

    public static Q5 y() {
        return (Q5) zzh.i();
    }

    public static R5 z() {
        return zzh;
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzg = str;
    }

    public final /* synthetic */ void B(long j10) {
        this.zze = 1;
        this.zzf = Long.valueOf(j10);
    }

    public final /* synthetic */ void C(boolean z5) {
        this.zze = 2;
        this.zzf = Boolean.valueOf(z5);
    }

    public final /* synthetic */ void D(double d7) {
        this.zze = 3;
        this.zzf = Double.valueOf(d7);
    }

    public final /* synthetic */ void E(String str) {
        str.getClass();
        this.zze = 4;
        this.zzf = str;
    }

    public final /* synthetic */ void F(U u) {
        u.getClass();
        this.zze = 5;
        this.zzf = u;
    }

    public final int G() {
        int i10 = this.zze;
        if (i10 == 0) {
            return 6;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        i11 = 5;
                        if (i10 != 5) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"zzf", "zze", "zzb", "zzg"});
        }
        if (i11 == 3) {
            return new R5();
        }
        if (i11 == 4) {
            return new Q5(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzi;
        if (o03 != null) {
            return o03;
        }
        synchronized (R5.class) {
            try {
                o02 = zzi;
                if (o02 == null) {
                    o02 = new C2235m0(zzh);
                    zzi = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final String s() {
        return this.zzg;
    }

    public final long t() {
        if (this.zze == 1) {
            return ((Long) this.zzf).longValue();
        }
        return 0L;
    }

    public final boolean u() {
        if (this.zze == 2) {
            return ((Boolean) this.zzf).booleanValue();
        }
        return false;
    }

    public final double v() {
        if (this.zze == 3) {
            return ((Double) this.zzf).doubleValue();
        }
        return 0.0d;
    }

    public final String w() {
        return this.zze == 4 ? (String) this.zzf : "";
    }

    public final V x() {
        return this.zze == 5 ? (V) this.zzf : V.f30011b;
    }
}
