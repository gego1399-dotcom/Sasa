package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.a4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2119a4 extends AbstractC2245n0 {
    private static final C2119a4 zzi;
    private static volatile O0 zzj;
    private int zzb;
    private int zze;
    private boolean zzg;
    private String zzf = "";
    private InterfaceC2344x0 zzh = R0.f29943e;

    static {
        C2119a4 c2119a4 = new C2119a4();
        zzi = c2119a4;
        AbstractC2245n0.n(C2119a4.class, c2119a4);
    }

    public static C2119a4 z() {
        return zzi;
    }

    public final int A() {
        int i10;
        switch (this.zze) {
            case 0:
                i10 = 1;
                break;
            case 1:
                i10 = 2;
                break;
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 5;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 7;
                break;
            default:
                i10 = 0;
                break;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zze", W3.f30045c, "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C2119a4();
        }
        if (i11 == 4) {
            return new V3(zzi);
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
        synchronized (C2119a4.class) {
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

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final boolean t() {
        return (this.zzb & 2) != 0;
    }

    public final String u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 4) != 0;
    }

    public final boolean w() {
        return this.zzg;
    }

    public final InterfaceC2344x0 x() {
        return this.zzh;
    }

    public final int y() {
        return this.zzh.size();
    }
}
