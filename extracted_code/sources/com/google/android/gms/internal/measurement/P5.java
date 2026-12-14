package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;

/* loaded from: classes3.dex */
public final class P5 extends AbstractC2245n0 {
    private static final P5 zzl;
    private static volatile O0 zzm;
    private int zzb;
    private String zze = "";
    private V zzf = V.f30011b;
    private String zzg = "";
    private InterfaceC2344x0 zzh;
    private InterfaceC2344x0 zzi;
    private boolean zzj;
    private long zzk;

    static {
        P5 p52 = new P5();
        zzl = p52;
        AbstractC2245n0.n(P5.class, p52);
    }

    public P5() {
        R0 r02 = R0.f29943e;
        this.zzh = r02;
        this.zzi = r02;
    }

    public static O5 y() {
        return (O5) zzl.i();
    }

    public final /* synthetic */ void A(U u) {
        u.getClass();
        this.zzb |= 2;
        this.zzf = u;
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final void C(R5 r5) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzh;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzh = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzh.add(r5);
    }

    public final void D(String str) {
        str.getClass();
        InterfaceC2344x0 interfaceC2344x0 = this.zzi;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzi = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzi.add(str);
    }

    public final /* synthetic */ void E(boolean z5) {
        this.zzb |= 8;
        this.zzj = z5;
    }

    public final /* synthetic */ void F(long j10) {
        this.zzb |= 16;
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
            return new S0(zzl, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"zzb", "zzg", "zze", "zzf", "zzh", R5.class, "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new P5();
        }
        if (i11 == 4) {
            return new O5(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzm;
        if (o03 != null) {
            return o03;
        }
        synchronized (P5.class) {
            try {
                o02 = zzm;
                if (o02 == null) {
                    o02 = new C2235m0(zzl);
                    zzm = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return (this.zzb & 2) != 0;
    }

    public final V u() {
        return this.zzf;
    }

    public final String v() {
        return this.zzg;
    }

    public final InterfaceC2344x0 w() {
        return this.zzh;
    }

    public final long x() {
        return this.zzk;
    }

    public final /* synthetic */ void z(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }
}
