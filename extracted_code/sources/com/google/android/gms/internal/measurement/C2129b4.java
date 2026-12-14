package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.b4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2129b4 extends AbstractC2245n0 {
    private static final C2129b4 zzh;
    private static volatile O0 zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        C2129b4 c2129b4 = new C2129b4();
        zzh = c2129b4;
        AbstractC2245n0.n(C2129b4.class, c2129b4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", W3.f30047e, "zzf", W3.f30046d, "zzg", W3.f30048f});
        }
        if (i11 == 3) {
            return new C2129b4();
        }
        if (i11 == 4) {
            return new V3(zzh);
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
        synchronized (C2129b4.class) {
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

    public final int s() {
        int X10 = Hf.c.X(this.zze);
        if (X10 == 0) {
            return 1;
        }
        return X10;
    }

    public final int t() {
        int i10;
        int i11 = this.zzf;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                i10 = i11 != 2 ? 0 : 3;
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final int u() {
        int i10;
        int i11 = this.zzg;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                i10 = i11 != 2 ? 0 : 3;
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }
}
