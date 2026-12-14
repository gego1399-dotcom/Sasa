package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2182g7 extends AbstractC2245n0 {
    private static final C2182g7 zzh;
    private static volatile O0 zzi;
    private int zzb;
    private Object zzf;
    private int zze = 0;
    private String zzg = "";

    static {
        C2182g7 c2182g7 = new C2182g7();
        zzh = c2182g7;
        AbstractC2245n0.n(C2182g7.class, c2182g7);
    }

    public static C2172f7 y() {
        return (C2172f7) zzh.i();
    }

    public final /* synthetic */ void A(long j10) {
        this.zze = 2;
        this.zzf = Long.valueOf(j10);
    }

    public final /* synthetic */ void B(boolean z5) {
        this.zze = 3;
        this.zzf = Boolean.valueOf(z5);
    }

    public final /* synthetic */ void C(double d7) {
        this.zze = 4;
        this.zzf = Double.valueOf(d7);
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zze = 5;
        this.zzf = str;
    }

    public final /* synthetic */ void E(V v10) {
        v10.getClass();
        this.zze = 6;
        this.zzf = v10;
    }

    public final int F() {
        int i10 = this.zze;
        if (i10 == 0) {
            return 6;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 != 5) {
            return i10 != 6 ? 0 : 5;
        }
        return 4;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u00025\u0000\u0003:\u0000\u00043\u0000\u0005;\u0000\u0006=\u0000", new Object[]{"zzf", "zze", "zzb", "zzg"});
        }
        if (i11 == 3) {
            return new C2182g7();
        }
        if (i11 == 4) {
            return new C2172f7(zzh);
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
        synchronized (C2182g7.class) {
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
        if (this.zze == 2) {
            return ((Long) this.zzf).longValue();
        }
        return 0L;
    }

    public final boolean u() {
        if (this.zze == 3) {
            return ((Boolean) this.zzf).booleanValue();
        }
        return false;
    }

    public final double v() {
        if (this.zze == 4) {
            return ((Double) this.zzf).doubleValue();
        }
        return 0.0d;
    }

    public final String w() {
        return this.zze == 5 ? (String) this.zzf : "";
    }

    public final V x() {
        return this.zze == 6 ? (V) this.zzf : V.f30011b;
    }

    public final /* synthetic */ void z(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzg = str;
    }
}
