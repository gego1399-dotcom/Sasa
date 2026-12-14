package J5;

import K.s;
import com.braze.images.DefaultBrazeImageLoader;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.managers.b0;
import com.braze.managers.c1;
import com.braze.managers.g0;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8250a;

    public /* synthetic */ c(int i10) {
        this.f8250a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String renderUrlIntoView$lambda$1;
        String bitmapFromUrl$lambda$8;
        String bitmapFromUrl$lambda$10;
        String unregisterGeofences$lambda$38;
        String unregisterGeofences$lambda$39;
        String tearDownGeofences$lambda$15;
        String tearDownGeofences$lambda$16;
        String tearDownGeofences$lambda$18$lambda$17;
        String configureFromServerConfig$lambda$29;
        String registerGeofences$lambda$31;
        String requestGeofenceRefresh$lambda$26;
        String initializeGeofences$lambda$2;
        String initializeGeofences$lambda$3;
        switch (this.f8250a) {
            case 0:
                return com.braze.events.a.P();
            case 1:
                return com.braze.events.a.Q();
            case 2:
                return com.braze.events.a.Y();
            case 3:
                return com.braze.events.a.Z();
            case 4:
                return new s(0, 0);
            case 5:
                return com.braze.events.internal.dispatchmanager.a.a();
            case 6:
                renderUrlIntoView$lambda$1 = DefaultBrazeImageLoader.renderUrlIntoView$lambda$1();
                return renderUrlIntoView$lambda$1;
            case 7:
                bitmapFromUrl$lambda$8 = DefaultBrazeImageLoader.getBitmapFromUrl$lambda$8();
                return bitmapFromUrl$lambda$8;
            case 8:
                bitmapFromUrl$lambda$10 = DefaultBrazeImageLoader.getBitmapFromUrl$lambda$10();
                return bitmapFromUrl$lambda$10;
            case 9:
                return com.braze.images.c.a();
            case 10:
                unregisterGeofences$lambda$38 = BrazeGeofenceManager.unregisterGeofences$lambda$38();
                return unregisterGeofences$lambda$38;
            case 11:
                unregisterGeofences$lambda$39 = BrazeGeofenceManager.unregisterGeofences$lambda$39();
                return unregisterGeofences$lambda$39;
            case 12:
                tearDownGeofences$lambda$15 = BrazeGeofenceManager.tearDownGeofences$lambda$15();
                return tearDownGeofences$lambda$15;
            case 13:
                tearDownGeofences$lambda$16 = BrazeGeofenceManager.tearDownGeofences$lambda$16();
                return tearDownGeofences$lambda$16;
            case 14:
                tearDownGeofences$lambda$18$lambda$17 = BrazeGeofenceManager.tearDownGeofences$lambda$18$lambda$17();
                return tearDownGeofences$lambda$18$lambda$17;
            case 15:
                configureFromServerConfig$lambda$29 = BrazeGeofenceManager.configureFromServerConfig$lambda$29(false);
                return configureFromServerConfig$lambda$29;
            case 16:
                registerGeofences$lambda$31 = BrazeGeofenceManager.registerGeofences$lambda$31();
                return registerGeofences$lambda$31;
            case 17:
                requestGeofenceRefresh$lambda$26 = BrazeGeofenceManager.requestGeofenceRefresh$lambda$26();
                return requestGeofenceRefresh$lambda$26;
            case 18:
                initializeGeofences$lambda$2 = BrazeGeofenceManager.initializeGeofences$lambda$2();
                return initializeGeofences$lambda$2;
            case 19:
                initializeGeofences$lambda$3 = BrazeGeofenceManager.initializeGeofences$lambda$3();
                return initializeGeofences$lambda$3;
            case 20:
                return com.braze.managers.b.b();
            case 21:
                return b0.a();
            case 22:
                return com.braze.managers.c.b();
            case 23:
                return c1.a();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return c1.b();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return g0.i();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return g0.h();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return g0.c();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return g0.b();
            default:
                return g0.f();
        }
    }
}
