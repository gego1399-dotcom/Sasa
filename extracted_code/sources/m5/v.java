package M5;

import com.braze.models.Banner;
import com.braze.models.FeatureFlag;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class v implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10196a;

    public /* synthetic */ v(int i10) {
        this.f10196a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String forJsonPut$lambda$0;
        String forJsonPut$lambda$2;
        switch (this.f10196a) {
            case 0:
                return com.braze.managers.p.a();
            case 1:
                return com.braze.managers.p.b();
            case 2:
                return com.braze.managers.r.k();
            case 3:
                return com.braze.managers.r.e();
            case 4:
                return com.braze.managers.r.f();
            case 5:
                return com.braze.managers.r.m();
            case 6:
                return com.braze.managers.r.r();
            case 7:
                return com.braze.managers.r.y();
            case 8:
                return com.braze.managers.r.c();
            case 9:
                return com.braze.managers.r.p();
            case 10:
                return com.braze.managers.r.n();
            case 11:
                return com.braze.managers.r.x();
            case 12:
                return com.braze.managers.r.g();
            case 13:
                return com.braze.managers.r.u();
            case 14:
                return com.braze.managers.r.s();
            case 15:
                return com.braze.managers.s.c();
            case 16:
                return com.braze.managers.s.d();
            case 17:
                return com.braze.managers.t.a();
            case 18:
                return com.braze.managers.u.a();
            case 19:
                return com.braze.managers.v.a();
            case 20:
                return com.braze.managers.w.f();
            case 21:
                return com.braze.managers.w.c();
            case 22:
                return com.braze.managers.w.d();
            case 23:
                return com.braze.managers.w.a();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return com.braze.managers.w.n();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return com.braze.managers.w.q();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.managers.w.r();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.managers.z.a();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                forJsonPut$lambda$0 = Banner.forJsonPut$lambda$0();
                return forJsonPut$lambda$0;
            default:
                forJsonPut$lambda$2 = FeatureFlag.forJsonPut$lambda$2();
                return forJsonPut$lambda$2;
        }
    }
}
