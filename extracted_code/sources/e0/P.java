package e0;

import A0.C0076u;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import g0.AbstractC3328c;
import h0.C3507s;
import h0.InterfaceC3500o;

/* loaded from: classes3.dex */
public abstract class P {

    /* renamed from: a, reason: collision with root package name */
    public static final h0.P0 f43390a = new h0.P0(O.f43369d);

    /* renamed from: b, reason: collision with root package name */
    public static final h0.P0 f43391b = new h0.P0(O.f43370e);

    public static final long a(N n, long j10) {
        long j11 = n.f43341a;
        long j12 = n.f43355q;
        if (C0076u.c(j10, j11)) {
            return n.f43342b;
        }
        if (C0076u.c(j10, n.f43346f)) {
            return n.f43347g;
        }
        if (C0076u.c(j10, n.f43350j)) {
            return n.f43351k;
        }
        if (C0076u.c(j10, n.n)) {
            return n.f43353o;
        }
        if (C0076u.c(j10, n.f43360w)) {
            return n.f43361x;
        }
        if (C0076u.c(j10, n.f43343c)) {
            return n.f43344d;
        }
        if (C0076u.c(j10, n.f43348h)) {
            return n.f43349i;
        }
        if (C0076u.c(j10, n.f43352l)) {
            return n.m;
        }
        if (C0076u.c(j10, n.f43362y)) {
            return n.f43363z;
        }
        if (C0076u.c(j10, n.u)) {
            return n.f43359v;
        }
        if (C0076u.c(j10, n.f43354p)) {
            return j12;
        }
        if (C0076u.c(j10, n.f43356r)) {
            return n.f43357s;
        }
        if (C0076u.c(j10, n.f43326D) || C0076u.c(j10, n.f43328F) || C0076u.c(j10, n.f43329G) || C0076u.c(j10, n.f43330H) || C0076u.c(j10, n.f43331I) || C0076u.c(j10, n.f43332J)) {
            return j12;
        }
        int i10 = C0076u.f327i;
        return C0076u.f326h;
    }

    public static final long b(long j10, InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(-1680936624);
        long a2 = a((N) c3507s.j(f43390a), j10);
        if (a2 == 16) {
            a2 = ((C0076u) c3507s.j(W.f43478a)).f328a;
        }
        c3507s.p(false);
        return a2;
    }

    public static final long c(N n, int i10) {
        switch (AbstractC3328c.d(i10)) {
            case 0:
                return n.n;
            case 1:
                return n.f43360w;
            case 2:
                return n.f43362y;
            case 3:
                return n.f43359v;
            case 4:
                return n.f43345e;
            case 5:
                return n.u;
            case 6:
                return n.f43353o;
            case 7:
                return n.f43361x;
            case 8:
                return n.f43363z;
            case 9:
                return n.f43342b;
            case 10:
                return n.f43344d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            default:
                return C0076u.f326h;
            case 13:
                return n.f43347g;
            case 14:
                return n.f43349i;
            case 17:
                return n.f43355q;
            case 18:
                return n.f43357s;
            case 19:
                return n.f43351k;
            case 20:
                return n.m;
            case 23:
                return n.f43323A;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return n.f43324B;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return n.f43341a;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return n.f43343c;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                return n.f43325C;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                return n.f43346f;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                return n.f43348h;
            case 34:
                return n.f43354p;
            case 35:
                return n.f43326D;
            case 36:
                return n.f43328F;
            case 37:
                return n.f43329G;
            case 38:
                return n.f43330H;
            case 39:
                return n.f43331I;
            case 40:
                return n.f43332J;
            case 41:
                return n.f43327E;
            case 42:
                return n.f43358t;
            case 43:
                return n.f43356r;
            case 44:
                return n.f43350j;
            case 45:
                return n.f43352l;
        }
    }

    public static final long d(InterfaceC3500o interfaceC3500o, int i10) {
        return c((N) ((C3507s) interfaceC3500o).j(f43390a), i10);
    }
}
