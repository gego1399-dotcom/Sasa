package com.talabat;

import Ke.p;
import Mg.c;
import Mg.e;
import Mg.n;
import Mg.q;
import Mg.r;
import Rg.a;
import U6.f;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.braze.Braze;
import com.braze.configuration.BrazeConfig;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.deliveryhero.adtechsdk.AdtechSDK;
import com.google.android.gms.common.GoogleApiAvailability;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dl.J;
import dl.W;
import il.d;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/talabat/TalabatApplication;", "Landroid/app/Application;", "<init>", "()V", "Mg/q", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class TalabatApplication extends Application {

    /* renamed from: a, reason: collision with root package name */
    public final d f41524a = J.b(W.f42970a.plus(J.d()));

    @Override // android.app.Application
    public final void onCreate() {
        BrazeInAppMessageManager.Companion companion = BrazeInAppMessageManager.INSTANCE;
        companion.getInstance().setCustomInAppMessageViewFactory(new c());
        companion.getInstance().setCustomInAppMessageManagerListener(new q());
        SharedPreferences sharedPreferences = getSharedPreferences("FlutterSharedPreferences", 0);
        d coroutineScope = this.f41524a;
        Intrinsics.d(coroutineScope, "coroutineScope");
        C4061e c4061e = W.f42970a;
        ExecutorC4060d executorC4060d = ExecutorC4060d.f50774b;
        Continuation continuation = null;
        J.x(coroutineScope, executorC4060d, null, new a(this, null), 2);
        J.x(coroutineScope, executorC4060d, null, new p(this, continuation, 3), 2);
        J.x(coroutineScope, executorC4060d, null, new r(this, sharedPreferences, continuation, 0), 2);
        super.onCreate();
        BrazeConfig.Builder greatNetworkDataFlushInterval = new BrazeConfig.Builder().setApiKey((GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this) != 0 && HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(this) == 0) ? "0d387798-0f0b-43b6-8610-fea0ce9fe7fc" : "f880a0a8-df23-4a78-80ee-096cfd56ea67").setPushDeepLinkBackStackActivityEnabled(true).setPushHtmlRenderingEnabled(true).setPushDeepLinkBackStackActivityClass(FlutterLandingScreen.class).setCustomEndpoint("sdk.iad-01.braze.com").setSessionTimeout(60).setHandlePushDeepLinksAutomatically(true).setGreatNetworkDataFlushInterval(10);
        String string = getResources().getString(R.string.general_channel_name);
        Intrinsics.c(string, "getString(...)");
        BrazeConfig.Builder defaultNotificationChannelName = greatNetworkDataFlushInterval.setDefaultNotificationChannelName(string);
        String string2 = getResources().getString(R.string.general_channel_desc);
        Intrinsics.c(string2, "getString(...)");
        BrazeConfig build = defaultNotificationChannelName.setDefaultNotificationChannelDescription(string2).build();
        Braze.Companion companion2 = Braze.INSTANCE;
        companion2.configure(this, build);
        Object systemService = getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Mg.a.a(notificationManager, this, R.string.prospect_channel_id, R.string.prospect_channel_name, R.string.prospect_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.lifecycle_engagement_channel_id, R.string.lifecycle_engagement_channel_name, R.string.lifecycle_engagement_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.churning_winback_channel_id, R.string.churning_winback_channel_name, R.string.churning_winback_channel_name_desc, 224);
        Mg.a.a(notificationManager, this, R.string.adhoc_restaurant_deals_channel_id, R.string.adhoc_restaurant_deals_channel_name, R.string.adhoc_restaurant_deals_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.adhoc_marketing_vouchers_channel_id, R.string.adhoc_marketing_vouchers_channel_name, R.string.adhoc_marketing_vouchers_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.abandonments_channel_id, R.string.abandonments_channel_name, R.string.abandonments_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.app_feature_updates_channel_id, R.string.app_feature_updates_channel_name, R.string.app_feature_updates_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.transactional_channel_id, R.string.transactional_channel_name, R.string.transactional_channel_desc, 128);
        Mg.a.a(notificationManager, this, R.string.talabatgo_channel_id, R.string.talabatgo_channel_name, R.string.talabatgo_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.brand_updates_channel_id, R.string.brand_updates_channel_name, R.string.brand_updates_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.general_channel_id, R.string.general_channel_name, R.string.general_channel_desc, 224);
        Mg.a.a(notificationManager, this, R.string.chat_channel_id, R.string.chat_channel_name, R.string.chat_channel_desc, 224);
        Braze companion3 = companion2.getInstance(this);
        e eVar = new e();
        eVar.f10284a = new f();
        companion3.setImageLoader(eVar);
        AdtechSDK.Companion companion4 = AdtechSDK.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        companion4.setJsSandboxProvider(new n(applicationContext, coroutineScope));
    }

    @Override // android.app.Application
    public final void onTerminate() {
        super.onTerminate();
        J.h(this.f41524a, null);
    }
}
