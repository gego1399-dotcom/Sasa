package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2298s4 extends AbstractC2245n0 {
    private static final C2298s4 zzp;
    private static volatile O0 zzq;
    private int zzb;
    private String zze;
    private String zzf;
    private String zzg;
    private long zzh;
    private String zzi;
    private String zzj;
    private String zzk;
    private long zzl;
    private G0 zzm;
    private G0 zzn;
    private String zzo;

    static {
        C2298s4 c2298s4 = new C2298s4();
        zzp = c2298s4;
        AbstractC2245n0.n(C2298s4.class, c2298s4);
    }

    public C2298s4() {
        G0 g02 = G0.f29670b;
        this.zzm = g02;
        this.zzn = g02;
        this.zze = "";
        this.zzf = "";
        this.zzg = "";
        this.zzi = "";
        this.zzj = "";
        this.zzk = "";
        this.zzo = "";
    }

    public static C2269p4 X() {
        return (C2269p4) zzp.i();
    }

    public static C2298s4 Y() {
        return zzp;
    }

    public final /* synthetic */ void A(long j10) {
        this.zzb |= 128;
        this.zzl = j10;
    }

    public final G0 B() {
        G0 g02 = this.zzm;
        if (!g02.f29671a) {
            this.zzm = g02.c();
        }
        return this.zzm;
    }

    public final G0 C() {
        G0 g02 = this.zzn;
        if (!g02.f29671a) {
            this.zzn = g02.c();
        }
        return this.zzn;
    }

    public final /* synthetic */ void D(String str) {
        this.zzb |= 256;
        this.zzo = str;
    }

    public final /* synthetic */ void E() {
        this.zzb &= -257;
        this.zzo = zzp.zzo;
    }

    public final boolean F() {
        return (this.zzb & 1) != 0;
    }

    public final String G() {
        return this.zze;
    }

    public final boolean H() {
        return (this.zzb & 2) != 0;
    }

    public final String I() {
        return this.zzf;
    }

    public final boolean J() {
        return (this.zzb & 4) != 0;
    }

    public final String K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zzb & 8) != 0;
    }

    public final long M() {
        return this.zzh;
    }

    public final boolean N() {
        return (this.zzb & 16) != 0;
    }

    public final String O() {
        return this.zzi;
    }

    public final boolean P() {
        return (this.zzb & 32) != 0;
    }

    public final String Q() {
        return this.zzj;
    }

    public final boolean R() {
        return (this.zzb & 64) != 0;
    }

    public final String S() {
        return this.zzk;
    }

    public final boolean T() {
        return (this.zzb & 128) != 0;
    }

    public final long U() {
        return this.zzl;
    }

    public final boolean V() {
        return (this.zzb & 256) != 0;
    }

    public final String W() {
        return this.zzo;
    }

    public final /* synthetic */ void Z(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void a0() {
        this.zzb &= -2;
        this.zze = zzp.zze;
    }

    public final /* synthetic */ void b0(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void c0() {
        this.zzb &= -3;
        this.zzf = zzp.zzf;
    }

    public final /* synthetic */ void d0(String str) {
        this.zzb |= 4;
        this.zzg = str;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzp, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2\u000bဈ\b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", AbstractC2279q4.f30378a, "zzn", AbstractC2288r4.f30403a, "zzo"});
        }
        if (i11 == 3) {
            return new C2298s4();
        }
        if (i11 == 4) {
            return new C2269p4(zzp);
        }
        if (i11 == 5) {
            return zzp;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzq;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2298s4.class) {
            try {
                o02 = zzq;
                if (o02 == null) {
                    o02 = new C2235m0(zzp);
                    zzq = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final /* synthetic */ void s() {
        this.zzb &= -5;
        this.zzg = zzp.zzg;
    }

    public final /* synthetic */ void t(long j10) {
        this.zzb |= 8;
        this.zzh = j10;
    }

    public final /* synthetic */ void u(String str) {
        this.zzb |= 16;
        this.zzi = str;
    }

    public final /* synthetic */ void v() {
        this.zzb &= -17;
        this.zzi = zzp.zzi;
    }

    public final /* synthetic */ void w(String str) {
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void x() {
        this.zzb &= -33;
        this.zzj = zzp.zzj;
    }

    public final /* synthetic */ void y(String str) {
        this.zzb |= 64;
        this.zzk = str;
    }

    public final /* synthetic */ void z() {
        this.zzb &= -65;
        this.zzk = zzp.zzk;
    }
}
