package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class V4 extends AbstractC2245n0 {
    private static final V4 zzh;
    private static volatile O0 zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        V4 v42 = new V4();
        zzh = v42;
        AbstractC2245n0.n(V4.class, v42);
    }

    public static T4 t() {
        return (T4) zzh.i();
    }

    public static V4 u() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", W3.n, "zzf", W3.f30054l, "zzg", W3.m});
        }
        if (i11 == 3) {
            return new V4();
        }
        if (i11 == 4) {
            return new T4(zzh);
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
        synchronized (V4.class) {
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

    public final U4 s() {
        U4 a2 = U4.a(this.zzf);
        return a2 == null ? U4.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : a2;
    }

    public final void v(U4 u42) {
        this.zzf = u42.f30003a;
        this.zzb |= 2;
    }

    public final int w() {
        int i10;
        int i11 = this.zze;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                if (i11 != 2) {
                    i10 = 4;
                    if (i11 != 3) {
                        i10 = i11 != 4 ? 0 : 5;
                    }
                } else {
                    i10 = 3;
                }
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final int x() {
        int i10;
        int i11 = this.zzg;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                int i12 = 3;
                if (i11 != 2) {
                    i10 = 4;
                    if (i11 != 3) {
                        i12 = 5;
                        if (i11 != 4) {
                            i10 = i11 != 5 ? 0 : 6;
                        }
                    }
                }
                i10 = i12;
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final /* synthetic */ void y(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void z(int i10) {
        this.zzg = i10 - 1;
        this.zzb |= 4;
    }
}
