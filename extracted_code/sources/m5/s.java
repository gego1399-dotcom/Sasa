package M5;

import com.braze.managers.l0;
import com.braze.managers.y0;
import com.braze.managers.z0;
import com.braze.models.outgoing.BrazeProperties;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class s implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10190a;

    public /* synthetic */ s(int i10) {
        this.f10190a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String clone$lambda$2;
        switch (this.f10190a) {
            case 0:
                return l0.e();
            case 1:
                return Boolean.valueOf(l0.c());
            case 2:
                return Boolean.valueOf(l0.d());
            case 3:
                return com.braze.managers.p.c();
            case 4:
                return com.braze.managers.r.h();
            case 5:
                return com.braze.managers.r.i();
            case 6:
                return com.braze.managers.r.j();
            case 7:
                return com.braze.managers.r.a();
            case 8:
                return com.braze.managers.w.k();
            case 9:
                return com.braze.managers.x.i();
            case 10:
                return com.braze.managers.x.g();
            case 11:
                return com.braze.managers.x.a();
            case 12:
                return y0.b();
            case 13:
                return z0.a();
            case 14:
                return new W4.f(0);
            case 15:
                clone$lambda$2 = BrazeProperties.clone$lambda$2();
                return clone$lambda$2;
            case 16:
                return com.braze.models.outgoing.d.a();
            case 17:
                return com.braze.models.outgoing.d.b();
            case 18:
                return com.braze.models.outgoing.h.c();
            case 19:
                return com.braze.models.outgoing.event.a.b();
            case 20:
                return com.braze.models.outgoing.event.b.c();
            case 21:
                return com.braze.models.response.m.d();
            case 22:
                return com.braze.models.response.m.i();
            case 23:
                return com.braze.models.response.m.h();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return com.braze.models.response.m.f();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return com.braze.models.response.m.e();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.models.response.m.b();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.models.response.m.c();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.models.response.m.a();
            default:
                return com.braze.models.response.m.g();
        }
    }
}
