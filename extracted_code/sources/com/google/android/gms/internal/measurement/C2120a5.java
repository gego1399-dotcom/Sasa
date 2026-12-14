package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.a5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2120a5 extends AbstractC2245n0 {
    private static final C2120a5 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private InterfaceC2344x0 zze = R0.f29943e;
    private Y4 zzf;

    static {
        C2120a5 c2120a5 = new C2120a5();
        zzg = c2120a5;
        AbstractC2245n0.n(C2120a5.class, c2120a5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zze", C2130b5.class, "zzf"});
        }
        if (i11 == 3) {
            return new C2120a5();
        }
        if (i11 == 4) {
            return new V3(zzg);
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
        synchronized (C2120a5.class) {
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

    public final List s() {
        return this.zze;
    }

    public final Y4 t() {
        Y4 y42 = this.zzf;
        return y42 == null ? Y4.u() : y42;
    }
}
