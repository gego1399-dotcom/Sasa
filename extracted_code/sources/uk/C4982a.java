package uk;

import Ak.AbstractC0106c;
import Ak.C0109f;
import Ak.C0113j;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;

/* renamed from: uk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4982a extends AbstractC0106c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56169a;

    public /* synthetic */ C4982a(int i10) {
        this.f56169a = i10;
    }

    @Override // Ak.z
    public final Object a(C0109f c0109f, C0113j c0113j) {
        switch (this.f56169a) {
            case 0:
                return new C4988g(c0109f, c0113j);
            case 1:
                return new C4986e(c0109f, c0113j);
            case 2:
                return new C4985d(c0109f, c0113j);
            case 3:
                return new C4991j(c0109f, c0113j);
            case 4:
                return new C4993l(c0109f, c0113j);
            case 5:
                return new C4995n(c0109f, c0113j);
            case 6:
                return new r(c0109f, c0113j);
            case 7:
                return new C5000t(c0109f, c0113j);
            case 8:
                return new C5003w(c0109f, c0113j);
            case 9:
                return new C5005y(c0109f, c0113j);
            case 10:
                return new C(c0109f, c0113j);
            case 11:
                return new E(c0109f, c0113j);
            case 12:
                return new G(c0109f, c0113j);
            case 13:
                return new K(c0109f, c0113j);
            case 14:
                return new J(c0109f);
            case 15:
                return new L(c0109f);
            case 16:
                return new Q(c0109f, c0113j);
            case 17:
                return new O(c0109f, c0113j);
            case 18:
                return new T(c0109f, c0113j);
            case 19:
                return new W(c0109f, c0113j);
            case 20:
                return new X(c0109f, c0113j);
            case 21:
                return new Z(c0109f, c0113j);
            case 22:
                return new d0(c0109f);
            case 23:
                return new e0(c0109f, c0113j);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new xk.b(c0109f);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new xk.c(c0109f);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new xk.e(c0109f, c0113j);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new xk.j(c0109f, c0113j);
            default:
                return new xk.i(c0109f);
        }
    }
}
