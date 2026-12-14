package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.j6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2211j6 extends AbstractC2245n0 {
    private static final C2211j6 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private C2171f6 zze;
    private C2181g6 zzf;

    static {
        C2211j6 c2211j6 = new C2211j6();
        zzg = c2211j6;
        AbstractC2245n0.n(C2211j6.class, c2211j6);
    }

    public static C2211j6 u(byte[] bArr, C2155e0 c2155e0) {
        return (C2211j6) AbstractC2245n0.c(zzg, bArr, c2155e0);
    }

    public static C2201i6 v() {
        return (C2201i6) zzg.i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2211j6();
        }
        if (i11 == 4) {
            return new C2201i6(zzg);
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
        synchronized (C2211j6.class) {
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

    public final C2171f6 s() {
        C2171f6 c2171f6 = this.zze;
        return c2171f6 == null ? C2171f6.G() : c2171f6;
    }

    public final C2181g6 t() {
        C2181g6 c2181g6 = this.zzf;
        return c2181g6 == null ? C2181g6.s() : c2181g6;
    }

    public final /* synthetic */ void w(C2171f6 c2171f6) {
        this.zze = c2171f6;
        this.zzb |= 1;
    }
}
