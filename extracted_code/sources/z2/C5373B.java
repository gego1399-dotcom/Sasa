package z2;

import android.text.TextUtils;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import hd.l0;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: z2.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5373B {

    /* renamed from: B, reason: collision with root package name */
    public static final C5373B f58735B;

    /* renamed from: A, reason: collision with root package name */
    public final hd.J f58736A;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f58737a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f58738b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f58739c;

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f58740d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f58741e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f58742f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f58743g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f58744h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f58745i;

    /* renamed from: j, reason: collision with root package name */
    public final Integer f58746j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f58747k;

    /* renamed from: l, reason: collision with root package name */
    public final Integer f58748l;
    public final Integer m;
    public final Integer n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f58749o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f58750p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f58751q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f58752r;

    /* renamed from: s, reason: collision with root package name */
    public final CharSequence f58753s;

    /* renamed from: t, reason: collision with root package name */
    public final CharSequence f58754t;
    public final CharSequence u;

    /* renamed from: v, reason: collision with root package name */
    public final Integer f58755v;

    /* renamed from: w, reason: collision with root package name */
    public final Integer f58756w;

    /* renamed from: x, reason: collision with root package name */
    public final CharSequence f58757x;

    /* renamed from: y, reason: collision with root package name */
    public final CharSequence f58758y;

    /* renamed from: z, reason: collision with root package name */
    public final Integer f58759z;

    static {
        C5372A c5372a = new C5372A();
        hd.F f6 = hd.J.f46228b;
        c5372a.f58734z = l0.f46302e;
        f58735B = new C5373B(c5372a);
        j0.f.q(0, 1, 2, 3, 4);
        j0.f.q(5, 6, 8, 9, 10);
        j0.f.q(11, 12, 13, 14, 15);
        j0.f.q(16, 17, 18, 19, 20);
        j0.f.q(21, 22, 23, 24, 25);
        j0.f.q(26, 27, 28, 29, 30);
        j0.f.q(31, 32, 33, 34, 1000);
    }

    public C5373B(C5372A c5372a) {
        Boolean bool = c5372a.f58722k;
        Integer num = c5372a.f58721j;
        Integer num2 = c5372a.f58733y;
        int i10 = 1;
        int i11 = 0;
        if (bool != null) {
            if (!bool.booleanValue()) {
                num = -1;
            } else if (num == null || num.intValue() == -1) {
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                        case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                        case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        case AvailableCode.HMS_IS_SPOOF /* 29 */:
                        case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                        default:
                            i10 = 0;
                            break;
                        case 21:
                            i10 = 2;
                            break;
                        case 22:
                            i10 = 3;
                            break;
                        case 23:
                            i10 = 4;
                            break;
                        case BuildConfig.MIN_SDK_VERSION /* 24 */:
                            i10 = 5;
                            break;
                        case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                            i10 = 6;
                            break;
                    }
                    i11 = i10;
                }
                num = Integer.valueOf(i11);
            }
        } else if (num != null) {
            boolean z5 = num.intValue() != -1;
            bool = Boolean.valueOf(z5);
            if (z5 && num2 == null) {
                switch (num.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i11 = 21;
                        break;
                    case 3:
                        i11 = 22;
                        break;
                    case 4:
                        i11 = 23;
                        break;
                    case 5:
                        i11 = 24;
                        break;
                    case 6:
                        i11 = 25;
                        break;
                    default:
                        i11 = 20;
                        break;
                }
                num2 = Integer.valueOf(i11);
            }
        }
        this.f58737a = c5372a.f58712a;
        this.f58738b = c5372a.f58713b;
        this.f58739c = c5372a.f58714c;
        this.f58740d = c5372a.f58715d;
        this.f58741e = c5372a.f58716e;
        this.f58742f = c5372a.f58717f;
        this.f58743g = c5372a.f58718g;
        this.f58744h = c5372a.f58719h;
        this.f58745i = c5372a.f58720i;
        this.f58746j = num;
        this.f58747k = bool;
        Integer num3 = c5372a.f58723l;
        this.f58748l = num3;
        this.m = num3;
        this.n = c5372a.m;
        this.f58749o = c5372a.n;
        this.f58750p = c5372a.f58724o;
        this.f58751q = c5372a.f58725p;
        this.f58752r = c5372a.f58726q;
        this.f58753s = c5372a.f58727r;
        this.f58754t = c5372a.f58728s;
        this.u = c5372a.f58729t;
        this.f58755v = c5372a.u;
        this.f58756w = c5372a.f58730v;
        this.f58757x = c5372a.f58731w;
        this.f58758y = c5372a.f58732x;
        this.f58759z = num2;
        this.f58736A = c5372a.f58734z;
    }

    public final C5372A a() {
        C5372A c5372a = new C5372A();
        c5372a.f58712a = this.f58737a;
        c5372a.f58713b = this.f58738b;
        c5372a.f58714c = this.f58739c;
        c5372a.f58715d = this.f58740d;
        c5372a.f58716e = this.f58741e;
        c5372a.f58717f = this.f58742f;
        c5372a.f58718g = this.f58743g;
        c5372a.f58719h = this.f58744h;
        c5372a.f58720i = this.f58745i;
        c5372a.f58721j = this.f58746j;
        c5372a.f58722k = this.f58747k;
        c5372a.f58723l = this.m;
        c5372a.m = this.n;
        c5372a.n = this.f58749o;
        c5372a.f58724o = this.f58750p;
        c5372a.f58725p = this.f58751q;
        c5372a.f58726q = this.f58752r;
        c5372a.f58727r = this.f58753s;
        c5372a.f58728s = this.f58754t;
        c5372a.f58729t = this.u;
        c5372a.u = this.f58755v;
        c5372a.f58730v = this.f58756w;
        c5372a.f58731w = this.f58757x;
        c5372a.f58732x = this.f58758y;
        c5372a.f58733y = this.f58759z;
        c5372a.f58734z = this.f58736A;
        return c5372a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5373B.class != obj.getClass()) {
            return false;
        }
        C5373B c5373b = (C5373B) obj;
        return TextUtils.equals(this.f58737a, c5373b.f58737a) && TextUtils.equals(this.f58738b, c5373b.f58738b) && TextUtils.equals(this.f58739c, c5373b.f58739c) && TextUtils.equals(this.f58740d, c5373b.f58740d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.f58741e, c5373b.f58741e) && Arrays.equals(this.f58742f, c5373b.f58742f) && Objects.equals(this.f58743g, c5373b.f58743g) && Objects.equals(this.f58744h, c5373b.f58744h) && Objects.equals(this.f58745i, c5373b.f58745i) && Objects.equals(this.f58746j, c5373b.f58746j) && Objects.equals(this.f58747k, c5373b.f58747k) && Objects.equals(this.m, c5373b.m) && Objects.equals(this.n, c5373b.n) && Objects.equals(this.f58749o, c5373b.f58749o) && Objects.equals(this.f58750p, c5373b.f58750p) && Objects.equals(this.f58751q, c5373b.f58751q) && Objects.equals(this.f58752r, c5373b.f58752r) && TextUtils.equals(this.f58753s, c5373b.f58753s) && TextUtils.equals(this.f58754t, c5373b.f58754t) && TextUtils.equals(this.u, c5373b.u) && Objects.equals(this.f58755v, c5373b.f58755v) && Objects.equals(this.f58756w, c5373b.f58756w) && TextUtils.equals(this.f58757x, c5373b.f58757x) && TextUtils.equals(null, null) && TextUtils.equals(this.f58758y, c5373b.f58758y) && Objects.equals(this.f58759z, c5373b.f58759z) && Objects.equals(this.f58736A, c5373b.f58736A);
    }

    public final int hashCode() {
        return Objects.hash(this.f58737a, this.f58738b, this.f58739c, this.f58740d, null, null, this.f58741e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f58742f)), this.f58743g, null, this.f58744h, this.f58745i, this.f58746j, this.f58747k, null, this.m, this.n, this.f58749o, this.f58750p, this.f58751q, this.f58752r, this.f58753s, this.f58754t, this.u, this.f58755v, this.f58756w, this.f58757x, null, this.f58758y, this.f58759z, true, this.f58736A);
    }
}
