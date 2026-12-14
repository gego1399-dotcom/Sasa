package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.List;

/* loaded from: classes3.dex */
public final class F4 extends AbstractC2245n0 {
    private static final F4 zzm;
    private static volatile O0 zzn;
    private int zzb;
    private InterfaceC2344x0 zze = R0.f29943e;
    private String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    static {
        F4 f42 = new F4();
        zzm = f42;
        AbstractC2245n0.n(F4.class, f42);
    }

    public static E4 I() {
        return (E4) zzm.i();
    }

    public final boolean A() {
        return (this.zzb & 4) != 0;
    }

    public final long B() {
        return this.zzh;
    }

    public final boolean C() {
        return (this.zzb & 8) != 0;
    }

    public final int D() {
        return this.zzi;
    }

    public final boolean E() {
        return (this.zzb & 32) != 0;
    }

    public final long F() {
        return this.zzk;
    }

    public final boolean G() {
        return (this.zzb & 64) != 0;
    }

    public final long H() {
        return this.zzl;
    }

    public final /* synthetic */ void J(int i10, I4 i42) {
        t();
        this.zze.set(i10, i42);
    }

    public final /* synthetic */ void K(I4 i42) {
        i42.getClass();
        t();
        this.zze.add(i42);
    }

    public final void L(Iterable iterable) {
        t();
        AbstractC2225l0.b(iterable, this.zze);
    }

    public final void M() {
        this.zze = R0.f29943e;
    }

    public final /* synthetic */ void N(int i10) {
        t();
        this.zze.remove(i10);
    }

    public final /* synthetic */ void O(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void P(long j10) {
        this.zzb |= 2;
        this.zzg = j10;
    }

    public final /* synthetic */ void Q(long j10) {
        this.zzb |= 4;
        this.zzh = j10;
    }

    public final /* synthetic */ void R(long j10) {
        this.zzb |= 16;
        this.zzj = j10;
    }

    public final /* synthetic */ void S(long j10) {
        this.zzb |= 32;
        this.zzk = j10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zze", I4.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new F4();
        }
        if (i11 == 4) {
            return new E4(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzn;
        if (o03 != null) {
            return o03;
        }
        synchronized (F4.class) {
            try {
                o02 = zzn;
                if (o02 == null) {
                    o02 = new C2235m0(zzm);
                    zzn = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final /* synthetic */ void s(long j10) {
        this.zzb |= 64;
        this.zzl = j10;
    }

    public final void t() {
        InterfaceC2344x0 interfaceC2344x0 = this.zze;
        if (((N) interfaceC2344x0).f29837a) {
            return;
        }
        this.zze = AbstractC1704b.f(interfaceC2344x0);
    }

    public final List u() {
        return this.zze;
    }

    public final int v() {
        return this.zze.size();
    }

    public final I4 w(int i10) {
        return (I4) this.zze.get(i10);
    }

    public final String x() {
        return this.zzf;
    }

    public final boolean y() {
        return (this.zzb & 2) != 0;
    }

    public final long z() {
        return this.zzg;
    }
}
