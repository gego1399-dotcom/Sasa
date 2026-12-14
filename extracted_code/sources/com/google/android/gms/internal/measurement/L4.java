package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class L4 extends AbstractC2245n0 {
    private static final L4 zzi;
    private static volatile O0 zzj;
    private int zzb;
    private InterfaceC2344x0 zze = R0.f29943e;
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        L4 l42 = new L4();
        zzi = l42;
        AbstractC2245n0.n(L4.class, l42);
    }

    public static K4 A(L4 l42) {
        AbstractC2225l0 i10 = zzi.i();
        i10.g(l42);
        return (K4) i10;
    }

    public static K4 z() {
        return (K4) zzi.i();
    }

    public final /* synthetic */ void B(int i10, N4 n42) {
        H();
        this.zze.set(i10, n42);
    }

    public final /* synthetic */ void C(N4 n42) {
        H();
        this.zze.add(n42);
    }

    public final void D(ArrayList arrayList) {
        H();
        AbstractC2225l0.b(arrayList, this.zze);
    }

    public final void E() {
        this.zze = R0.f29943e;
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzg = str;
    }

    public final void H() {
        InterfaceC2344x0 interfaceC2344x0 = this.zze;
        if (((N) interfaceC2344x0).f29837a) {
            return;
        }
        this.zze = AbstractC1704b.f(interfaceC2344x0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzi, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zze", N4.class, "zzf", "zzg", "zzh", W3.f30052j});
        }
        if (i11 == 3) {
            return new L4();
        }
        if (i11 == 4) {
            return new K4(zzi);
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
        synchronized (L4.class) {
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

    public final List s() {
        return this.zze;
    }

    public final int t() {
        return this.zze.size();
    }

    public final N4 u(int i10) {
        return (N4) this.zze.get(i10);
    }

    public final boolean v() {
        return (this.zzb & 1) != 0;
    }

    public final String w() {
        return this.zzf;
    }

    public final boolean x() {
        return (this.zzb & 2) != 0;
    }

    public final String y() {
        return this.zzg;
    }
}
