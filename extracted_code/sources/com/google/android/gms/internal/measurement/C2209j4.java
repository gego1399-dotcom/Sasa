package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.j4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2209j4 extends AbstractC2245n0 {
    private static final C2209j4 zzw;
    private static volatile O0 zzx;
    private int zzb;
    private long zze;
    private String zzf = "";
    private int zzg;
    private InterfaceC2344x0 zzh;
    private InterfaceC2344x0 zzi;
    private InterfaceC2344x0 zzj;
    private String zzk;
    private boolean zzl;
    private InterfaceC2344x0 zzm;
    private InterfaceC2344x0 zzn;
    private String zzo;
    private String zzp;
    private C2159e4 zzq;
    private C2229l4 zzr;
    private C2259o4 zzs;
    private C2239m4 zzt;
    private C2219k4 zzu;
    private InterfaceC2294s0 zzv;

    static {
        C2209j4 c2209j4 = new C2209j4();
        zzw = c2209j4;
        AbstractC2245n0.n(C2209j4.class, c2209j4);
    }

    public C2209j4() {
        R0 r02 = R0.f29943e;
        this.zzh = r02;
        this.zzi = r02;
        this.zzj = r02;
        this.zzk = "";
        this.zzm = r02;
        this.zzn = r02;
        this.zzo = "";
        this.zzp = "";
        this.zzv = C2255o0.f30335e;
    }

    public static C2199i4 J() {
        return (C2199i4) zzw.i();
    }

    public static C2209j4 K() {
        return zzw;
    }

    public final InterfaceC2344x0 A() {
        return this.zzm;
    }

    public final int B() {
        return this.zzm.size();
    }

    public final InterfaceC2344x0 C() {
        return this.zzn;
    }

    public final String D() {
        return this.zzo;
    }

    public final boolean E() {
        return (this.zzb & 128) != 0;
    }

    public final C2159e4 F() {
        C2159e4 c2159e4 = this.zzq;
        return c2159e4 == null ? C2159e4.y() : c2159e4;
    }

    public final boolean G() {
        return (this.zzb & 512) != 0;
    }

    public final C2259o4 H() {
        C2259o4 c2259o4 = this.zzs;
        return c2259o4 == null ? C2259o4.u() : c2259o4;
    }

    public final InterfaceC2294s0 I() {
        return this.zzv;
    }

    public final void L(int i10, C2189h4 c2189h4) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzi;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzi = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzi.set(i10, c2189h4);
    }

    public final void M() {
        this.zzj = R0.f29943e;
    }

    public final void N() {
        this.zzm = R0.f29943e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzw, "\u0004\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0006\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b\u0014+", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", C2249n4.class, "zzi", C2189h4.class, "zzj", Q3.class, "zzk", "zzl", "zzm", C2120a5.class, "zzn", C2169f4.class, "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
        }
        if (i11 == 3) {
            return new C2209j4();
        }
        if (i11 == 4) {
            return new C2199i4(zzw);
        }
        if (i11 == 5) {
            return zzw;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzx;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2209j4.class) {
            try {
                o02 = zzx;
                if (o02 == null) {
                    o02 = new C2235m0(zzw);
                    zzx = o02;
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

    public final long t() {
        return this.zze;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final String v() {
        return this.zzf;
    }

    public final InterfaceC2344x0 w() {
        return this.zzh;
    }

    public final int x() {
        return this.zzi.size();
    }

    public final C2189h4 y(int i10) {
        return (C2189h4) this.zzi.get(i10);
    }

    public final List z() {
        return this.zzj;
    }
}
