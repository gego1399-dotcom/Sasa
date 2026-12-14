package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;

/* renamed from: com.google.android.gms.internal.measurement.e7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2162e7 extends AbstractC2245n0 {
    private static final C2162e7 zzj;
    private static volatile O0 zzk;
    private int zzb;
    private long zzh;
    private String zze = "";
    private V zzf = V.f30011b;
    private String zzg = "";
    private InterfaceC2344x0 zzi = R0.f29943e;

    static {
        C2162e7 c2162e7 = new C2162e7();
        zzj = c2162e7;
        AbstractC2245n0.n(C2162e7.class, c2162e7);
    }

    public static C2152d7 y() {
        return (C2152d7) zzj.i();
    }

    public static C2162e7 z() {
        return zzj;
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void B(V v10) {
        v10.getClass();
        this.zzb |= 2;
        this.zzf = v10;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void D(long j10) {
        this.zzb |= 8;
        this.zzh = j10;
    }

    public final void E(C2182g7 c2182g7) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzi;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzi = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zzi.add(c2182g7);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", C2182g7.class});
        }
        if (i11 == 3) {
            return new C2162e7();
        }
        if (i11 == 4) {
            return new C2152d7();
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzk;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2162e7.class) {
            try {
                o02 = zzk;
                if (o02 == null) {
                    o02 = new C2235m0(zzj);
                    zzk = o02;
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

    public final V t() {
        return this.zzf;
    }

    public final String u() {
        return this.zzg;
    }

    public final long v() {
        return this.zzh;
    }

    public final InterfaceC2344x0 w() {
        return this.zzi;
    }

    public final int x() {
        return this.zzi.size();
    }
}
