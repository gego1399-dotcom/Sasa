package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.j2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2457j2 extends T {
    private static final C2457j2 zzf;
    private static volatile InterfaceC2518q0 zzg;
    private int zza;
    private int zzd;
    private int zze;

    static {
        C2457j2 c2457j2 = new C2457j2();
        zzf = c2457j2;
        T.m(C2457j2.class, c2457j2);
    }

    public static C2457j2 x(byte[] bArr) {
        return (C2457j2) T.q(zzf, bArr);
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzf, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zza", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2457j2();
        }
        if (i11 == 4) {
            return new O0(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzg;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2457j2.class) {
            try {
                interfaceC2518q0 = zzg;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzf);
                    zzg = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final EnumC2466k2 w() {
        EnumC2466k2 enumC2466k2;
        switch (this.zze) {
            case 0:
                enumC2466k2 = EnumC2466k2.JS_CODE_UNSPECIFIED;
                break;
            case 1:
                enumC2466k2 = EnumC2466k2.JS_CODE_SUCCESS;
                break;
            case 2:
                enumC2466k2 = EnumC2466k2.JS_NETWORK_ERROR;
                break;
            case 3:
                enumC2466k2 = EnumC2466k2.JS_INTERNAL_ERROR;
                break;
            case 4:
                enumC2466k2 = EnumC2466k2.JS_INVALID_SITE_KEY;
                break;
            case 5:
                enumC2466k2 = EnumC2466k2.JS_INVALID_SITE_KEY_TYPE;
                break;
            case 6:
                enumC2466k2 = EnumC2466k2.JS_3P_APP_PACKAGE_NAME_NOT_ALLOWED;
                break;
            case 7:
                enumC2466k2 = EnumC2466k2.JS_INVALID_ACTION;
                break;
            case 8:
                enumC2466k2 = EnumC2466k2.JS_THIRD_PARTY_APP_PACKAGE_NAME_NOT_ALLOWED;
                break;
            case 9:
                enumC2466k2 = EnumC2466k2.JS_PROGRAM_ERROR;
                break;
            default:
                enumC2466k2 = null;
                break;
        }
        return enumC2466k2 == null ? EnumC2466k2.UNRECOGNIZED : enumC2466k2;
    }
}
