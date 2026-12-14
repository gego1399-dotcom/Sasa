package com.google.android.recaptcha.internal;

import android.os.Build;

/* renamed from: com.google.android.recaptcha.internal.e2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2412e2 extends T {
    private static final C2412e2 zze;
    private static volatile InterfaceC2518q0 zzf;
    private int zza = 0;
    private Object zzd;

    static {
        C2412e2 c2412e2 = new C2412e2();
        zze = c2412e2;
        T.m(C2412e2.class, c2412e2);
    }

    public static C2403d2 w() {
        return (C2403d2) zze.i();
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zze, "\u0000\u000b\u0001\u0000\u0001\u000b\u000b\u0000\u0000\u0000\u0001:\u0000\u0002=\u0000\u0003Ȼ\u0000\u0004B\u0000\u0005B\u0000\u0006>\u0000\u0007C\u0000\b6\u0000\t4\u0000\n3\u0000\u000bȻ\u0000", new Object[]{"zzd", "zza"});
        }
        if (i11 == 3) {
            return new C2412e2();
        }
        if (i11 == 4) {
            return new C2403d2(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzf;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2412e2.class) {
            try {
                interfaceC2518q0 = zzf;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zze);
                    zzf = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final /* synthetic */ void x() {
        this.zza = 1;
        this.zzd = Boolean.TRUE;
    }

    public final /* synthetic */ void y() {
        long j10 = Build.TIME;
        this.zza = 7;
        this.zzd = Long.valueOf(j10);
    }

    public final /* synthetic */ void z(String str) {
        str.getClass();
        this.zza = 11;
        this.zzd = str;
    }
}
