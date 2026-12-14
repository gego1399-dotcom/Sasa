package H5;

import com.braze.dispatch.h;
import com.braze.enums.DataStoreKey;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.managers.h0;
import com.braze.managers.h1;
import com.braze.managers.j;
import com.braze.managers.k0;
import com.braze.managers.l0;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6174a;

    public /* synthetic */ f(int i10) {
        this.f6174a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map keyMap_delegate$lambda$1;
        String _init_$lambda$0;
        String upGeofences$lambda$11;
        String upGeofences$lambda$13;
        String _init_$lambda$1;
        String isGeofencesEnabledFromEnvironment$lambda$4;
        String isGeofencesEnabledFromEnvironment$lambda$5;
        String isGeofencesEnabledFromEnvironment$lambda$6;
        String isGeofencesEnabledFromEnvironment$lambda$7;
        String isGeofencesEnabledFromEnvironment$lambda$8;
        String retrieveBrazeGeofencesFromLocalStorage$lambda$43;
        String geofencesEnabledFromServerConfig$lambda$0;
        String geofencesEnabledFromServerConfig$lambda$1;
        String geofencesEnabledFromServerConfig$lambda$2;
        switch (this.f6174a) {
            case 0:
                return h.b();
            case 1:
                return h.a();
            case 2:
                keyMap_delegate$lambda$1 = DataStoreKey.keyMap_delegate$lambda$1();
                return keyMap_delegate$lambda$1;
            case 3:
                return com.braze.events.d.b();
            case 4:
                return com.braze.images.a.b();
            case 5:
                return com.braze.images.d.a();
            case 6:
                return com.braze.images.d.b();
            case 7:
                return com.braze.images.d.c();
            case 8:
                return com.braze.images.d.d();
            case 9:
                _init_$lambda$0 = BrazeGeofenceManager._init_$lambda$0();
                return _init_$lambda$0;
            case 10:
                upGeofences$lambda$11 = BrazeGeofenceManager.setUpGeofences$lambda$11();
                return upGeofences$lambda$11;
            case 11:
                upGeofences$lambda$13 = BrazeGeofenceManager.setUpGeofences$lambda$13();
                return upGeofences$lambda$13;
            case 12:
                _init_$lambda$1 = BrazeGeofenceManager._init_$lambda$1();
                return _init_$lambda$1;
            case 13:
                isGeofencesEnabledFromEnvironment$lambda$4 = BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$4();
                return isGeofencesEnabledFromEnvironment$lambda$4;
            case 14:
                isGeofencesEnabledFromEnvironment$lambda$5 = BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$5();
                return isGeofencesEnabledFromEnvironment$lambda$5;
            case 15:
                isGeofencesEnabledFromEnvironment$lambda$6 = BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$6();
                return isGeofencesEnabledFromEnvironment$lambda$6;
            case 16:
                isGeofencesEnabledFromEnvironment$lambda$7 = BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$7();
                return isGeofencesEnabledFromEnvironment$lambda$7;
            case 17:
                isGeofencesEnabledFromEnvironment$lambda$8 = BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$8();
                return isGeofencesEnabledFromEnvironment$lambda$8;
            case 18:
                retrieveBrazeGeofencesFromLocalStorage$lambda$43 = BrazeGeofenceManager.retrieveBrazeGeofencesFromLocalStorage$lambda$43();
                return retrieveBrazeGeofencesFromLocalStorage$lambda$43;
            case 19:
                geofencesEnabledFromServerConfig$lambda$0 = BrazeGeofenceManager.Companion.getGeofencesEnabledFromServerConfig$lambda$0();
                return geofencesEnabledFromServerConfig$lambda$0;
            case 20:
                geofencesEnabledFromServerConfig$lambda$1 = BrazeGeofenceManager.Companion.getGeofencesEnabledFromServerConfig$lambda$1();
                return geofencesEnabledFromServerConfig$lambda$1;
            case 21:
                geofencesEnabledFromServerConfig$lambda$2 = BrazeGeofenceManager.Companion.getGeofencesEnabledFromServerConfig$lambda$2();
                return geofencesEnabledFromServerConfig$lambda$2;
            case 22:
                return h0.a();
            case 23:
                return h0.b();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return h1.h();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return j.k();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return j.f();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return j.g();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return k0.d();
            default:
                return l0.b();
        }
    }
}
