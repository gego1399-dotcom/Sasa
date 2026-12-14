package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2159e4 extends AbstractC2245n0 {
    private static final C2159e4 zzj;
    private static volatile O0 zzk;
    private int zzb;
    private InterfaceC2344x0 zze;
    private InterfaceC2344x0 zzf;
    private InterfaceC2344x0 zzg;
    private boolean zzh;
    private InterfaceC2344x0 zzi;

    static {
        C2159e4 c2159e4 = new C2159e4();
        zzj = c2159e4;
        AbstractC2245n0.n(C2159e4.class, c2159e4);
    }

    public C2159e4() {
        R0 r02 = R0.f29943e;
        this.zze = r02;
        this.zzf = r02;
        this.zzg = r02;
        this.zzi = r02;
    }

    public static C2159e4 y() {
        return zzj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zze", C2129b4.class, "zzf", C2139c4.class, "zzg", C2149d4.class, "zzh", "zzi", C2129b4.class});
        }
        if (i11 == 3) {
            return new C2159e4();
        }
        if (i11 == 4) {
            return new V3(zzj);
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
        synchronized (C2159e4.class) {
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

    public final List s() {
        return this.zze;
    }

    public final List t() {
        return this.zzf;
    }

    public final List u() {
        return this.zzg;
    }

    public final boolean v() {
        return (this.zzb & 1) != 0;
    }

    public final boolean w() {
        return this.zzh;
    }

    public final InterfaceC2344x0 x() {
        return this.zzi;
    }
}
