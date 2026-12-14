package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.v4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2328v4 extends AbstractC2245n0 {
    private static final C2328v4 zzl;
    private static volatile O0 zzm;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C2328v4 c2328v4 = new C2328v4();
        zzl = c2328v4;
        AbstractC2245n0.n(C2328v4.class, c2328v4);
    }

    public static C2328v4 A() {
        return zzl;
    }

    public static C2318u4 z() {
        return (C2318u4) zzl.i();
    }

    public final /* synthetic */ void B(boolean z5) {
        this.zzb |= 1;
        this.zze = z5;
    }

    public final /* synthetic */ void C(boolean z5) {
        this.zzb |= 2;
        this.zzf = z5;
    }

    public final /* synthetic */ void D(boolean z5) {
        this.zzb |= 4;
        this.zzg = z5;
    }

    public final /* synthetic */ void E(boolean z5) {
        this.zzb |= 8;
        this.zzh = z5;
    }

    public final /* synthetic */ void F(boolean z5) {
        this.zzb |= 16;
        this.zzi = z5;
    }

    public final /* synthetic */ void G(boolean z5) {
        this.zzb |= 32;
        this.zzj = z5;
    }

    public final /* synthetic */ void H(boolean z5) {
        this.zzb |= 64;
        this.zzk = z5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C2328v4();
        }
        if (i11 == 4) {
            return new C2318u4(zzl);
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
        synchronized (C2328v4.class) {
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

    public final boolean s() {
        return this.zze;
    }

    public final boolean t() {
        return this.zzf;
    }

    public final boolean u() {
        return this.zzg;
    }

    public final boolean v() {
        return this.zzh;
    }

    public final boolean w() {
        return this.zzi;
    }

    public final boolean x() {
        return this.zzj;
    }

    public final boolean y() {
        return this.zzk;
    }
}
