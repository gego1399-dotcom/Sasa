package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class U3 extends AbstractC2245n0 {
    private static final U3 zzi;
    private static volatile O0 zzj;
    private int zzb;
    private C2119a4 zze;
    private X3 zzf;
    private boolean zzg;
    private String zzh = "";

    static {
        U3 u32 = new U3();
        zzi = u32;
        AbstractC2245n0.n(U3.class, u32);
    }

    public static U3 A() {
        return zzi;
    }

    public final /* synthetic */ void B(String str) {
        this.zzb |= 8;
        this.zzh = str;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new U3();
        }
        if (i11 == 4) {
            return new T3(zzi);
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
        synchronized (U3.class) {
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

    public final C2119a4 t() {
        C2119a4 c2119a4 = this.zze;
        return c2119a4 == null ? C2119a4.z() : c2119a4;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final X3 v() {
        X3 x32 = this.zzf;
        return x32 == null ? X3.B() : x32;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final String z() {
        return this.zzh;
    }
}
