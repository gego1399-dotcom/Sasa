package com.braze.brazeplugin;

import A2.j;
import B5.L;
import B5.T;
import C5.c;
import C5.e;
import C5.g;
import C5.i;
import C5.n;
import C5.p;
import C5.q;
import C5.r;
import Oh.b;
import Sh.f;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.braze.Braze;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import com.braze.enums.BrazePushEventType;
import com.braze.enums.Gender;
import com.braze.enums.Month;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.events.BrazePushEvent;
import com.braze.events.BrazeSdkAuthenticationErrorEvent;
import com.braze.events.SimpleValueCallback;
import com.braze.models.Banner;
import com.braze.models.FeatureFlag;
import com.braze.models.cards.Card;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.IInAppMessageImmersive;
import com.braze.models.inappmessage.MessageButton;
import com.braze.models.outgoing.AttributionData;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.support.BrazeLogger;
import com.braze.ui.activities.ContentCardsActivity;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.checkout.components.wallet.BuildConfig;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.protocol.User;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.collections.u;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 C2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001CB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\b*\u00020#2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J#\u00106\u001a\u0002052\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0002\b\u0003\u0018\u000103H\u0002¢\u0006\u0004\b6\u00107R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/braze/brazeplugin/BrazePlugin;", "Lio/flutter/plugin/common/d;", "LOh/b;", "LPh/a;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "binding", "onDetachedFromEngine", "onDetachedFromActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onReattachedToActivityForConfigChanges", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "onAttachedToActivity", "onDetachedFromActivityForConfigChanges", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Landroid/content/Context;", "context", "LSh/f;", "messenger", "initPlugin", "(Landroid/content/Context;LSh/f;)V", "Lcom/braze/events/BrazeSdkAuthenticationErrorEvent;", "errorEvent", "handleSdkAuthenticationError", "(Lcom/braze/events/BrazeSdkAuthenticationErrorEvent;)V", "Lcom/braze/Braze;", "Lkotlin/Function1;", "Lcom/braze/BrazeUser;", "block", "runOnUser", "(Lcom/braze/Braze;Lkotlin/jvm/functions/Function1;)V", "", "type", "Lcom/braze/enums/NotificationSubscriptionType;", "getSubscriptionType", "(Ljava/lang/String;)Lcom/braze/enums/NotificationSubscriptionType;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/braze/enums/Month;", "getMonth", "(I)Lcom/braze/enums/Month;", "", "arguments", "Lcom/braze/models/outgoing/BrazeProperties;", "convertToBrazeProperties", "(Ljava/util/Map;)Lcom/braze/models/outgoing/BrazeProperties;", "Landroid/content/Context;", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/plugin/common/MethodChannel;", "Lcom/braze/brazeplugin/FlutterConfiguration;", "flutterConfiguration", "Lcom/braze/brazeplugin/FlutterConfiguration;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "Landroid/app/Activity;", "activity", "Landroid/app/Activity;", "Companion", "braze_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BrazePlugin implements d, b, Ph.a {
    private static boolean isBrazePluginIsReady;
    private static Braze mockBrazeInstance;
    private Activity activity;
    private MethodChannel channel;
    private Context context;
    private FlutterConfiguration flutterConfiguration;
    private FlutterPlugin$FlutterPluginBinding flutterPluginBinding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static List<BrazePlugin> activePlugins = new ArrayList();
    private static List<BrazePushEvent> pendingPushEvents = new ArrayList();

    @Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\tH\u0007¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u0014J#\u0010\"\u001a\u00020\u00062\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00060\u001fH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020$2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b*\u0010+R(\u0010-\u001a\b\u0012\u0004\u0012\u00020 0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\rR(\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u00100\"\u0004\b4\u0010\rR\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/braze/brazeplugin/BrazePlugin$Companion;", "", "<init>", "()V", "Lcom/braze/models/inappmessage/IInAppMessage;", "inAppMessage", "", "processInAppMessage", "(Lcom/braze/models/inappmessage/IInAppMessage;)V", "", "Lcom/braze/models/cards/Card;", "contentCardList", "processContentCards", "(Ljava/util/List;)V", "Lcom/braze/models/Banner;", "bannerList", "processBanners", "Lcom/braze/events/BrazePushEvent;", "event", "processPushNotificationEvent", "(Lcom/braze/events/BrazePushEvent;)V", "Lcom/braze/models/FeatureFlag;", "featureFlagList", "processFeatureFlags", "Landroid/content/Context;", "context", "Lcom/braze/Braze;", "getBrazeInstance", "(Landroid/content/Context;)Lcom/braze/Braze;", "reprocessPendingPushEvents", "handlePushEvent", "Lkotlin/Function1;", "Lcom/braze/brazeplugin/BrazePlugin;", "block", "executeOnAllPlugins", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "bundle", "", "", "filteringKeys", "Lorg/json/JSONObject;", "convertToMap", "(Landroid/os/Bundle;Ljava/util/Set;)Lorg/json/JSONObject;", "", "activePlugins", "Ljava/util/List;", "getActivePlugins", "()Ljava/util/List;", "setActivePlugins", "pendingPushEvents", "getPendingPushEvents", "setPendingPushEvents", "", "isBrazePluginIsReady", "Z", "mockBrazeInstance", "Lcom/braze/Braze;", "braze_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BrazePushEventType.values().length];
                try {
                    iArr[BrazePushEventType.NOTIFICATION_RECEIVED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BrazePushEventType.NOTIFICATION_OPENED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final JSONObject convertToMap(Bundle bundle, Set<String> filteringKeys) {
            int collectionSizeOrDefault;
            JSONObject jSONObject = new JSONObject();
            Set<String> keySet = bundle.keySet();
            Intrinsics.c(keySet, "keySet(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : keySet) {
                if (!filteringKeys.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
            int l10 = z.l(collectionSizeOrDefault);
            if (l10 < 16) {
                l10 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                linkedHashMap.put(next, bundle.get((String) next));
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            return jSONObject;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JSONObject convertToMap$default(Companion companion, Bundle bundle, Set set, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                set = u.f50854a;
            }
            return companion.convertToMap(bundle, set);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void executeOnAllPlugins(Function1<? super BrazePlugin, Unit> block) {
            for (BrazePlugin brazePlugin : getActivePlugins()) {
                Activity activity = brazePlugin.activity;
                if (activity != null) {
                    activity.runOnUiThread(new j(5, block, brazePlugin));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Braze getBrazeInstance(Context context) {
            Braze braze = BrazePlugin.mockBrazeInstance;
            return braze == null ? Braze.INSTANCE.getInstance(context) : braze;
        }

        private final void handlePushEvent(BrazePushEvent event) {
            String str;
            int i10 = WhenMappings.$EnumSwitchMapping$0[event.getEventType().ordinal()];
            boolean z5 = true;
            if (i10 == 1) {
                str = "push_received";
            } else if (i10 != 2) {
                return;
            } else {
                str = "push_opened";
            }
            BrazeNotificationPayload notificationPayload = event.getNotificationPayload();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("payload_type", str);
            jSONObject.put("url", notificationPayload.getDeeplink());
            jSONObject.put("title", notificationPayload.getTitleText());
            jSONObject.put("body", notificationPayload.getContentText());
            jSONObject.put("summary_text", notificationPayload.getSummaryText());
            Integer notificationBadgeNumber = notificationPayload.getNotificationBadgeNumber();
            if (notificationBadgeNumber != null) {
                jSONObject.put("badge_count", notificationBadgeNumber.intValue());
            }
            long j10 = notificationPayload.getNotificationExtras().getLong("braze_push_received_timestamp");
            Long valueOf = Long.valueOf(j10);
            if (j10 == 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                jSONObject.put("timestamp", valueOf.longValue());
            }
            jSONObject.put("use_webview", Intrinsics.areEqual(notificationPayload.getNotificationExtras().getString("ab_use_webview"), "true"));
            jSONObject.put("is_silent", notificationPayload.getTitleText() == null && notificationPayload.getContentText() == null);
            if (!notificationPayload.getIsUninstallTrackingPush() && !notificationPayload.getShouldRefreshFeatureFlags()) {
                z5 = false;
            }
            jSONObject.put("is_braze_internal", z5);
            jSONObject.put("image_url", notificationPayload.getBigImageUrl());
            jSONObject.put(BuildConfig.PLATFORM_TYPE, convertToMap$default(BrazePlugin.INSTANCE, notificationPayload.getNotificationExtras(), null, 2, null));
            jSONObject.put("braze_properties", convertToMap(notificationPayload.getBrazeExtras(), o.i("appboy_image_url")));
            executeOnAllPlugins(new p(y.p(new Pair("pushEvent", jSONObject.toString())), 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handlePushEvent$lambda$12(HashMap hashMap, BrazePlugin it) {
            Intrinsics.d(it, "it");
            MethodChannel methodChannel = it.channel;
            if (methodChannel != null) {
                methodChannel.a("handleBrazePushNotificationEvent", hashMap, null);
                return Unit.INSTANCE;
            }
            Intrinsics.k("channel");
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String processBanners$lambda$4() {
            return "There are no active Braze Plugins. Not calling 'handleBrazeBanners'.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit processBanners$lambda$5(HashMap hashMap, BrazePlugin it) {
            Intrinsics.d(it, "it");
            MethodChannel methodChannel = it.channel;
            if (methodChannel != null) {
                methodChannel.a("handleBrazeBanners", hashMap, null);
                return Unit.INSTANCE;
            }
            Intrinsics.k("channel");
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String processContentCards$lambda$2() {
            return "There are no active Braze Plugins. Not calling 'handleBrazeContentCards'.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit processContentCards$lambda$3(HashMap hashMap, BrazePlugin it) {
            Intrinsics.d(it, "it");
            MethodChannel methodChannel = it.channel;
            if (methodChannel != null) {
                methodChannel.a("handleBrazeContentCards", hashMap, null);
                return Unit.INSTANCE;
            }
            Intrinsics.k("channel");
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String processFeatureFlags$lambda$13() {
            return "There are no active Braze Plugins. Not calling 'handleBrazeFeatureFlags'.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit processFeatureFlags$lambda$15(HashMap hashMap, BrazePlugin it) {
            Intrinsics.d(it, "it");
            MethodChannel methodChannel = it.channel;
            if (methodChannel != null) {
                methodChannel.a("handleBrazeFeatureFlags", hashMap, null);
                return Unit.INSTANCE;
            }
            Intrinsics.k("channel");
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String processInAppMessage$lambda$0() {
            return "There are no active Braze Plugins. Not calling 'handleBrazeInAppMessage'.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit processInAppMessage$lambda$1(HashMap hashMap, BrazePlugin it) {
            Intrinsics.d(it, "it");
            MethodChannel methodChannel = it.channel;
            if (methodChannel != null) {
                methodChannel.a("handleBrazeInAppMessage", hashMap, null);
                return Unit.INSTANCE;
            }
            Intrinsics.k("channel");
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String processPushNotificationEvent$lambda$6() {
            return "There are no active Braze Plugins. Not calling 'handleBrazePushNotificationEvent'. Storing the event for later processing.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reprocessPendingPushEvents() {
            if (getPendingPushEvents().isEmpty() || getActivePlugins().isEmpty() || !BrazePlugin.isBrazePluginIsReady) {
                return;
            }
            Iterator<T> it = getPendingPushEvents().iterator();
            while (it.hasNext()) {
                BrazePlugin.INSTANCE.handlePushEvent((BrazePushEvent) it.next());
            }
            getPendingPushEvents().clear();
        }

        public final List<BrazePlugin> getActivePlugins() {
            return BrazePlugin.activePlugins;
        }

        public final List<BrazePushEvent> getPendingPushEvents() {
            return BrazePlugin.pendingPushEvents;
        }

        public final void processBanners(List<Banner> bannerList) {
            Intrinsics.d(bannerList, "bannerList");
            if (getActivePlugins().isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(22), 6, (Object) null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Banner> it = bannerList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey().get("banner").toString());
            }
            executeOnAllPlugins(new p(y.p(new Pair("banners", arrayList)), 2));
        }

        public final void processContentCards(List<? extends Card> contentCardList) {
            Intrinsics.d(contentCardList, "contentCardList");
            if (getActivePlugins().isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C5.o(4), 6, (Object) null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<? extends Card> it = contentCardList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey().toString());
            }
            executeOnAllPlugins(new r(y.p(new Pair("contentCards", arrayList)), 1));
        }

        public final void processFeatureFlags(List<FeatureFlag> featureFlagList) {
            int collectionSizeOrDefault;
            Intrinsics.d(featureFlagList, "featureFlagList");
            if (getActivePlugins().isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C5.o(3), 6, (Object) null);
                return;
            }
            List<FeatureFlag> list = featureFlagList;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeatureFlag) it.next()).getKey().toString());
            }
            executeOnAllPlugins(new r(y.p(new Pair("featureFlags", arrayList)), 0));
        }

        public final void processInAppMessage(IInAppMessage inAppMessage) {
            Intrinsics.d(inAppMessage, "inAppMessage");
            if (getActivePlugins().isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(20), 6, (Object) null);
            } else {
                executeOnAllPlugins(new p(y.p(new Pair("inAppMessage", inAppMessage.getKey().toString())), 3));
            }
        }

        public final void processPushNotificationEvent(BrazePushEvent event) {
            Intrinsics.d(event, "event");
            if (!getActivePlugins().isEmpty() && BrazePlugin.isBrazePluginIsReady) {
                handlePushEvent(event);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(21), 6, (Object) null);
                getPendingPushEvents().add(event);
            }
        }

        private Companion() {
        }
    }

    private final BrazeProperties convertToBrazeProperties(Map<String, ?> arguments) {
        return arguments == null ? new BrazeProperties() : new BrazeProperties(new JSONObject(arguments));
    }

    private final Month getMonth(int value) {
        Month month = Month.INSTANCE.getMonth(value - 1);
        if (month != null) {
            return month;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(18), 6, (Object) null);
        return Month.JANUARY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getMonth$lambda$64() {
        return "Invalid `null` month. Defaulting to January.";
    }

    private final NotificationSubscriptionType getSubscriptionType(String type) {
        String obj = StringsKt.g2(type).toString();
        int hashCode = obj.hashCode();
        if (hashCode == -938807766) {
            if (obj.equals("SubscriptionType.unsubscribed")) {
                return NotificationSubscriptionType.UNSUBSCRIBED;
            }
            return null;
        }
        if (hashCode == 655408273) {
            if (obj.equals("SubscriptionType.subscribed")) {
                return NotificationSubscriptionType.SUBSCRIBED;
            }
            return null;
        }
        if (hashCode == 1559119849 && obj.equals("SubscriptionType.opted_in")) {
            return NotificationSubscriptionType.OPTED_IN;
        }
        return null;
    }

    private final void handleSdkAuthenticationError(BrazeSdkAuthenticationErrorEvent errorEvent) {
        if (activePlugins.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(19), 6, (Object) null);
        } else {
            INSTANCE.executeOnAllPlugins(new p(y.p(new Pair("sdkAuthenticationError", new JSONObject(y.p(new Pair("code", String.valueOf(errorEvent.getErrorCode())), new Pair(Param.REASON, errorEvent.getErrorReason()), new Pair("userId", errorEvent.getUserId())).toString()).toString())), 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleSdkAuthenticationError$lambda$62() {
        return "There are no active Braze Plugins. Not calling 'handleSdkAuthenticationError'.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSdkAuthenticationError$lambda$63(HashMap hashMap, BrazePlugin it) {
        Intrinsics.d(it, "it");
        MethodChannel methodChannel = it.channel;
        if (methodChannel != null) {
            methodChannel.a("handleSdkAuthenticationError", hashMap, null);
            return Unit.INSTANCE;
        }
        Intrinsics.k("channel");
        throw null;
    }

    private final void initPlugin(Context context, f messenger) {
        this.flutterConfiguration = new FlutterConfiguration(context);
        MethodChannel methodChannel = new MethodChannel(messenger, "braze_plugin");
        methodChannel.b(this);
        this.context = context;
        this.channel = methodChannel;
        activePlugins.add(this);
        INSTANCE.getBrazeInstance(context).subscribeToSdkAuthenticationFailures(new e(0, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPlugin$lambda$0(BrazePlugin brazePlugin, BrazeSdkAuthenticationErrorEvent message) {
        Intrinsics.d(message, "message");
        brazePlugin.handleSdkAuthenticationError(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onAttachedToActivity$lambda$1() {
        return "Running Flutter BrazePlugin automatic initialization";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$10() {
        return "Unexpected null parameter(s) in `addToCustomAttributeArray`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$11(String str, String str2, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.addToCustomAttributeArray(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$12() {
        return "Unexpected null parameter(s) in `removeFromCustomAttributeArray`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$13(String str, String str2, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.removeFromCustomAttributeArray(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$15() {
        return "Unexpected null parameter(s) in `setNestedCustomUserAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$16(String str, JSONObject jSONObject, boolean z5, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCustomUserAttribute(str, jSONObject, z5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$17() {
        return "Unexpected null parameter(s) in `setCustomUserAttributeArrayOfStrings`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$18(String str, String[] strArr, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCustomAttributeArray(str, strArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$20() {
        return "Unexpected null parameter(s) in `setCustomUserAttributeArrayOfObjects`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$21(String str, JSONArray jSONArray, BrazeUser user) {
        Intrinsics.d(user, "user");
        BrazeUser.setCustomAttribute$default(user, str, jSONArray, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$22() {
        return "Unexpected null parameter(s) in `setStringCustomUserAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$23(String str, String str2, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCustomUserAttribute(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$24() {
        return "Unexpected null key in `setDoubleCustomUserAttribute`";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$25(String str, double d7, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCustomUserAttribute(str, d7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$26() {
        return "Unexpected null key in `setDateCustomUserAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$27(String str, long j10, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCustomUserAttributeToSecondsFromEpoch(str, j10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$28() {
        return "Unexpected null key in `setIntCustomUserAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$29(String str, int i10, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCustomUserAttribute(str, i10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$30() {
        return "Unexpected null key in `incrementCustomUserAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$31(String str, int i10, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.incrementCustomUserAttribute(str, i10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$32() {
        return "Unexpected null key in `setBoolCustomUserAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$33(String str, boolean z5, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCustomUserAttribute(str, z5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$34() {
        return "Unexpected null key in `unsetCustomUserAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$35(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.unsetCustomUserAttribute(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$36() {
        return "Unexpected null type in `setPushNotificationSubscriptionType`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$37(NotificationSubscriptionType notificationSubscriptionType, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setPushNotificationSubscriptionType(notificationSubscriptionType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$38() {
        return "Unexpected null type in `setEmailNotificationSubscriptionType`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$39(NotificationSubscriptionType notificationSubscriptionType, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setEmailNotificationSubscriptionType(notificationSubscriptionType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$4(MethodChannel.Result result, BrazeUser it) {
        Intrinsics.d(it, "it");
        if (StringsKt.G1(it.getUserId())) {
            result.success(null);
        } else {
            result.success(it.getUserId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$40() {
        return "Unexpected null groupId in `addToSubscriptionGroup`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$41(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.addToSubscriptionGroup(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$42() {
        return "Unexpected null groupId in `removeFromSubscriptionGroup`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$43(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.removeFromSubscriptionGroup(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$44() {
        return "Unexpected null key in `setLocationCustomAttribute`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$45(String str, double d7, double d8, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setLocationCustomAttribute(str, d7, d8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$46(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setFirstName(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$47(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setLastName(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$48(int i10, Month month, int i11, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setDateOfBirth(i10, month, i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$49(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setEmail(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$50(Gender gender, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setGender(gender);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$51(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setLanguage(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$52(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setCountry(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$53(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setHomeCity(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$54(String str, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setPhoneNumber(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$55() {
        return "Unexpected null parameter(s) in `setAttributionData`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$56(AttributionData attributionData, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.setAttributionData(attributionData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$57() {
        return "Unexpected null parameter(s) in `setLastKnownLocation`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$58(Double d7, Double d8, Double d10, Double d11, BrazeUser user) {
        Intrinsics.d(user, "user");
        BrazeUser.setLastKnownLocation$default(user, d7.doubleValue(), d8.doubleValue(), d10, d11, null, 16, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$59() {
        return "Unexpected null id in `getFeatureFlagByID`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$6() {
        return "Unexpected null placementId in `getBanner`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$61() {
        return "Unexpected null id in `logFeatureFlagImpression`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$7() {
        return "Unexpected null ids in `requestBannersRefresh`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMethodCall$lambda$8() {
        return "Unexpected null parameter(s) in `addAlias`.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$9(String str, String str2, BrazeUser user) {
        Intrinsics.d(user, "user");
        user.addAlias(str, str2);
        return Unit.INSTANCE;
    }

    private final void runOnUser(Braze braze, final Function1<? super BrazeUser, Unit> function1) {
        braze.getCurrentUser(new SimpleValueCallback<BrazeUser>() { // from class: com.braze.brazeplugin.BrazePlugin$runOnUser$1
            @Override // com.braze.events.SimpleValueCallback, com.braze.events.IValueCallback
            public void onSuccess(BrazeUser value) {
                Intrinsics.d(value, "value");
                super.onSuccess((BrazePlugin$runOnUser$1) value);
                function1.invoke(value);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    @Override // Ph.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToActivity(io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding r13) {
        /*
            r12 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.d(r13, r0)
            android.app.Activity r0 = r13.getActivity()
            r12.activity = r0
            com.braze.brazeplugin.IntegrationInitializer r0 = com.braze.brazeplugin.IntegrationInitializer.INSTANCE
            boolean r1 = r0.isUninitialized()
            if (r1 == 0) goto L49
            com.braze.brazeplugin.FlutterConfiguration r1 = r12.flutterConfiguration
            r2 = 0
            java.lang.String r3 = "flutterConfiguration"
            if (r1 == 0) goto L4b
            boolean r1 = r1.isAutomaticInitializationEnabled()
            if (r1 == 0) goto L49
            com.braze.support.BrazeLogger r4 = com.braze.support.BrazeLogger.INSTANCE
            com.braze.support.BrazeLogger$Priority r6 = com.braze.support.BrazeLogger.Priority.f25327I
            B5.L r9 = new B5.L
            r1 = 8
            r9.<init>(r1)
            r10 = 6
            r11 = 0
            r7 = 0
            r8 = 0
            r5 = r12
            com.braze.support.BrazeLogger.brazelog$default(r4, r5, r6, r7, r8, r9, r10, r11)
            android.app.Activity r1 = r5.activity
            if (r1 == 0) goto L50
            android.app.Application r1 = r1.getApplication()
            if (r1 == 0) goto L50
            com.braze.brazeplugin.FlutterConfiguration r4 = r5.flutterConfiguration
            if (r4 == 0) goto L45
            r0.initializePlugin$braze_plugin_release(r1, r4)
            goto L50
        L45:
            kotlin.jvm.internal.Intrinsics.k(r3)
            throw r2
        L49:
            r5 = r12
            goto L50
        L4b:
            r5 = r12
            kotlin.jvm.internal.Intrinsics.k(r3)
            throw r2
        L50:
            io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding r0 = r5.flutterPluginBinding
            if (r0 == 0) goto L77
            com.braze.brazeplugin.BrazeUIHandler r1 = new com.braze.brazeplugin.BrazeUIHandler
            Sh.f r2 = r0.f47278c
            java.lang.String r3 = "getBinaryMessenger(...)"
            kotlin.jvm.internal.Intrinsics.c(r2, r3)
            r1.<init>(r2)
            io.flutter.plugin.platform.j r0 = r0.f47280e
            com.braze.brazeplugin.BrazeBannerViewFactory r2 = new com.braze.brazeplugin.BrazeBannerViewFactory
            android.app.Activity r13 = r13.getActivity()
            java.lang.String r3 = "getActivity(...)"
            kotlin.jvm.internal.Intrinsics.c(r13, r3)
            r2.<init>(r1, r13)
            I2.b r0 = (I2.C0484b) r0
            java.lang.String r13 = "BrazeBannerView"
            r0.d(r13, r2)
        L77:
            com.braze.brazeplugin.BrazePlugin$Companion r13 = com.braze.brazeplugin.BrazePlugin.INSTANCE
            com.braze.brazeplugin.BrazePlugin.Companion.access$reprocessPendingPushEvents(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.brazeplugin.BrazePlugin.onAttachedToActivity(io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding):void");
    }

    @Override // Oh.b
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        f fVar = flutterPluginBinding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        initPlugin(context, fVar);
        this.flutterPluginBinding = flutterPluginBinding;
    }

    @Override // Ph.a
    public void onDetachedFromActivity() {
        this.activity = null;
    }

    @Override // Ph.a
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        activePlugins.remove(this);
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Boolean bool;
        ArrayList arrayList;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        JSONObject key;
        Object obj;
        int collectionSizeOrDefault3;
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        Intrinsics.d(result, "result");
        try {
            if (str != null) {
                try {
                    String str2 = "";
                    Object obj2 = null;
                    try {
                        switch (str.hashCode()) {
                            case -2131879013:
                                if (!str.equals("changeUser")) {
                                    result.notImplemented();
                                    Unit unit = Unit.INSTANCE;
                                }
                                String str3 = (String) call.a("userId");
                                String str4 = (String) call.a("sdkAuthSignature");
                                if (str4 == null) {
                                    Companion companion = INSTANCE;
                                    Context context = this.context;
                                    if (context == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion.getBrazeInstance(context).changeUser(str3);
                                } else {
                                    Companion companion2 = INSTANCE;
                                    Context context2 = this.context;
                                    if (context2 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion2.getBrazeInstance(context2).changeUser(str3, str4);
                                }
                                Unit unit2 = Unit.INSTANCE;
                                return;
                            case -1981695516:
                                if (!str.equals("setGoogleAdvertisingId")) {
                                    result.notImplemented();
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                String str5 = (String) call.a(User.JsonKeys.ID);
                                if (str5 == null || (bool = (Boolean) call.a("adTrackingEnabled")) == null) {
                                    return;
                                }
                                boolean booleanValue = bool.booleanValue();
                                Companion companion3 = INSTANCE;
                                Context context3 = this.context;
                                if (context3 == null) {
                                    Intrinsics.k("context");
                                    throw null;
                                }
                                companion3.getBrazeInstance(context3).setGoogleAdvertisingId(str5, booleanValue);
                                Unit unit4 = Unit.INSTANCE;
                                return;
                            case -1618914254:
                                if (!str.equals("disableSDK")) {
                                    result.notImplemented();
                                    Unit unit32 = Unit.INSTANCE;
                                }
                                Braze.Companion companion4 = Braze.INSTANCE;
                                Context context4 = this.context;
                                if (context4 == null) {
                                    Intrinsics.k("context");
                                    throw null;
                                }
                                companion4.disableSdk(context4);
                                Unit unit5 = Unit.INSTANCE;
                                return;
                            case -1448662595:
                                if (!str.equals("launchContentCards")) {
                                    result.notImplemented();
                                    Unit unit322 = Unit.INSTANCE;
                                }
                                if (this.activity != null) {
                                    Intent intent = new Intent(this.activity, (Class<?>) ContentCardsActivity.class);
                                    intent.setFlags(872415232);
                                    Context context5 = this.context;
                                    if (context5 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    context5.startActivity(intent);
                                }
                                Unit unit6 = Unit.INSTANCE;
                                return;
                            case -1396998068:
                                if (!str.equals("setBrazePluginIsReady")) {
                                    result.notImplemented();
                                    Unit unit3222 = Unit.INSTANCE;
                                } else {
                                    isBrazePluginIsReady = true;
                                    INSTANCE.reprocessPendingPushEvents();
                                    Unit unit7 = Unit.INSTANCE;
                                    return;
                                }
                            case -1284111084:
                                if (!str.equals("setBoolCustomUserAttribute")) {
                                    result.notImplemented();
                                    Unit unit32222 = Unit.INSTANCE;
                                }
                                final String str6 = (String) call.a("key");
                                Boolean bool2 = (Boolean) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                final boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                                if (str6 == null) {
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(14), 6, (Object) null);
                                    return;
                                }
                                Companion companion5 = INSTANCE;
                                Context context6 = this.context;
                                if (context6 == null) {
                                    Intrinsics.k("context");
                                    throw null;
                                }
                                runOnUser(companion5.getBrazeInstance(context6), new Function1() { // from class: C5.f
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        Unit onMethodCall$lambda$33;
                                        onMethodCall$lambda$33 = BrazePlugin.onMethodCall$lambda$33(str6, booleanValue2, (BrazeUser) obj3);
                                        return onMethodCall$lambda$33;
                                    }
                                });
                                Unit unit8 = Unit.INSTANCE;
                                return;
                            case -1263769041:
                                if (!str.equals("addAlias")) {
                                    break;
                                } else {
                                    final String str7 = (String) call.a("aliasName");
                                    final String str8 = (String) call.a("aliasLabel");
                                    if (str7 == null || str8 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(22), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion6 = INSTANCE;
                                    Context context7 = this.context;
                                    if (context7 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    final int i10 = 0;
                                    runOnUser(companion6.getBrazeInstance(context7), new Function1() { // from class: C5.m
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            Unit onMethodCall$lambda$9;
                                            Unit onMethodCall$lambda$11;
                                            Unit onMethodCall$lambda$13;
                                            Unit onMethodCall$lambda$23;
                                            switch (i10) {
                                                case 0:
                                                    onMethodCall$lambda$9 = BrazePlugin.onMethodCall$lambda$9(str7, str8, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$9;
                                                case 1:
                                                    onMethodCall$lambda$11 = BrazePlugin.onMethodCall$lambda$11(str7, str8, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$11;
                                                case 2:
                                                    onMethodCall$lambda$13 = BrazePlugin.onMethodCall$lambda$13(str7, str8, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$13;
                                                default:
                                                    onMethodCall$lambda$23 = BrazePlugin.onMethodCall$lambda$23(str7, str8, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$23;
                                            }
                                        }
                                    });
                                    Unit unit9 = Unit.INSTANCE;
                                    return;
                                }
                            case -1227761272:
                                if (!str.equals("setSdkAuthenticationSignature")) {
                                    break;
                                } else {
                                    String str9 = (String) call.a("sdkAuthSignature");
                                    if (str9 != null) {
                                        Companion companion7 = INSTANCE;
                                        Context context8 = this.context;
                                        if (context8 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        companion7.getBrazeInstance(context8).setSdkAuthenticationSignature(str9);
                                    }
                                    Unit unit10 = Unit.INSTANCE;
                                    return;
                                }
                            case -1146185036:
                                if (!str.equals("removeFromSubscriptionGroup")) {
                                    break;
                                } else {
                                    String str10 = (String) call.a("groupId");
                                    if (str10 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(20), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion8 = INSTANCE;
                                    Context context9 = this.context;
                                    if (context9 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion8.getBrazeInstance(context9), new g(str10, 2));
                                    Unit unit11 = Unit.INSTANCE;
                                    return;
                                }
                            case -1107875961:
                                if (!str.equals("getDeviceId")) {
                                    break;
                                } else {
                                    Companion companion9 = INSTANCE;
                                    Context context10 = this.context;
                                    if (context10 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    result.success(companion9.getBrazeInstance(context10).getDeviceId());
                                    Unit unit12 = Unit.INSTANCE;
                                    return;
                                }
                            case -1058498415:
                                if (!str.equals("wipeData")) {
                                    break;
                                } else {
                                    Braze.Companion companion10 = Braze.INSTANCE;
                                    Context context11 = this.context;
                                    if (context11 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion10.wipeData(context11);
                                    Unit unit13 = Unit.INSTANCE;
                                    return;
                                }
                            case -1056030027:
                                if (!str.equals("setSdkAuthenticationDelegate")) {
                                    break;
                                } else {
                                    Unit unit14 = Unit.INSTANCE;
                                    return;
                                }
                            case -1043223038:
                                if (!str.equals("requestContentCardsRefresh")) {
                                    break;
                                } else {
                                    Companion companion11 = INSTANCE;
                                    Context context12 = this.context;
                                    if (context12 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion11.getBrazeInstance(context12).requestContentCardsRefresh();
                                    Unit unit15 = Unit.INSTANCE;
                                    return;
                                }
                            case -991721531:
                                if (!str.equals("logCustomEvent")) {
                                    break;
                                } else {
                                    String str11 = (String) call.a("eventName");
                                    BrazeProperties convertToBrazeProperties = convertToBrazeProperties((Map) call.a("properties"));
                                    Companion companion12 = INSTANCE;
                                    Context context13 = this.context;
                                    if (context13 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion12.getBrazeInstance(context13).logCustomEvent(str11, convertToBrazeProperties);
                                    Unit unit16 = Unit.INSTANCE;
                                    return;
                                }
                            case -869195440:
                                if (!str.equals("setCustomUserAttributeArrayOfStrings")) {
                                    break;
                                } else {
                                    String str12 = (String) call.a("key");
                                    List list = (List) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    String[] strArr = list != null ? (String[]) list.toArray(new String[0]) : null;
                                    if (str12 != null && strArr != null) {
                                        Companion companion13 = INSTANCE;
                                        Context context14 = this.context;
                                        if (context14 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        runOnUser(companion13.getBrazeInstance(context14), new q(0, (Object) str12, (Object) strArr));
                                        Unit unit17 = Unit.INSTANCE;
                                        return;
                                    }
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(26), 6, (Object) null);
                                    return;
                                }
                            case -811628443:
                                if (!str.equals("logPurchase")) {
                                    break;
                                } else {
                                    String str13 = (String) call.a("productId");
                                    String str14 = (String) call.a("currencyCode");
                                    Double d7 = (Double) call.a("price");
                                    double doubleValue = d7 != null ? d7.doubleValue() : 0.0d;
                                    Integer num = (Integer) call.a("quantity");
                                    int intValue = num != null ? num.intValue() : 1;
                                    BrazeProperties convertToBrazeProperties2 = convertToBrazeProperties((Map) call.a("properties"));
                                    Companion companion14 = INSTANCE;
                                    Context context15 = this.context;
                                    if (context15 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion14.getBrazeInstance(context15).logPurchase(str13, str14, new BigDecimal(doubleValue), intValue, convertToBrazeProperties2);
                                    Unit unit18 = Unit.INSTANCE;
                                    return;
                                }
                            case -792744658:
                                if (!str.equals("logContentCardImpression")) {
                                    break;
                                } else {
                                    String str15 = (String) call.a("contentCardString");
                                    if (str15 != null) {
                                        Companion companion15 = INSTANCE;
                                        Context context16 = this.context;
                                        if (context16 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        Card deserializeContentCard = companion15.getBrazeInstance(context16).deserializeContentCard(str15);
                                        if (deserializeContentCard != null) {
                                            deserializeContentCard.logImpression();
                                        }
                                    }
                                    Unit unit19 = Unit.INSTANCE;
                                    return;
                                }
                            case -760422984:
                                if (!str.equals("requestImmediateDataFlush")) {
                                    break;
                                } else {
                                    Companion companion16 = INSTANCE;
                                    Context context17 = this.context;
                                    if (context17 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion16.getBrazeInstance(context17).requestImmediateDataFlush();
                                    Unit unit20 = Unit.INSTANCE;
                                    return;
                                }
                            case -721841540:
                                if (!str.equals("setEmailNotificationSubscriptionType")) {
                                    break;
                                } else {
                                    String str16 = (String) call.a("type");
                                    if (str16 != null) {
                                        str2 = str16;
                                    }
                                    final NotificationSubscriptionType subscriptionType = getSubscriptionType(str2);
                                    if (subscriptionType == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(18), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion17 = INSTANCE;
                                    Context context18 = this.context;
                                    if (context18 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    final int i11 = 1;
                                    runOnUser(companion17.getBrazeInstance(context18), new Function1() { // from class: C5.h
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            Unit onMethodCall$lambda$37;
                                            Unit onMethodCall$lambda$39;
                                            switch (i11) {
                                                case 0:
                                                    onMethodCall$lambda$37 = BrazePlugin.onMethodCall$lambda$37(subscriptionType, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$37;
                                                default:
                                                    onMethodCall$lambda$39 = BrazePlugin.onMethodCall$lambda$39(subscriptionType, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$39;
                                            }
                                        }
                                    });
                                    Unit unit21 = Unit.INSTANCE;
                                    return;
                                }
                            case -703008304:
                                if (!str.equals("setDateCustomUserAttribute")) {
                                    break;
                                } else {
                                    String str17 = (String) call.a("key");
                                    Integer num2 = (Integer) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    long intValue2 = num2 != null ? num2.intValue() : 0;
                                    if (str17 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(10), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion18 = INSTANCE;
                                    Context context19 = this.context;
                                    if (context19 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion18.getBrazeInstance(context19), new c(str17, intValue2));
                                    Unit unit22 = Unit.INSTANCE;
                                    return;
                                }
                            case -670372238:
                                if (!str.equals("updateTrackingPropertyAllowList")) {
                                    break;
                                } else {
                                    Unit unit23 = Unit.INSTANCE;
                                    return;
                                }
                            case -647085086:
                                if (!str.equals("setCustomUserAttributeArrayOfObjects")) {
                                    break;
                                } else {
                                    String str18 = (String) call.a("key");
                                    List list2 = (List) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    if (list2 != null) {
                                        List list3 = list2;
                                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                                        arrayList = new ArrayList(collectionSizeOrDefault);
                                        Iterator it = list3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(new JSONObject((Map) it.next()));
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    JSONArray jSONArray = new JSONArray((Collection) arrayList);
                                    if (str18 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C5.o(1), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion19 = INSTANCE;
                                    Context context20 = this.context;
                                    if (context20 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion19.getBrazeInstance(context20), new q(1, (Object) str18, (Object) jSONArray));
                                    Unit unit24 = Unit.INSTANCE;
                                    return;
                                }
                            case -638032980:
                                if (!str.equals("refreshFeatureFlags")) {
                                    break;
                                } else {
                                    Companion companion20 = INSTANCE;
                                    Context context21 = this.context;
                                    if (context21 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion20.getBrazeInstance(context21).refreshFeatureFlags();
                                    Unit unit25 = Unit.INSTANCE;
                                    return;
                                }
                            case -631666761:
                                if (!str.equals("enableSDK")) {
                                    break;
                                } else {
                                    Braze.Companion companion21 = Braze.INSTANCE;
                                    Context context22 = this.context;
                                    if (context22 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion21.enableSdk(context22);
                                    Unit unit26 = Unit.INSTANCE;
                                    return;
                                }
                            case -614455072:
                                if (!str.equals("setLastKnownLocation")) {
                                    break;
                                } else {
                                    Double d8 = (Double) call.a(Param.LATITUDE);
                                    Double d10 = (Double) call.a(Param.LONGITUDE);
                                    Double d11 = (Double) call.a(Param.ACCURACY);
                                    Double d12 = (Double) call.a(Param.ALTITUDE);
                                    if (d8 != null && d10 != null) {
                                        Companion companion22 = INSTANCE;
                                        Context context23 = this.context;
                                        if (context23 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        runOnUser(companion22.getBrazeInstance(context23), new n(d8, d10, d12, d11, 0));
                                        Unit unit27 = Unit.INSTANCE;
                                        return;
                                    }
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(24), 6, (Object) null);
                                    return;
                                }
                            case -510261241:
                                if (!str.equals("setAttributionData")) {
                                    break;
                                } else {
                                    String str19 = (String) call.a("network");
                                    String str20 = (String) call.a("campaign");
                                    String str21 = (String) call.a("adGroup");
                                    String str22 = (String) call.a("creative");
                                    if (str19 != null && str20 != null && str21 != null && str22 != null) {
                                        AttributionData attributionData = new AttributionData(str19, str20, str21, str22);
                                        Companion companion23 = INSTANCE;
                                        Context context24 = this.context;
                                        if (context24 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        runOnUser(companion23.getBrazeInstance(context24), new i(2, attributionData));
                                        Unit unit28 = Unit.INSTANCE;
                                        return;
                                    }
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(23), 6, (Object) null);
                                    return;
                                }
                            case -433325406:
                                if (!str.equals("getCachedContentCards")) {
                                    break;
                                } else {
                                    Companion companion24 = INSTANCE;
                                    Context context25 = this.context;
                                    if (context25 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    List<Card> cachedContentCards = companion24.getBrazeInstance(context25).getCachedContentCards();
                                    if (cachedContentCards != null) {
                                        List<Card> list4 = cachedContentCards;
                                        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                                        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                                        Iterator<T> it2 = list4.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add(((Card) it2.next()).getKey().toString());
                                        }
                                        result.success(arrayList2);
                                    }
                                    Unit unit29 = Unit.INSTANCE;
                                    return;
                                }
                            case -424143289:
                                if (!str.equals("logFeatureFlagImpression")) {
                                    break;
                                } else {
                                    String str23 = (String) call.a(User.JsonKeys.ID);
                                    if (str23 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(27), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion25 = INSTANCE;
                                    Context context26 = this.context;
                                    if (context26 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion25.getBrazeInstance(context26).logFeatureFlagImpression(str23);
                                    Unit unit30 = Unit.INSTANCE;
                                    return;
                                }
                            case -363470636:
                                if (!str.equals("setCountry")) {
                                    break;
                                } else {
                                    String str24 = (String) call.a("country");
                                    Companion companion26 = INSTANCE;
                                    Context context27 = this.context;
                                    if (context27 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion26.getBrazeInstance(context27), new g(str24, 7));
                                    Unit unit31 = Unit.INSTANCE;
                                    return;
                                }
                            case -208022518:
                                if (!str.equals("addToCustomAttributeArray")) {
                                    break;
                                } else {
                                    final String str25 = (String) call.a("key");
                                    final String str26 = (String) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    if (str25 != null && str26 != null) {
                                        Companion companion27 = INSTANCE;
                                        Context context28 = this.context;
                                        if (context28 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        Braze brazeInstance = companion27.getBrazeInstance(context28);
                                        final int i12 = 1;
                                        runOnUser(brazeInstance, new Function1() { // from class: C5.m
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Unit onMethodCall$lambda$9;
                                                Unit onMethodCall$lambda$11;
                                                Unit onMethodCall$lambda$13;
                                                Unit onMethodCall$lambda$23;
                                                switch (i12) {
                                                    case 0:
                                                        onMethodCall$lambda$9 = BrazePlugin.onMethodCall$lambda$9(str25, str26, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$9;
                                                    case 1:
                                                        onMethodCall$lambda$11 = BrazePlugin.onMethodCall$lambda$11(str25, str26, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$11;
                                                    case 2:
                                                        onMethodCall$lambda$13 = BrazePlugin.onMethodCall$lambda$13(str25, str26, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$13;
                                                    default:
                                                        onMethodCall$lambda$23 = BrazePlugin.onMethodCall$lambda$23(str25, str26, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$23;
                                                }
                                            }
                                        });
                                        Unit unit33 = Unit.INSTANCE;
                                        return;
                                    }
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(28), 6, (Object) null);
                                    return;
                                }
                            case -187323801:
                                if (!str.equals("setNestedCustomUserAttribute")) {
                                    break;
                                } else {
                                    final String str27 = (String) call.a("key");
                                    Map map = (Map) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    final JSONObject jSONObject = map != null ? new JSONObject(map) : null;
                                    Boolean bool3 = (Boolean) call.a("merge");
                                    final boolean booleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                                    if (str27 != null && jSONObject != null) {
                                        Companion companion28 = INSTANCE;
                                        Context context29 = this.context;
                                        if (context29 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        runOnUser(companion28.getBrazeInstance(context29), new Function1() { // from class: C5.l
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Unit onMethodCall$lambda$16;
                                                onMethodCall$lambda$16 = BrazePlugin.onMethodCall$lambda$16(str27, jSONObject, booleanValue3, (BrazeUser) obj3);
                                                return onMethodCall$lambda$16;
                                            }
                                        });
                                        Unit unit34 = Unit.INSTANCE;
                                        return;
                                    }
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C5.o(0), 6, (Object) null);
                                    return;
                                }
                            case 30334285:
                                if (!str.equals("setDoubleCustomUserAttribute")) {
                                    break;
                                } else {
                                    final String str28 = (String) call.a("key");
                                    Double d13 = (Double) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    final double doubleValue2 = d13 != null ? d13.doubleValue() : 0.0d;
                                    if (str28 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(9), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion29 = INSTANCE;
                                    Context context30 = this.context;
                                    if (context30 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion29.getBrazeInstance(context30), new Function1() { // from class: C5.b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            Unit onMethodCall$lambda$25;
                                            onMethodCall$lambda$25 = BrazePlugin.onMethodCall$lambda$25(str28, doubleValue2, (BrazeUser) obj3);
                                            return onMethodCall$lambda$25;
                                        }
                                    });
                                    Unit unit35 = Unit.INSTANCE;
                                    return;
                                }
                            case 130003172:
                                if (!str.equals("logContentCardDismissed")) {
                                    break;
                                } else {
                                    String str29 = (String) call.a("contentCardString");
                                    if (str29 != null) {
                                        Companion companion30 = INSTANCE;
                                        Context context31 = this.context;
                                        if (context31 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        Card deserializeContentCard2 = companion30.getBrazeInstance(context31).deserializeContentCard(str29);
                                        if (deserializeContentCard2 != null) {
                                            deserializeContentCard2.setDismissed(true);
                                            Unit unit36 = Unit.INSTANCE;
                                        }
                                    }
                                    Unit unit37 = Unit.INSTANCE;
                                    return;
                                }
                            case 195984819:
                                if (!str.equals("setIntCustomUserAttribute")) {
                                    break;
                                } else {
                                    String str30 = (String) call.a("key");
                                    Integer num3 = (Integer) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    int intValue3 = num3 != null ? num3.intValue() : 0;
                                    if (str30 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(12), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion31 = INSTANCE;
                                    Context context32 = this.context;
                                    if (context32 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion31.getBrazeInstance(context32), new C5.d(str30, intValue3, 0));
                                    Unit unit38 = Unit.INSTANCE;
                                    return;
                                }
                            case 231885251:
                                if (!str.equals("setGender")) {
                                    break;
                                } else {
                                    Gender gender = Gender.INSTANCE.getGender((String) call.a("gender"));
                                    Companion companion32 = INSTANCE;
                                    Context context33 = this.context;
                                    if (context33 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion32.getBrazeInstance(context33), new i(1, gender));
                                    Unit unit39 = Unit.INSTANCE;
                                    return;
                                }
                            case 299672098:
                                if (!str.equals("getBanner")) {
                                    break;
                                } else {
                                    String str31 = (String) call.a("placementId");
                                    if (str31 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(11), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion33 = INSTANCE;
                                    Context context34 = this.context;
                                    if (context34 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    Banner banner = companion33.getBrazeInstance(context34).getBanner(str31);
                                    if (banner != null && (key = banner.getKey()) != null && (obj = key.get("banner")) != null) {
                                        obj2 = obj.toString();
                                    }
                                    result.success(obj2);
                                    Unit unit40 = Unit.INSTANCE;
                                    return;
                                }
                            case 365067907:
                                if (!str.equals("requestBannersRefresh")) {
                                    break;
                                } else {
                                    List<String> list5 = (List) call.a("placementIds");
                                    if (list5 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(17), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion34 = INSTANCE;
                                    Context context35 = this.context;
                                    if (context35 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion34.getBrazeInstance(context35).requestBannersRefresh(list5);
                                    result.success("`requestBannersRefresh` called.");
                                    Unit unit41 = Unit.INSTANCE;
                                    return;
                                }
                            case 375730650:
                                if (!str.equals("setLanguage")) {
                                    break;
                                } else {
                                    String str32 = (String) call.a("language");
                                    Companion companion35 = INSTANCE;
                                    Context context36 = this.context;
                                    if (context36 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion35.getBrazeInstance(context36), new g(str32, 6));
                                    Unit unit42 = Unit.INSTANCE;
                                    return;
                                }
                            case 529720515:
                                if (!str.equals("setLastName")) {
                                    break;
                                } else {
                                    String str33 = (String) call.a("lastName");
                                    Companion companion36 = INSTANCE;
                                    Context context37 = this.context;
                                    if (context37 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion36.getBrazeInstance(context37), new g(str33, 4));
                                    Unit unit43 = Unit.INSTANCE;
                                    return;
                                }
                            case 584576454:
                                if (!str.equals("logInAppMessageButtonClicked")) {
                                    break;
                                } else {
                                    Companion companion37 = INSTANCE;
                                    Context context38 = this.context;
                                    if (context38 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    IInAppMessage deserializeInAppMessageString = companion37.getBrazeInstance(context38).deserializeInAppMessageString((String) call.a("inAppMessageString"));
                                    if (deserializeInAppMessageString instanceof IInAppMessageImmersive) {
                                        Integer num4 = (Integer) call.a("buttonId");
                                        int intValue4 = num4 != null ? num4.intValue() : 0;
                                        Iterator<MessageButton> it3 = ((IInAppMessageImmersive) deserializeInAppMessageString).getMessageButtons().iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                MessageButton next = it3.next();
                                                if (next.getId() == intValue4) {
                                                    ((IInAppMessageImmersive) deserializeInAppMessageString).logButtonClick(next);
                                                }
                                            }
                                        }
                                    }
                                    Unit unit44 = Unit.INSTANCE;
                                    return;
                                }
                            case 650064796:
                                if (!str.equals("registerPushToken")) {
                                    break;
                                } else {
                                    String str34 = (String) call.a("pushToken");
                                    Companion companion38 = INSTANCE;
                                    Context context39 = this.context;
                                    if (context39 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion38.getBrazeInstance(context39).setRegisteredPushToken(str34);
                                    Unit unit45 = Unit.INSTANCE;
                                    return;
                                }
                            case 689992853:
                                if (!str.equals("setPhoneNumber")) {
                                    break;
                                } else {
                                    String str35 = (String) call.a("phoneNumber");
                                    Companion companion39 = INSTANCE;
                                    Context context40 = this.context;
                                    if (context40 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion39.getBrazeInstance(context40), new g(str35, 9));
                                    Unit unit46 = Unit.INSTANCE;
                                    return;
                                }
                            case 701965116:
                                if (!str.equals("getAllFeatureFlags")) {
                                    break;
                                } else {
                                    Companion companion40 = INSTANCE;
                                    Context context41 = this.context;
                                    if (context41 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    List<FeatureFlag> allFeatureFlags = companion40.getBrazeInstance(context41).getAllFeatureFlags();
                                    collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(allFeatureFlags, 10);
                                    ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault3);
                                    Iterator<T> it4 = allFeatureFlags.iterator();
                                    while (it4.hasNext()) {
                                        arrayList3.add(((FeatureFlag) it4.next()).getKey().toString());
                                    }
                                    result.success(arrayList3);
                                    Unit unit47 = Unit.INSTANCE;
                                    return;
                                }
                            case 716673560:
                                if (!str.equals("logInAppMessageClicked")) {
                                    break;
                                } else {
                                    Companion companion41 = INSTANCE;
                                    Context context42 = this.context;
                                    if (context42 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    IInAppMessage deserializeInAppMessageString2 = companion41.getBrazeInstance(context42).deserializeInAppMessageString((String) call.a("inAppMessageString"));
                                    if (deserializeInAppMessageString2 != null) {
                                        deserializeInAppMessageString2.logClick();
                                        return;
                                    }
                                    return;
                                }
                            case 859984188:
                                if (!str.equals("getUserId")) {
                                    break;
                                } else {
                                    Companion companion42 = INSTANCE;
                                    Context context43 = this.context;
                                    if (context43 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion42.getBrazeInstance(context43), new i(0, result));
                                    Unit unit48 = Unit.INSTANCE;
                                    return;
                                }
                            case 943484325:
                                if (!str.equals("setAdTrackingEnabled")) {
                                    break;
                                } else {
                                    Boolean bool4 = (Boolean) call.a("adTrackingEnabled");
                                    if (bool4 != null) {
                                        boolean booleanValue4 = bool4.booleanValue();
                                        String str36 = (String) call.a(User.JsonKeys.ID);
                                        if (str36 != null) {
                                            Companion companion43 = INSTANCE;
                                            Context context44 = this.context;
                                            if (context44 == null) {
                                                Intrinsics.k("context");
                                                throw null;
                                            }
                                            companion43.getBrazeInstance(context44).setGoogleAdvertisingId(str36, booleanValue4);
                                            Unit unit49 = Unit.INSTANCE;
                                            return;
                                        }
                                    }
                                    return;
                                }
                            case 1032158840:
                                if (!str.equals("logInAppMessageImpression")) {
                                    break;
                                } else {
                                    Companion companion44 = INSTANCE;
                                    Context context45 = this.context;
                                    if (context45 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    IInAppMessage deserializeInAppMessageString3 = companion44.getBrazeInstance(context45).deserializeInAppMessageString((String) call.a("inAppMessageString"));
                                    if (deserializeInAppMessageString3 != null) {
                                        deserializeInAppMessageString3.logImpression();
                                        return;
                                    }
                                    return;
                                }
                            case 1075477796:
                                if (!str.equals("requestLocationInitialization")) {
                                    break;
                                } else {
                                    Companion companion45 = INSTANCE;
                                    Context context46 = this.context;
                                    if (context46 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    companion45.getBrazeInstance(context46).requestLocationInitialization();
                                    Unit unit50 = Unit.INSTANCE;
                                    return;
                                }
                            case 1206161350:
                                if (!str.equals("addToSubscriptionGroup")) {
                                    break;
                                } else {
                                    String str37 = (String) call.a("groupId");
                                    if (str37 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(19), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion46 = INSTANCE;
                                    Context context47 = this.context;
                                    if (context47 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion46.getBrazeInstance(context47), new g(str37, 1));
                                    Unit unit51 = Unit.INSTANCE;
                                    return;
                                }
                            case 1287516916:
                                if (!str.equals("setLocationCustomAttribute")) {
                                    break;
                                } else {
                                    final String str38 = (String) call.a("key");
                                    Double d14 = (Double) call.a("lat");
                                    final double doubleValue3 = d14 != null ? d14.doubleValue() : 0.0d;
                                    Double d15 = (Double) call.a(Constants.LONG);
                                    final double doubleValue4 = d15 != null ? d15.doubleValue() : 0.0d;
                                    if (str38 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(21), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion47 = INSTANCE;
                                    Context context48 = this.context;
                                    if (context48 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion47.getBrazeInstance(context48), new Function1() { // from class: C5.j
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            Unit onMethodCall$lambda$45;
                                            onMethodCall$lambda$45 = BrazePlugin.onMethodCall$lambda$45(str38, doubleValue3, doubleValue4, (BrazeUser) obj3);
                                            return onMethodCall$lambda$45;
                                        }
                                    });
                                    Unit unit52 = Unit.INSTANCE;
                                    return;
                                }
                            case 1299921207:
                                if (!str.equals("unsetCustomUserAttribute")) {
                                    break;
                                } else {
                                    String str39 = (String) call.a("key");
                                    if (str39 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(15), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion48 = INSTANCE;
                                    Context context49 = this.context;
                                    if (context49 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion48.getBrazeInstance(context49), new g(str39, 0));
                                    Unit unit53 = Unit.INSTANCE;
                                    return;
                                }
                            case 1391332442:
                                if (!str.equals("setEmail")) {
                                    break;
                                } else {
                                    String str40 = (String) call.a("email");
                                    Companion companion49 = INSTANCE;
                                    Context context50 = this.context;
                                    if (context50 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion49.getBrazeInstance(context50), new g(str40, 5));
                                    Unit unit54 = Unit.INSTANCE;
                                    return;
                                }
                            case 1415563057:
                                if (!str.equals("incrementCustomUserAttribute")) {
                                    break;
                                } else {
                                    String str41 = (String) call.a("key");
                                    Integer num5 = (Integer) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    int intValue5 = num5 != null ? num5.intValue() : 0;
                                    if (str41 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(13), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion50 = INSTANCE;
                                    Context context51 = this.context;
                                    if (context51 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion50.getBrazeInstance(context51), new C5.d(str41, intValue5, 1));
                                    Unit unit55 = Unit.INSTANCE;
                                    return;
                                }
                            case 1482968510:
                                if (!str.equals("setPushNotificationSubscriptionType")) {
                                    break;
                                } else {
                                    String str42 = (String) call.a("type");
                                    if (str42 != null) {
                                        str2 = str42;
                                    }
                                    final NotificationSubscriptionType subscriptionType2 = getSubscriptionType(str2);
                                    if (subscriptionType2 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(16), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion51 = INSTANCE;
                                    Context context52 = this.context;
                                    if (context52 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    Braze brazeInstance2 = companion51.getBrazeInstance(context52);
                                    final int i13 = 0;
                                    runOnUser(brazeInstance2, new Function1() { // from class: C5.h
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            Unit onMethodCall$lambda$37;
                                            Unit onMethodCall$lambda$39;
                                            switch (i13) {
                                                case 0:
                                                    onMethodCall$lambda$37 = BrazePlugin.onMethodCall$lambda$37(subscriptionType2, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$37;
                                                default:
                                                    onMethodCall$lambda$39 = BrazePlugin.onMethodCall$lambda$39(subscriptionType2, (BrazeUser) obj3);
                                                    return onMethodCall$lambda$39;
                                            }
                                        }
                                    });
                                    Unit unit56 = Unit.INSTANCE;
                                    return;
                                }
                            case 1496090584:
                                if (!str.equals("setDateOfBirth")) {
                                    break;
                                } else {
                                    Integer num6 = (Integer) call.a("year");
                                    final int intValue6 = num6 != null ? num6.intValue() : 0;
                                    Integer num7 = (Integer) call.a("month");
                                    final Month month = getMonth(num7 != null ? num7.intValue() : 0);
                                    Integer num8 = (Integer) call.a("day");
                                    final int intValue7 = num8 != null ? num8.intValue() : 0;
                                    Companion companion52 = INSTANCE;
                                    Context context53 = this.context;
                                    if (context53 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion52.getBrazeInstance(context53), new Function1() { // from class: C5.k
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            Unit onMethodCall$lambda$48;
                                            onMethodCall$lambda$48 = BrazePlugin.onMethodCall$lambda$48(intValue6, month, intValue7, (BrazeUser) obj3);
                                            return onMethodCall$lambda$48;
                                        }
                                    });
                                    Unit unit57 = Unit.INSTANCE;
                                    return;
                                }
                            case 1502615916:
                                if (!str.equals("setHomeCity")) {
                                    break;
                                } else {
                                    String str43 = (String) call.a("homeCity");
                                    Companion companion53 = INSTANCE;
                                    Context context54 = this.context;
                                    if (context54 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion53.getBrazeInstance(context54), new g(str43, 8));
                                    Unit unit58 = Unit.INSTANCE;
                                    return;
                                }
                            case 1541265698:
                                if (!str.equals("hideCurrentInAppMessage")) {
                                    break;
                                } else {
                                    BrazeInAppMessageManager.INSTANCE.getInstance().hideCurrentlyDisplayingInAppMessage(true);
                                    Unit unit59 = Unit.INSTANCE;
                                    return;
                                }
                            case 1562169122:
                                if (!str.equals("logContentCardClicked")) {
                                    break;
                                } else {
                                    String str44 = (String) call.a("contentCardString");
                                    if (str44 != null) {
                                        Companion companion54 = INSTANCE;
                                        Context context55 = this.context;
                                        if (context55 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        Card deserializeContentCard3 = companion54.getBrazeInstance(context55).deserializeContentCard(str44);
                                        if (deserializeContentCard3 != null) {
                                            deserializeContentCard3.logClick();
                                        }
                                    }
                                    Unit unit60 = Unit.INSTANCE;
                                    return;
                                }
                            case 1655804958:
                                if (!str.equals("getFeatureFlagByID")) {
                                    break;
                                } else {
                                    String str45 = (String) call.a(User.JsonKeys.ID);
                                    if (str45 == null) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(25), 6, (Object) null);
                                        return;
                                    }
                                    Companion companion55 = INSTANCE;
                                    Context context56 = this.context;
                                    if (context56 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    FeatureFlag featureFlag = companion55.getBrazeInstance(context56).getFeatureFlag(str45);
                                    if (featureFlag == null) {
                                        result.success(null);
                                    } else {
                                        result.success(featureFlag.getKey().toString());
                                    }
                                    Unit unit61 = Unit.INSTANCE;
                                    return;
                                }
                            case 1672223513:
                                if (!str.equals("setFirstName")) {
                                    break;
                                } else {
                                    String str46 = (String) call.a("firstName");
                                    Companion companion56 = INSTANCE;
                                    Context context57 = this.context;
                                    if (context57 == null) {
                                        Intrinsics.k("context");
                                        throw null;
                                    }
                                    runOnUser(companion56.getBrazeInstance(context57), new g(str46, 3));
                                    Unit unit62 = Unit.INSTANCE;
                                    return;
                                }
                            case 1681133837:
                                if (!str.equals("setStringCustomUserAttribute")) {
                                    break;
                                } else {
                                    final String str47 = (String) call.a("key");
                                    final String str48 = (String) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    if (str47 != null && str48 != null) {
                                        Companion companion57 = INSTANCE;
                                        Context context58 = this.context;
                                        if (context58 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        Braze brazeInstance3 = companion57.getBrazeInstance(context58);
                                        final int i14 = 3;
                                        runOnUser(brazeInstance3, new Function1() { // from class: C5.m
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Unit onMethodCall$lambda$9;
                                                Unit onMethodCall$lambda$11;
                                                Unit onMethodCall$lambda$13;
                                                Unit onMethodCall$lambda$23;
                                                switch (i14) {
                                                    case 0:
                                                        onMethodCall$lambda$9 = BrazePlugin.onMethodCall$lambda$9(str47, str48, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$9;
                                                    case 1:
                                                        onMethodCall$lambda$11 = BrazePlugin.onMethodCall$lambda$11(str47, str48, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$11;
                                                    case 2:
                                                        onMethodCall$lambda$13 = BrazePlugin.onMethodCall$lambda$13(str47, str48, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$13;
                                                    default:
                                                        onMethodCall$lambda$23 = BrazePlugin.onMethodCall$lambda$23(str47, str48, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$23;
                                                }
                                            }
                                        });
                                        Unit unit63 = Unit.INSTANCE;
                                        return;
                                    }
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C5.o(2), 6, (Object) null);
                                    return;
                                }
                            case 2022160988:
                                if (!str.equals("removeFromCustomAttributeArray")) {
                                    break;
                                } else {
                                    final String str49 = (String) call.a("key");
                                    final String str50 = (String) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    if (str49 != null && str50 != null) {
                                        Companion companion58 = INSTANCE;
                                        Context context59 = this.context;
                                        if (context59 == null) {
                                            Intrinsics.k("context");
                                            throw null;
                                        }
                                        Braze brazeInstance4 = companion58.getBrazeInstance(context59);
                                        final int i15 = 2;
                                        runOnUser(brazeInstance4, new Function1() { // from class: C5.m
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Unit onMethodCall$lambda$9;
                                                Unit onMethodCall$lambda$11;
                                                Unit onMethodCall$lambda$13;
                                                Unit onMethodCall$lambda$23;
                                                switch (i15) {
                                                    case 0:
                                                        onMethodCall$lambda$9 = BrazePlugin.onMethodCall$lambda$9(str49, str50, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$9;
                                                    case 1:
                                                        onMethodCall$lambda$11 = BrazePlugin.onMethodCall$lambda$11(str49, str50, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$11;
                                                    case 2:
                                                        onMethodCall$lambda$13 = BrazePlugin.onMethodCall$lambda$13(str49, str50, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$13;
                                                    default:
                                                        onMethodCall$lambda$23 = BrazePlugin.onMethodCall$lambda$23(str49, str50, (BrazeUser) obj3);
                                                        return onMethodCall$lambda$23;
                                                }
                                            }
                                        });
                                        Unit unit64 = Unit.INSTANCE;
                                        return;
                                    }
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(29), 6, (Object) null);
                                    return;
                                }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        result.error("Exception encountered", str, e);
                        return;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            result.notImplemented();
            Unit unit322222 = Unit.INSTANCE;
        } catch (Exception e12) {
            e = e12;
        }
    }

    @Override // Ph.a
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        onAttachedToActivity(binding);
    }
}
