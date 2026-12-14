package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.x4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2348x4 extends AbstractC2245n0 {
    private static final C2348x4 zzi;
    private static volatile O0 zzj;
    private int zzb;
    private int zze;
    private Q4 zzf;
    private Q4 zzg;
    private boolean zzh;

    static {
        C2348x4 c2348x4 = new C2348x4();
        zzi = c2348x4;
        AbstractC2245n0.n(C2348x4.class, c2348x4);
    }

    public static C2338w4 z() {
        return (C2338w4) zzi.i();
    }

    public final /* synthetic */ void A(int i10) {
        this.zzb |= 1;
        this.zze = i10;
    }

    public final /* synthetic */ void B(Q4 q42) {
        this.zzf = q42;
        this.zzb |= 2;
    }

    public final /* synthetic */ void C(Q4 q42) {
        this.zzg = q42;
        this.zzb |= 4;
    }

    public final /* synthetic */ void D(boolean z5) {
        this.zzb |= 8;
        this.zzh = z5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C2348x4();
        }
        if (i11 == 4) {
            return new C2338w4(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzj;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2348x4.class) {
            try {
                o02 = zzj;
                if (o02 == null) {
                    o02 = new C2235m0(zzi);
                    zzj = o02;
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

    public final Q4 u() {
        Q4 q42 = this.zzf;
        return q42 == null ? Q4.B() : q42;
    }

    public final boolean v() {
        return (this.zzb & 4) != 0;
    }

    public final Q4 w() {
        Q4 q42 = this.zzg;
        return q42 == null ? Q4.B() : q42;
    }

    public final boolean x() {
        return (this.zzb & 8) != 0;
    }

    public final boolean y() {
        return this.zzh;
    }
}
