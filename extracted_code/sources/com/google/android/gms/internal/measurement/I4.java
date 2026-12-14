package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class I4 extends AbstractC2245n0 {
    private static final I4 zzk;
    private static volatile O0 zzl;
    private int zzb;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = "";
    private String zzf = "";
    private InterfaceC2344x0 zzj = R0.f29943e;

    static {
        I4 i42 = new I4();
        zzk = i42;
        AbstractC2245n0.n(I4.class, i42);
    }

    public static H4 E() {
        return (H4) zzk.i();
    }

    public final boolean A() {
        return (this.zzb & 16) != 0;
    }

    public final double B() {
        return this.zzi;
    }

    public final InterfaceC2344x0 C() {
        return this.zzj;
    }

    public final int D() {
        return this.zzj.size();
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void H() {
        this.zzb &= -3;
        this.zzf = zzk.zzf;
    }

    public final /* synthetic */ void I(long j10) {
        this.zzb |= 4;
        this.zzg = j10;
    }

    public final /* synthetic */ void J() {
        this.zzb &= -5;
        this.zzg = 0L;
    }

    public final /* synthetic */ void K(double d7) {
        this.zzb |= 16;
        this.zzi = d7;
    }

    public final /* synthetic */ void L() {
        this.zzb &= -17;
        this.zzi = 0.0d;
    }

    public final void M(I4 i42) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzj;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzj = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzj.add(i42);
    }

    public final void N(ArrayList arrayList) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzj;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzj = AbstractC1704b.f(interfaceC2344x0);
        }
        AbstractC2225l0.b(arrayList, this.zzj);
    }

    public final void O() {
        this.zzj = R0.f29943e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", I4.class});
        }
        if (i11 == 3) {
            return new I4();
        }
        if (i11 == 4) {
            return new H4(zzk);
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
        synchronized (I4.class) {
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

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final String t() {
        return this.zze;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final String v() {
        return this.zzf;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final long x() {
        return this.zzg;
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final float z() {
        return this.zzh;
    }
}
