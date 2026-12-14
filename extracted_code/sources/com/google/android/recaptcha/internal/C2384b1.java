package com.google.android.recaptcha.internal;

import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.List;
import org.mp4parser.boxes.microsoft.XtraBox;

/* renamed from: com.google.android.recaptcha.internal.b1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2384b1 extends T {
    private static final C2384b1 zzv;
    private static volatile InterfaceC2518q0 zzw;
    private int zza;
    private Object zze;
    private int zzf;
    private int zzg;
    private long zzl;
    private L zzm;
    private int zzn;
    private W0 zzo;
    private C2438h1 zzp;
    private B0 zzr;
    private L zzs;
    private int zzu;
    private int zzd = 0;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzq = "";
    private X zzt = U.f32041e;

    static {
        C2384b1 c2384b1 = new C2384b1();
        zzv = c2384b1;
        T.m(C2384b1.class, c2384b1);
    }

    public static C2375a1 A() {
        return (C2375a1) zzv.i();
    }

    public static C2384b1 B() {
        return zzv;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzh = str;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzi = str;
    }

    public final /* synthetic */ void E(String str) {
        str.getClass();
        this.zzj = str;
    }

    public final /* synthetic */ void F(L l10) {
        this.zzm = l10;
        this.zza |= 1;
    }

    public final /* synthetic */ void G(W0 w02) {
        this.zzo = w02;
        this.zza |= 2;
    }

    public final /* synthetic */ void H(C2438h1 c2438h1) {
        this.zzp = c2438h1;
        this.zza |= 4;
    }

    public final /* synthetic */ void I(B0 b0) {
        this.zzr = b0;
        this.zza |= 8;
    }

    public final void J(int i10) {
        List list = this.zzt;
        if (!((AbstractC2561v) list).f32686a) {
            int size = list.size();
            this.zzt = ((U) list).h(size + size);
        }
        ((U) this.zzt).s(0);
    }

    public final /* synthetic */ void K(int i10) {
        this.zza |= 32;
        this.zzu = i10;
    }

    public final int L() {
        int i10;
        switch (this.zzf) {
            case 0:
                i10 = 2;
                break;
            case 1:
                i10 = 3;
                break;
            case 2:
                i10 = 4;
                break;
            case 3:
                i10 = 5;
                break;
            case 4:
                i10 = 6;
                break;
            case 5:
                i10 = 7;
                break;
            case 6:
                i10 = 8;
                break;
            case 7:
                i10 = 9;
                break;
            case 8:
                i10 = 10;
                break;
            case 9:
                i10 = 11;
                break;
            case 10:
                i10 = 12;
                break;
            case 11:
                i10 = 13;
                break;
            case 12:
                i10 = 14;
                break;
            case 13:
                i10 = 15;
                break;
            case 14:
                i10 = 16;
                break;
            case 15:
                i10 = 17;
                break;
            case 16:
                i10 = 18;
                break;
            case 17:
                i10 = 19;
                break;
            case 18:
                i10 = 20;
                break;
            case 19:
                i10 = 21;
                break;
            case 20:
                i10 = 22;
                break;
            case 21:
                i10 = 23;
                break;
            case 22:
                i10 = 24;
                break;
            case 23:
                i10 = 25;
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                i10 = 26;
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                i10 = 27;
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                i10 = 28;
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                i10 = 29;
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                i10 = 30;
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                i10 = 31;
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                i10 = 32;
                break;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                i10 = 33;
                break;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                i10 = 34;
                break;
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                i10 = 35;
                break;
            case 34:
                i10 = 36;
                break;
            case 35:
                i10 = 37;
                break;
            case 36:
                i10 = 38;
                break;
            case 37:
                i10 = 39;
                break;
            case 38:
                i10 = 40;
                break;
            case 39:
                i10 = 41;
                break;
            case 40:
                i10 = 42;
                break;
            case 41:
                i10 = 43;
                break;
            case 42:
                i10 = 44;
                break;
            case 43:
                i10 = 45;
                break;
            case 44:
                i10 = 46;
                break;
            case 45:
                i10 = 47;
                break;
            case 46:
                i10 = 48;
                break;
            case 47:
                i10 = 49;
                break;
            case 48:
                i10 = 50;
                break;
            case 49:
                i10 = 51;
                break;
            case 50:
                i10 = 52;
                break;
            case 51:
                i10 = 53;
                break;
            case 52:
                i10 = 54;
                break;
            case 53:
                i10 = 55;
                break;
            case 54:
                i10 = 56;
                break;
            case 55:
                i10 = 57;
                break;
            case 56:
                i10 = 58;
                break;
            case 57:
                i10 = 59;
                break;
            case 58:
                i10 = 60;
                break;
            case 59:
                i10 = 61;
                break;
            case 60:
                i10 = 62;
                break;
            case 61:
                i10 = 63;
                break;
            case 62:
                i10 = 64;
                break;
            case 63:
                i10 = 65;
                break;
            case 64:
                i10 = 66;
                break;
            case 65:
                i10 = 67;
                break;
            case 66:
                i10 = 68;
                break;
            case 67:
                i10 = 69;
                break;
            case 68:
                i10 = 70;
                break;
            case 69:
                i10 = 71;
                break;
            case 70:
                i10 = 72;
                break;
            case 71:
                i10 = 73;
                break;
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                i10 = 74;
                break;
            case 73:
                i10 = 75;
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

    public final void M(int i10) {
        if (i10 != 1) {
            this.zzf = i10 - 2;
        } else {
            AbstractC2374a0.a();
            throw null;
        }
    }

    public final /* synthetic */ void N(int i10) {
        this.zzg = i10 - 2;
    }

    @Override // com.google.android.recaptcha.internal.T
    public final Object u(int i10) {
        InterfaceC2518q0 interfaceC2518q0;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2553u0(zzv, "\u0000\u0011\u0001\u0001\u0001\u0013\u0011\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003\u0003\u0004\f\u0005ဉ\u0001\u0006ဉ\u0002\u0007Ȉ\bȈ\tȈ\nဉ\u0000\u000bဉ\u0003\rဉ\u0004\u000eȈ\u000f<\u0000\u0011'\u0012င\u0005\u0013\f", new Object[]{"zze", "zzd", "zza", "zzf", "zzi", "zzl", "zzn", "zzo", "zzp", "zzq", "zzj", "zzk", "zzm", "zzr", "zzs", "zzh", P0.class, "zzt", "zzu", "zzg"});
        }
        if (i11 == 3) {
            return new C2384b1();
        }
        if (i11 == 4) {
            return new C2375a1(zzv);
        }
        if (i11 == 5) {
            return zzv;
        }
        if (i11 != 6) {
            throw null;
        }
        InterfaceC2518q0 interfaceC2518q02 = zzw;
        if (interfaceC2518q02 != null) {
            return interfaceC2518q02;
        }
        synchronized (C2384b1.class) {
            try {
                interfaceC2518q0 = zzw;
                if (interfaceC2518q0 == null) {
                    interfaceC2518q0 = new S(zzv);
                    zzw = interfaceC2518q0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2518q0;
    }

    public final L w() {
        L l10 = this.zzm;
        return l10 == null ? L.z() : l10;
    }

    public final /* synthetic */ void x(int i10) {
        this.zzn = i10 - 2;
    }

    public final boolean y() {
        return (this.zza & 32) != 0;
    }

    public final int z() {
        return this.zzu;
    }
}
