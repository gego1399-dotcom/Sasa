package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.f6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2171f6 extends AbstractC2245n0 {
    private static final InterfaceC2304t0 zzl = new C2215k0(9);
    private static final C2171f6 zzq;
    private static volatile O0 zzr;
    private int zzb;
    private boolean zzf;
    private long zzh;
    private InterfaceC2344x0 zzi;
    private InterfaceC2344x0 zzj;
    private InterfaceC2294s0 zzk;
    private C2191h6 zzm;
    private boolean zzn;
    private boolean zzo;
    private C2151d6 zzp;
    private V zze = V.f30011b;
    private String zzg = "";

    static {
        C2171f6 c2171f6 = new C2171f6();
        zzq = c2171f6;
        AbstractC2245n0.n(C2171f6.class, c2171f6);
    }

    public C2171f6() {
        R0 r02 = R0.f29943e;
        this.zzi = r02;
        this.zzj = r02;
        this.zzk = C2255o0.f30335e;
    }

    public static C2161e6 F() {
        return (C2161e6) zzq.i();
    }

    public static C2171f6 G() {
        return zzq;
    }

    public final boolean A() {
        return (this.zzb & 16) != 0;
    }

    public final C2191h6 B() {
        C2191h6 c2191h6 = this.zzm;
        return c2191h6 == null ? C2191h6.u() : c2191h6;
    }

    public final boolean C() {
        return this.zzn;
    }

    public final boolean D() {
        return this.zzo;
    }

    public final C2151d6 E() {
        C2151d6 c2151d6 = this.zzp;
        return c2151d6 == null ? C2151d6.t() : c2151d6;
    }

    public final /* synthetic */ void H(long j10) {
        this.zzb |= 8;
        this.zzh = j10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzq, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004\nဇ\u0005\u000bဇ\u0006\fဉ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", J.f29750a, "zzm", "zzn", "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new C2171f6();
        }
        if (i11 == 4) {
            return new C2161e6();
        }
        if (i11 == 5) {
            return zzq;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzr;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2171f6.class) {
            try {
                o02 = zzr;
                if (o02 == null) {
                    o02 = new C2235m0(zzq);
                    zzr = o02;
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

    public final V t() {
        return this.zze;
    }

    public final boolean u() {
        return this.zzf;
    }

    public final String v() {
        return this.zzg;
    }

    public final long w() {
        return this.zzh;
    }

    public final InterfaceC2344x0 x() {
        return this.zzi;
    }

    public final InterfaceC2344x0 y() {
        return this.zzj;
    }

    public final List z() {
        return new C2314u0(this.zzk, zzl);
    }
}
