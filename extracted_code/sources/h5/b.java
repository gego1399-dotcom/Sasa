package H5;

import I.B;
import com.braze.dispatch.h;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6167a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f6167a) {
            case 0:
                return com.braze.dispatch.f.j();
            case 1:
                return com.braze.dispatch.f.g();
            case 2:
                return com.braze.dispatch.f.h();
            case 3:
                return h.d();
            case 4:
                return new B();
            case 5:
                return com.braze.events.a.b();
            case 6:
                return com.braze.events.a.e();
            case 7:
                return com.braze.events.a.c();
            case 8:
                return com.braze.events.a.d();
            case 9:
                return com.braze.events.a.V();
            case 10:
                return com.braze.events.a.W();
            case 11:
                return com.braze.events.a.n();
            case 12:
                return com.braze.events.a.a();
            case 13:
                return com.braze.events.a.d0();
            case 14:
                return com.braze.events.a.M();
            case 15:
                return com.braze.events.a.N();
            case 16:
                return com.braze.events.a.u();
            case 17:
                return com.braze.events.a.m();
            case 18:
                return com.braze.events.a.b0();
            case 19:
                return com.braze.events.a.f();
            case 20:
                return com.braze.events.a.g();
            case 21:
                return com.braze.events.a.h();
            case 22:
                return com.braze.events.a.i();
            case 23:
                return com.braze.events.a.j();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return com.braze.events.a.k();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return com.braze.events.a.l();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.events.a.S();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.events.a.T();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.events.a.J();
            default:
                return com.braze.events.a.K();
        }
    }
}
