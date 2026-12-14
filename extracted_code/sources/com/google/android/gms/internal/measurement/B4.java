package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class B4 extends AbstractC2245n0 {
    private static final B4 zze;
    private static volatile O0 zzf;
    private InterfaceC2344x0 zzb = R0.f29943e;

    static {
        B4 b42 = new B4();
        zze = b42;
        AbstractC2245n0.n(B4.class, b42);
    }

    public static C2358y4 t() {
        return (C2358y4) zze.i();
    }

    public static B4 u() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", A4.class});
        }
        if (i11 == 3) {
            return new B4();
        }
        if (i11 == 4) {
            return new C2358y4(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzf;
        if (o03 != null) {
            return o03;
        }
        synchronized (B4.class) {
            try {
                o02 = zzf;
                if (o02 == null) {
                    o02 = new C2235m0(zze);
                    zzf = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final List s() {
        return this.zzb;
    }

    public final void v(ArrayList arrayList) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzb;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzb = AbstractC1704b.f(interfaceC2344x0);
        }
        AbstractC2225l0.b(arrayList, this.zzb);
    }
}
