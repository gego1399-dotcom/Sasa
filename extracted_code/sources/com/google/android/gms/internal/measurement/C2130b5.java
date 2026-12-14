package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.b5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2130b5 extends AbstractC2245n0 {
    private static final C2130b5 zzk;
    private static volatile O0 zzl;
    private int zzb;
    private int zze;
    private InterfaceC2344x0 zzf = R0.f29943e;
    private String zzg = "";
    private String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        C2130b5 c2130b5 = new C2130b5();
        zzk = c2130b5;
        AbstractC2245n0.n(C2130b5.class, c2130b5);
    }

    public final int A() {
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

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zze", W3.f30055o, "zzf", C2130b5.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C2130b5();
        }
        if (i11 == 4) {
            return new V3(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzl;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2130b5.class) {
            try {
                o02 = zzl;
                if (o02 == null) {
                    o02 = new C2235m0(zzk);
                    zzl = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final List s() {
        return this.zzf;
    }

    public final String t() {
        return this.zzg;
    }

    public final boolean u() {
        return (this.zzb & 4) != 0;
    }

    public final String v() {
        return this.zzh;
    }

    public final boolean w() {
        return (this.zzb & 8) != 0;
    }

    public final boolean x() {
        return this.zzi;
    }

    public final boolean y() {
        return (this.zzb & 16) != 0;
    }

    public final double z() {
        return this.zzj;
    }
}
