package b6;

import android.os.SystemClock;
import com.braze.storage.k2;
import com.braze.storage.q2;
import com.braze.storage.v0;
import com.braze.storage.w0;
import com.braze.storage.w2;
import com.braze.storage.y0;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.ReflectionUtils;
import com.braze.support.StringUtils;
import com.braze.support.ValidationUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.time.Clock;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22874a;

    public /* synthetic */ l(int i10) {
        this.f22874a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String checkForSystemLogLevelProperty$lambda$1;
        String nowInMilliseconds$lambda$1;
        Clock currentNetworkTimeClock;
        String methodQuietly$lambda$1;
        String methodQuietly$lambda$0;
        String cacheFileSuffix$lambda$1;
        String isValidLogCustomEventInput$lambda$8;
        switch (this.f22874a) {
            case 0:
                return k2.b();
            case 1:
                return k2.c();
            case 2:
                return k2.x();
            case 3:
                return q2.a();
            case 4:
                return q2.b();
            case 5:
                return v0.b();
            case 6:
                return v0.c();
            case 7:
                return v0.d();
            case 8:
                return v0.a();
            case 9:
                return w0.d();
            case 10:
                return w0.h();
            case 11:
                return w0.i();
            case 12:
                return w0.j();
            case 13:
                return w2.e();
            case 14:
                return w2.f();
            case 15:
                return w2.k();
            case 16:
                return w2.d();
            case 17:
                return w2.i();
            case 18:
                return y0.a();
            case 19:
                return new defpackage.g(4);
            case 20:
                return new defpackage.g(4);
            case 21:
                return new defpackage.g(4);
            case 22:
                checkForSystemLogLevelProperty$lambda$1 = BrazeLogger.checkForSystemLogLevelProperty$lambda$1();
                return checkForSystemLogLevelProperty$lambda$1;
            case 23:
                nowInMilliseconds$lambda$1 = DateTimeUtils.nowInMilliseconds$lambda$1();
                return nowInMilliseconds$lambda$1;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                currentNetworkTimeClock = SystemClock.currentNetworkTimeClock();
                return currentNetworkTimeClock;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                methodQuietly$lambda$1 = ReflectionUtils.getMethodQuietly$lambda$1();
                return methodQuietly$lambda$1;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                methodQuietly$lambda$0 = ReflectionUtils.getMethodQuietly$lambda$0();
                return methodQuietly$lambda$0;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                cacheFileSuffix$lambda$1 = StringUtils.getCacheFileSuffix$lambda$1();
                return cacheFileSuffix$lambda$1;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                isValidLogCustomEventInput$lambda$8 = ValidationUtils.isValidLogCustomEventInput$lambda$8();
                return isValidLogCustomEventInput$lambda$8;
            default:
                return com.braze.support.d.c();
        }
    }
}
