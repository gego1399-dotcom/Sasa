package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class Q4 extends AbstractC2245n0 {
    private static final Q4 zzh;
    private static volatile O0 zzi;
    private InterfaceC2334w0 zzb = D0.s();
    private InterfaceC2334w0 zze = D0.s();
    private InterfaceC2344x0 zzf;
    private InterfaceC2344x0 zzg;

    static {
        Q4 q42 = new Q4();
        zzh = q42;
        AbstractC2245n0.n(Q4.class, q42);
    }

    public Q4() {
        R0 r02 = R0.f29943e;
        this.zzf = r02;
        this.zzg = r02;
    }

    public static P4 A() {
        return (P4) zzh.i();
    }

    public static Q4 B() {
        return zzh;
    }

    public final void C(Iterable iterable) {
        List list = this.zzb;
        if (!((N) list).f29837a) {
            int size = list.size();
            this.zzb = ((D0) list).h(size + size);
        }
        AbstractC2225l0.b(iterable, this.zzb);
    }

    public final void D() {
        this.zzb = D0.s();
    }

    public final void E(List list) {
        List list2 = this.zze;
        if (!((N) list2).f29837a) {
            int size = list2.size();
            this.zze = ((D0) list2).h(size + size);
        }
        AbstractC2225l0.b(list, this.zze);
    }

    public final void F() {
        this.zze = D0.s();
    }

    public final void G(ArrayList arrayList) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzf;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzf = AbstractC1704b.f(interfaceC2344x0);
        }
        AbstractC2225l0.b(arrayList, this.zzf);
    }

    public final void H() {
        this.zzf = R0.f29943e;
    }

    public final void I(Iterable iterable) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzg;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzg = AbstractC1704b.f(interfaceC2344x0);
        }
        AbstractC2225l0.b(iterable, this.zzg);
    }

    public final void J() {
        this.zzg = R0.f29943e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zze", "zzf", D4.class, "zzg", S4.class});
        }
        if (i11 == 3) {
            return new Q4();
        }
        if (i11 == 4) {
            return new P4(zzh);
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
        synchronized (Q4.class) {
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

    public final List s() {
        return this.zzb;
    }

    public final int t() {
        return this.zzb.size();
    }

    public final List u() {
        return this.zze;
    }

    public final int v() {
        return this.zze.size();
    }

    public final InterfaceC2344x0 w() {
        return this.zzf;
    }

    public final int x() {
        return this.zzf.size();
    }

    public final InterfaceC2344x0 y() {
        return this.zzg;
    }

    public final int z() {
        return this.zzg.size();
    }
}
