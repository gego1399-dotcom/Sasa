package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.l6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2231l6 extends AbstractC2245n0 {
    private static final C2231l6 zzg;
    private static volatile O0 zzh;
    private int zzb;
    private InterfaceC2344x0 zze = R0.f29943e;
    private String zzf = "";

    static {
        C2231l6 c2231l6 = new C2231l6();
        zzg = c2231l6;
        AbstractC2245n0.n(C2231l6.class, c2231l6);
    }

    public static C2231l6 t() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2231l6();
        }
        if (i11 == 4) {
            return new C2221k6(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzh;
        if (o03 != null) {
            return o03;
        }
        synchronized (C2231l6.class) {
            try {
                o02 = zzh;
                if (o02 == null) {
                    o02 = new C2235m0(zzg);
                    zzh = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final List s() {
        return this.zze;
    }

    public final void u(String str) {
        InterfaceC2344x0 interfaceC2344x0 = this.zze;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zze = AbstractC1704b.f(interfaceC2344x0);
        }
        this.zze.add("");
    }

    public final /* synthetic */ void v(String str) {
        this.zzb |= 1;
        this.zzf = "";
    }
}
