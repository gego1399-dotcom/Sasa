package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class T0 extends T {
    private static final T0 zzj;
    private static volatile InterfaceC2518q0 zzk;
    private int zza;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private X zzi = U.f32041e;

    static {
        T0 t02 = new T0();
        zzj = t02;
        T.m(T0.class, t02);
    }

    public static R0 w() {
        return (R0) zzj.i();
    }

    public final /* synthetic */ void A(String str) {
        String str2 = Build.MODEL;
        str2.getClass();
        this.zzf = str2;
    }

    public final /* synthetic */ void B(String str) {
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        this.zzg = str2;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzh = str;
    }

    public final void D(Iterable iterable) {
        List list = this.zzi;
        if (!((AbstractC2561v) list).f32686a) {
            int size = list.size();
            this.zzi = ((U) list).h(size + size);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            S0 s02 = (S0) it.next();
            X x10 = this.zzi;
            if (s02 == S0.UNRECOGNIZED) {
                s02.getClass();
                AbstractC2374a0.a();
                throw null;
            }
            ((U) x10).s(s02.f31990a);
        }
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzj, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007,", new Object[]{"zza", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new T0();
        }
        if (i11 == 4) {
            return new R0(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzk;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (T0.class) {
            try {
                interfaceC2518q0 = zzk;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzj);
                    zzk = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final /* synthetic */ void x(int i10) {
        this.zza = i10;
    }

    public final /* synthetic */ void y(String str) {
        str.getClass();
        this.zzd = str;
    }

    public final /* synthetic */ void z(String str) {
        this.zze = "18.9.1";
    }
}
