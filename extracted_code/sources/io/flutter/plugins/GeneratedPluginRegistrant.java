package io.flutter.plugins;

import Ih.c;
import Jm.e;
import Ng.a;
import Rg.i;
import Tg.b;
import Xh.l;
import ah.C1153b;
import ai.m;
import android.util.Log;
import bh.g;
import bi.C1526a;
import cg.C1603a;
import ci.C1640o;
import com.adjust.sdk.flutter.AdjustSdk;
import com.braze.brazeplugin.BrazePlugin;
import com.deliveryhero.dh_adtech_sdk_flutter.DhAdtechSdkFlutterPlugin;
import com.github.dart_lang.jni.JniPlugin;
import com.github.dart_lang.jni_flutter.JniFlutterPlugin;
import com.huawei.hms.flutter.map.HmsMap;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import ei.p;
import fi.C3315d;
import gg.C3376a;
import gi.C3380C;
import hg.C3596a;
import hh.C3600d;
import hi.r;
import ii.C3771f;
import io.sentry.flutter.SentryFlutterPlugin;
import ji.C3950F;
import lh.j;
import mh.C4257a;
import mi.a1;
import o5.C4489a;
import ph.C4589b;
import sh.C4804a;
import ug.v0;
import uh.C4954a;
import v5.C5024d;
import vh.d;
import wh.C5113a;
import xh.C5207c;
import yh.C5348a;
import zh.C5425b;

/* loaded from: classes.dex */
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(c cVar) {
        try {
            cVar.f8091d.a(new AdjustSdk());
        } catch (Exception e10) {
            Log.e(TAG, "Error registering plugin adjust_sdk, com.adjust.sdk.flutter.AdjustSdk", e10);
        }
        try {
            cVar.f8091d.a(new a());
        } catch (Exception e11) {
            Log.e(TAG, "Error registering plugin app_icon_switcher, com.talabat.app_icon_switcher.AppIconSwitcherPlugin", e11);
        }
        try {
            cVar.f8091d.a(new C3376a());
        } catch (Exception e12) {
            Log.e(TAG, "Error registering plugin app_links, com.llfbandit.app_links.AppLinksPlugin", e12);
        }
        try {
            cVar.f8091d.a(new e());
        } catch (Exception e13) {
            Log.e(TAG, "Error registering plugin audioplayers_android, xyz.luan.audioplayers.AudioplayersPlugin", e13);
        }
        try {
            cVar.f8091d.a(new C4954a());
        } catch (Exception e14) {
            Log.e(TAG, "Error registering plugin battery_plus, dev.fluttercommunity.plus.battery.BatteryPlusPlugin", e14);
        }
        try {
            cVar.f8091d.a(new Og.c());
        } catch (Exception e15) {
            Log.e(TAG, "Error registering plugin benefit_pay, com.talabat.benefit_pay.BenefitPayPlugin", e15);
        }
        try {
            cVar.f8091d.a(new BrazePlugin());
        } catch (Exception e16) {
            Log.e(TAG, "Error registering plugin braze_plugin, com.braze.brazeplugin.BrazePlugin", e16);
        }
        try {
            cVar.f8091d.a(new Pg.a());
        } catch (Exception e17) {
            Log.e(TAG, "Error registering plugin card_tokenization, com.talabat.card_tokenization.CardTokenizationPlugin", e17);
        }
        try {
            cVar.f8091d.a(new d());
        } catch (Exception e18) {
            Log.e(TAG, "Error registering plugin connectivity_plus, dev.fluttercommunity.plus.connectivity.ConnectivityPlugin", e18);
        }
        try {
            cVar.f8091d.a(new Ch.e());
        } catch (Exception e19) {
            Log.e(TAG, "Error registering plugin country_geofence_notifications, flutter.plugins.country_geofence_notifications.CountryGeofenceNotificationsPlugin", e19);
        }
        try {
            cVar.f8091d.a(new i());
        } catch (Exception e20) {
            Log.e(TAG, "Error registering plugin device_info_plugin, com.talabat.device_info_plugin.DeviceInfoPlugin", e20);
        }
        try {
            cVar.f8091d.a(new C5113a());
        } catch (Exception e21) {
            Log.e(TAG, "Error registering plugin device_info_plus, dev.fluttercommunity.plus.device_info.DeviceInfoPlusPlugin", e21);
        }
        try {
            cVar.f8091d.a(new DhAdtechSdkFlutterPlugin());
        } catch (Exception e22) {
            Log.e(TAG, "Error registering plugin dh_adtech_sdk_flutter, com.deliveryhero.dh_adtech_sdk_flutter.DhAdtechSdkFlutterPlugin", e22);
        }
        try {
            cVar.f8091d.a(new tg.i());
        } catch (Exception e23) {
            Log.e(TAG, "Error registering plugin file_picker, com.mr.flutter.plugin.filepicker.FilePickerPlugin", e23);
        }
        try {
            cVar.f8091d.a(new l());
        } catch (Exception e24) {
            Log.e(TAG, "Error registering plugin firebase_analytics, io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin", e24);
        }
        try {
            cVar.f8091d.a(new Yh.c());
        } catch (Exception e25) {
            Log.e(TAG, "Error registering plugin firebase_core, io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin", e25);
        }
        try {
            cVar.f8091d.a(new Zh.c());
        } catch (Exception e26) {
            Log.e(TAG, "Error registering plugin firebase_crashlytics, io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin", e26);
        }
        try {
            cVar.f8091d.a(new m());
        } catch (Exception e27) {
            Log.e(TAG, "Error registering plugin firebase_database, io.flutter.plugins.firebase.database.FirebaseDatabasePlugin", e27);
        }
        try {
            cVar.f8091d.a(new ab.e());
        } catch (Exception e28) {
            Log.e(TAG, "Error registering plugin flutter_custom_tabs_android, com.github.droibit.flutter.plugins.customtabs.CustomTabsPlugin", e28);
        }
        try {
            cVar.f8091d.a(new InAppWebViewFlutterPlugin());
        } catch (Exception e29) {
            Log.e(TAG, "Error registering plugin flutter_inappwebview_android, com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin", e29);
        }
        try {
            cVar.f8091d.a(new C1526a());
        } catch (Exception e30) {
            Log.e(TAG, "Error registering plugin flutter_plugin_android_lifecycle, io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin", e30);
        }
        try {
            cVar.f8091d.a(new Eh.d());
        } catch (Exception e31) {
            Log.e(TAG, "Error registering plugin flutter_vibrate, flutter.plugins.vibrate.VibratePlugin", e31);
        }
        try {
            cVar.f8091d.a(new Dh.a());
        } catch (Exception e32) {
            Log.e(TAG, "Error registering plugin geofence_notifications, flutter.plugins.geofence_notifications.GeofenceNotificationsPlugin", e32);
        }
        try {
            cVar.f8091d.a(new C5024d());
        } catch (Exception e33) {
            Log.e(TAG, "Error registering plugin geolocator_android, com.baseflow.geolocator.GeolocatorPlugin", e33);
        }
        try {
            cVar.f8091d.a(new C1640o());
        } catch (Exception e34) {
            Log.e(TAG, "Error registering plugin google_maps_flutter_android, io.flutter.plugins.googlemaps.GoogleMapsPlugin", e34);
        }
        try {
            cVar.f8091d.a(new b());
        } catch (Exception e35) {
            Log.e(TAG, "Error registering plugin google_pay, com.talabat.googlepay.GooglePayPlugin", e35);
        }
        try {
            cVar.f8091d.a(new di.c());
        } catch (Exception e36) {
            Log.e(TAG, "Error registering plugin google_sign_in_android, io.flutter.plugins.googlesignin.GoogleSignInPlugin", e36);
        }
        try {
            cVar.f8091d.a(new HmsMap());
        } catch (Exception e37) {
            Log.e(TAG, "Error registering plugin huawei_map, com.huawei.hms.flutter.map.HmsMap", e37);
        }
        try {
            cVar.f8091d.a(new Xg.b());
        } catch (Exception e38) {
            Log.e(TAG, "Error registering plugin hyper_pay, com.talabat.hyper_pay.HyperPayPlugin", e38);
        }
        try {
            cVar.f8091d.a(new p());
        } catch (Exception e39) {
            Log.e(TAG, "Error registering plugin image_picker_android, io.flutter.plugins.imagepicker.ImagePickerPlugin", e39);
        }
        try {
            cVar.f8091d.a(new C4804a());
        } catch (Exception e40) {
            Log.e(TAG, "Error registering plugin in_app_review, dev.britannio.in_app_review.InAppReviewPlugin", e40);
        }
        try {
            cVar.f8091d.a(new C1603a());
        } catch (Exception e41) {
            Log.e(TAG, "Error registering plugin incognia_flutter, com.incognia.incognia_flutter.IncogniaFlutterPlugin", e41);
        }
        try {
            cVar.f8091d.a(new th.c());
        } catch (Exception e42) {
            Log.e(TAG, "Error registering plugin integration_test, dev.flutter.plugins.integration_test.IntegrationTestPlugin", e42);
        }
        try {
            cVar.f8091d.a(new JniPlugin());
        } catch (Exception e43) {
            Log.e(TAG, "Error registering plugin jni, com.github.dart_lang.jni.JniPlugin", e43);
        }
        try {
            cVar.f8091d.a(new JniFlutterPlugin());
        } catch (Exception e44) {
            Log.e(TAG, "Error registering plugin jni_flutter, com.github.dart_lang.jni_flutter.JniFlutterPlugin", e44);
        }
        try {
            cVar.f8091d.a(new Yg.e());
        } catch (Exception e45) {
            Log.e(TAG, "Error registering plugin live_activity_plugin, com.talabat.live_activity_plugin.LiveNotificationPlugin", e45);
        }
        try {
            cVar.f8091d.a(new Bh.a());
        } catch (Exception e46) {
            Log.e(TAG, "Error registering plugin map_launcher, dev.fluttered.map_launcher.MapLauncherPlugin", e46);
        }
        try {
            cVar.f8091d.a(new C4589b());
        } catch (Exception e47) {
            Log.e(TAG, "Error registering plugin mic_stream_recorder, com.yasinarik.mic_stream_recorder.MicStreamRecorderPlugin", e47);
        }
        try {
            cVar.f8091d.a(new Zg.b());
        } catch (Exception e48) {
            Log.e(TAG, "Error registering plugin mobile_services_type, com.talabat.mobile_services_type.MobileServicesTypePlugin", e48);
        }
        try {
            cVar.f8091d.a(new C5207c());
        } catch (Exception e49) {
            Log.e(TAG, "Error registering plugin network_info_plus, dev.fluttercommunity.plus.network_info.NetworkInfoPlusPlugin", e49);
        }
        try {
            cVar.f8091d.a(new C5348a());
        } catch (Exception e50) {
            Log.e(TAG, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin", e50);
        }
        try {
            cVar.f8091d.a(new C3315d());
        } catch (Exception e51) {
            Log.e(TAG, "Error registering plugin path_provider_android, io.flutter.plugins.pathprovider.PathProviderPlugin", e51);
        }
        try {
            cVar.f8091d.a(new C1153b());
        } catch (Exception e52) {
            Log.e(TAG, "Error registering plugin payment_native_storage, com.talabat.payment_native_storage.PaymentNativeStoragePlugin", e52);
        }
        try {
            cVar.f8091d.a(new g());
        } catch (Exception e53) {
            Log.e(TAG, "Error registering plugin performance_flutter_kit, com.talabat.performance.kit.PerformanceFlutterKitPlugin", e53);
        }
        try {
            cVar.f8091d.a(new A5.c());
        } catch (Exception e54) {
            Log.e(TAG, "Error registering plugin permission_handler_android, com.baseflow.permissionhandler.PermissionHandlerPlugin", e54);
        }
        try {
            cVar.f8091d.a(new fh.i());
        } catch (Exception e55) {
            Log.e(TAG, "Error registering plugin perseus_analytics, com.talabat.perseus.PerseusAnalyticsPlugin", e55);
        }
        try {
            cVar.f8091d.a(new fg.a());
        } catch (Exception e56) {
            Log.e(TAG, "Error registering plugin phone_number, com.julienvignali.phone_number.PhoneNumberPlugin", e56);
        }
        try {
            cVar.f8091d.a(new Me.d());
        } catch (Exception e57) {
            Log.e(TAG, "Error registering plugin recaptcha_enterprise_flutter, com.google.flutter.recaptcha.RecaptchaEnterprisePlugin", e57);
        }
        try {
            cVar.f8091d.a(new C3596a());
        } catch (Exception e58) {
            Log.e(TAG, "Error registering plugin record_android, com.llfbandit.record.RecordPlugin", e58);
        }
        try {
            cVar.f8091d.a(new Fh.b());
        } catch (Exception e59) {
            Log.e(TAG, "Error registering plugin restart_app, gabrimatic.info.restart.RestartPlugin", e59);
        }
        try {
            cVar.f8091d.a(new gh.d());
        } catch (Exception e60) {
            Log.e(TAG, "Error registering plugin secure_payment_redirection, com.talabat.secure_payment_redirection.SecurePaymentRedirectionPlugin", e60);
        }
        try {
            cVar.f8091d.a(new SentryFlutterPlugin());
        } catch (Exception e61) {
            Log.e(TAG, "Error registering plugin sentry_flutter, io.sentry.flutter.SentryFlutterPlugin", e61);
        }
        try {
            cVar.f8091d.a(new Dg.e());
        } catch (Exception e62) {
            Log.e(TAG, "Error registering plugin shake_flutter, com.shakebugs.flutter.ShakePlugin", e62);
        }
        try {
            cVar.f8091d.a(new C5425b());
        } catch (Exception e63) {
            Log.e(TAG, "Error registering plugin share_plus, dev.fluttercommunity.plus.share.SharePlusPlugin", e63);
        }
        try {
            cVar.f8091d.a(new C3380C());
        } catch (Exception e64) {
            Log.e(TAG, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", e64);
        }
        try {
            cVar.f8091d.a(new C3600d());
        } catch (Exception e65) {
            Log.e(TAG, "Error registering plugin shield_service_plugin, com.talabat.shield.ShieldServicePlugin", e65);
        }
        try {
            cVar.f8091d.a(new C4489a());
        } catch (Exception e66) {
            Log.e(TAG, "Error registering plugin sign_in_with_apple, com.aboutyou.dart_packages.sign_in_with_apple.SignInWithApplePlugin", e66);
        }
        try {
            cVar.f8091d.a(new kh.d());
        } catch (Exception e67) {
            Log.e(TAG, "Error registering plugin sign_in_with_facebook, com.talabat.sign_in_with_facebook.SignInWithFacebookPlugin", e67);
        }
        try {
            cVar.f8091d.a(new eg.g());
        } catch (Exception e68) {
            Log.e(TAG, "Error registering plugin sms_autofill, com.jaumard.smsautofill.SmsAutoFillPlugin", e68);
        }
        try {
            cVar.f8091d.a(new nh.p());
        } catch (Exception e69) {
            Log.e(TAG, "Error registering plugin sqflite_android, com.tekartik.sqflite.SqflitePlugin", e69);
        }
        try {
            cVar.f8091d.a(new r());
        } catch (Exception e70) {
            Log.e(TAG, "Error registering plugin talabat_video_player_android, io.flutter.plugins.talabatvideoplayer.TlbVideoPlayerPlugin", e70);
        }
        try {
            cVar.f8091d.a(new j());
        } catch (Exception e71) {
            Log.e(TAG, "Error registering plugin token_secure_storage, com.talabat.token_secure_storage.TokenSecureStoragePlugin", e71);
        }
        try {
            cVar.f8091d.a(new v0());
        } catch (Exception e72) {
            Log.e(TAG, "Error registering plugin universal_ble, com.navideck.universal_ble.UniversalBlePlugin", e72);
        }
        try {
            cVar.f8091d.a(new C3771f());
        } catch (Exception e73) {
            Log.e(TAG, "Error registering plugin url_launcher_android, io.flutter.plugins.urllauncher.UrlLauncherPlugin", e73);
        }
        try {
            cVar.f8091d.a(new C3950F());
        } catch (Exception e74) {
            Log.e(TAG, "Error registering plugin video_player_android, io.flutter.plugins.videoplayer.VideoPlayerPlugin", e74);
        }
        try {
            cVar.f8091d.a(new Ah.c());
        } catch (Exception e75) {
            Log.e(TAG, "Error registering plugin wakelock_plus, dev.fluttercommunity.plus.wakelock.WakelockPlusPlugin", e75);
        }
        try {
            cVar.f8091d.a(new a1());
        } catch (Exception e76) {
            Log.e(TAG, "Error registering plugin webview_flutter_android, io.flutter.plugins.webviewflutter.WebViewFlutterPlugin", e76);
        }
        try {
            cVar.f8091d.a(new C4257a());
        } catch (Exception e77) {
            Log.e(TAG, "Error registering plugin zaincash, com.talabat.zaincash.ZaincashPlugin", e77);
        }
    }
}
