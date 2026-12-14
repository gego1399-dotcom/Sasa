package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.List;

/* loaded from: classes3.dex */
public final class S3 extends AbstractC2245n0 {
    private static final S3 zzm;
    private static volatile O0 zzn;
    private int zzb;
    private int zze;
    private String zzf = "";
    private InterfaceC2344x0 zzg = R0.f29943e;
    private boolean zzh;
    private X3 zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        S3 s32 = new S3();
        zzm = s32;
        AbstractC2245n0.n(S3.class, s32);
    }

    public static R3 E() {
        return (R3) zzm.i();
    }

    public final boolean A() {
        return this.zzj;
    }

    public final boolean B() {
        return this.zzk;
    }

    public final boolean C() {
        return (this.zzb & 64) != 0;
    }

    public final boolean D() {
        return this.zzl;
    }

    public final /* synthetic */ void F(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void G(int i10, U3 u32) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzg;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzg = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzg.set(i10, u32);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", U3.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new S3();
        }
        if (i11 == 4) {
            return new R3(zzm);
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
        synchronized (S3.class) {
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

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final int t() {
        return this.zze;
    }

    public final String u() {
        return this.zzf;
    }

    public final List v() {
        return this.zzg;
    }

    public final int w() {
        return this.zzg.size();
    }

    public final U3 x(int i10) {
        return (U3) this.zzg.get(i10);
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final X3 z() {
        X3 x32 = this.zzi;
        return x32 == null ? X3.B() : x32;
    }
}
