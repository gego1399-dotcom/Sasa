package io.sentry.flutter;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import bh.l;
import com.checkout.components.wallet.BuildConfig;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import i4.q;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IScope;
import io.sentry.Integration;
import io.sentry.JsonObjectReader;
import io.sentry.ObjectReader;
import io.sentry.ScopesAdapter;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.core.InternalSentrySdk;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.core.performance.g;
import io.sentry.android.core.performance.h;
import io.sentry.android.replay.Recorder;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.l1;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.User;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lio/sentry/flutter/SentryFlutterPlugin;", "LOh/b;", "Lio/flutter/plugin/common/d;", "LPh/a;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "binding", "onDetachedFromEngine", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "onDetachedFromActivity", "onReattachedToActivityForConfigChanges", "onDetachedFromActivityForConfigChanges", "closeNativeSdk", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/plugin/common/MethodChannel;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Companion", "sentry_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SentryFlutterPlugin implements Oh.b, d, Ph.a {
    private static final long NATIVE_CRASH_WAIT_TIME = 500;
    private static WeakReference<Activity> activity;
    private static Context applicationContext;
    private static Long pluginRegistrationTime;
    private static ReplayIntegration replay;
    private MethodChannel channel;
    private Context context;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<Breadcrumb.Deserializer> breadcrumbDeserializer$delegate = LazyKt.lazy(new com.deliveryhero.perseus.di.a(21));
    private static final Lazy<User.Deserializer> userDeserializer$delegate = LazyKt.lazy(new com.deliveryhero.perseus.di.a(22));

    @Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001a\u001a\u00020\u001bJ\n\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0007J\u0012\u0010#\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010(\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010)\u001a\u0004\u0018\u00010*H\u0007J\b\u0010+\u001a\u00020\u001bH\u0007J\u000f\u0010,\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0002\u0010.J\n\u0010/\u001a\u0004\u0018\u00010\"H\u0007J&\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u0002022\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u000104H\u0002J\n\u00105\u001a\u0004\u0018\u00010\u0007H\u0007J\n\u00106\u001a\u0004\u0018\u00010\"H\u0007J\u0018\u00107\u001a\u0004\u0018\u00010\"2\f\u00108\u001a\b\u0012\u0004\u0012\u00020&09H\u0007J*\u0010:\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u00010<\u0018\u00010;*\n\u0012\u0004\u0012\u00020=\u0018\u00010;H\u0002J\u001a\u0010:\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u00010<*\u00020=H\u0002J\"\u0010>\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020@2\u0006\u0010%\u001a\u00020&2\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010B\u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010C\u001a\u00020D2\u0006\u0010!\u001a\u00020\"H\u0002J\f\u0010E\u001a\u00020F*\u00020FH\u0002R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018¨\u0006G"}, d2 = {"Lio/sentry/flutter/SentryFlutterPlugin$Companion;", "", "<init>", "()V", "replay", "Lio/sentry/android/replay/ReplayIntegration;", "applicationContext", "Landroid/content/Context;", "activity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "pluginRegistrationTime", "", "Ljava/lang/Long;", "NATIVE_CRASH_WAIT_TIME", "breadcrumbDeserializer", "Lio/sentry/Breadcrumb$Deserializer;", "getBreadcrumbDeserializer", "()Lio/sentry/Breadcrumb$Deserializer;", "breadcrumbDeserializer$delegate", "Lkotlin/Lazy;", "userDeserializer", "Lio/sentry/protocol/User$Deserializer;", "getUserDeserializer", "()Lio/sentry/protocol/User$Deserializer;", "userDeserializer$delegate", "tearDownReplayIntegration", "", "privateSentryGetReplayIntegration", "setupBeforeSend", "options", "Lio/sentry/android/core/SentryAndroidOptions;", "addBreadcrumbFromJsonBytes", "bytes", "", "setUserFromJsonBytes", "setContextFromJsonBytes", "key", "", "removeContext", "setupReplay", "replayCallbacks", "Lio/sentry/flutter/ReplayRecorderCallbacks;", "crash", "getDisplayRefreshRate", "", "()Ljava/lang/Integer;", "fetchNativeAppStartAsBytes", "addTimeSpanToMap", "span", "Lio/sentry/android/core/performance/TimeSpan;", Param.MAP, "", "getApplicationContext", "loadContextsAsBytes", "loadDebugImagesAsBytes", "addresses", "", "serialize", "", "", "Lio/sentry/protocol/DebugImage;", "setContextValue", "scope", "Lio/sentry/IScope;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "parseJsonBytes", "jsonObjectReader", "Lio/sentry/JsonObjectReader;", "adjustReplaySizeToBlockSize", "", "sentry_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void addTimeSpanToMap(TimeSpan span, Map<String, Object> map) {
            String str;
            if (span.c() == null || (str = span.f48584a) == null) {
                return;
            }
            map.put(str, y.q(new Pair("startTimestampMsSinceEpoch", Long.valueOf(span.f48585b)), new Pair("stopTimestampMsSinceEpoch", Long.valueOf(span.b()))));
        }

        private final double adjustReplaySizeToBlockSize(double d7) {
            double d8 = 16;
            double d10 = d7 % d8;
            return d10 <= 8.0d ? d7 - d10 : (d8 - d10) + d7;
        }

        private final Breadcrumb.Deserializer getBreadcrumbDeserializer() {
            return (Breadcrumb.Deserializer) SentryFlutterPlugin.breadcrumbDeserializer$delegate.getValue();
        }

        private final User.Deserializer getUserDeserializer() {
            return (User.Deserializer) SentryFlutterPlugin.userDeserializer$delegate.getValue();
        }

        private final JsonObjectReader jsonObjectReader(byte[] bytes) {
            return new JsonObjectReader(new InputStreamReader(new ByteArrayInputStream(bytes), kotlin.text.a.f50919a));
        }

        private final Object parseJsonBytes(byte[] bytes) {
            JsonObjectReader jsonObjectReader = jsonObjectReader(bytes);
            try {
                Object W12 = jsonObjectReader.W1();
                P4.y.A(jsonObjectReader, null);
                return W12;
            } finally {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void removeContext$lambda$4(String str, IScope scope) {
            Intrinsics.d(scope, "scope");
            scope.removeContexts(str);
        }

        private final List<Map<String, Object>> serialize(List<DebugImage> list) {
            int collectionSizeOrDefault;
            if (list == null) {
                return null;
            }
            List<DebugImage> list2 = list;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(SentryFlutterPlugin.INSTANCE.serialize((DebugImage) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setContextFromJsonBytes$lambda$3(String str, Object obj, IScope scope) {
            Intrinsics.d(scope, "scope");
            SentryFlutterPlugin.INSTANCE.setContextValue(scope, str, obj);
        }

        private final void setContextValue(IScope scope, String key, Object value) {
            if (value == null) {
                scope.setContexts(key, (Object) null);
                return;
            }
            if (value instanceof Boolean) {
                scope.setContexts(key, (Boolean) value);
                return;
            }
            if (value instanceof String) {
                scope.setContexts(key, (String) value);
                return;
            }
            if (value instanceof Number) {
                scope.setContexts(key, (Number) value);
                return;
            }
            if (value instanceof Collection) {
                scope.setContexts(key, (Collection) value);
                return;
            }
            if (value instanceof Object[]) {
                scope.setContexts(key, (Object[]) value);
            } else if (value instanceof Character) {
                scope.setContexts(key, (Character) value);
            } else {
                scope.setContexts(key, value);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SentryEvent setupBeforeSend$lambda$0(SentryEvent event, Hint hint) {
            Intrinsics.d(event, "event");
            Intrinsics.d(hint, "<unused var>");
            SdkVersion sdk = event.getSdk();
            String name = sdk != null ? sdk.getName() : null;
            if (name != null) {
                int hashCode = name.hashCode();
                if (hashCode != -1079289216) {
                    if (hashCode != 214992565) {
                        if (hashCode == 1378491996 && name.equals("sentry.dart.flutter")) {
                            event.setTag("event.origin", "flutter");
                            event.setTag("event.environment", "dart");
                            return event;
                        }
                    } else if (name.equals("sentry.native.android.flutter")) {
                        event.setTag("event.origin", BuildConfig.PLATFORM_TYPE);
                        event.setTag("event.environment", "native");
                        return event;
                    }
                } else if (name.equals("sentry.java.android.flutter")) {
                    event.setTag("event.origin", BuildConfig.PLATFORM_TYPE);
                    event.setTag("event.environment", SentryBaseEvent.DEFAULT_PLATFORM);
                }
            }
            return event;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setupReplay$lambda$5(Integration integration) {
            return integration instanceof ReplayIntegration;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Recorder setupReplay$lambda$6(SafeReplayRecorderCallbacks safeReplayRecorderCallbacks) {
            ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
            Intrinsics.checkNotNull(replayIntegration);
            return new c(safeReplayRecorderCallbacks, replayIntegration);
        }

        public final void addBreadcrumbFromJsonBytes(byte[] bytes) {
            Intrinsics.d(bytes, "bytes");
            try {
                SentryOptions options = ScopesAdapter.getInstance().getOptions();
                Intrinsics.c(options, "getOptions(...)");
                JsonObjectReader jsonObjectReader = jsonObjectReader(bytes);
                try {
                    Breadcrumb deserialize = SentryFlutterPlugin.INSTANCE.getBreadcrumbDeserializer().deserialize((ObjectReader) jsonObjectReader, options.getLogger());
                    P4.y.A(jsonObjectReader, null);
                    Intrinsics.c(deserialize, "use(...)");
                    Sentry.addBreadcrumb(deserialize);
                } finally {
                }
            } catch (Exception e10) {
                Log.e("Sentry", "Failed to add breadcrumb from JSON bytes", e10);
            }
        }

        public final void crash() {
            RuntimeException runtimeException = new RuntimeException("FlutterSentry Native Integration: Sample RuntimeException");
            Thread thread = Looper.getMainLooper().getThread();
            Intrinsics.c(thread, "getThread(...)");
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = thread.getUncaughtExceptionHandler();
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, runtimeException);
            }
            thread.join(SentryFlutterPlugin.NATIVE_CRASH_WAIT_TIME);
        }

        public final byte[] fetchNativeAppStartAsBytes() {
            h c2 = h.c();
            Intrinsics.c(c2, "getInstance(...)");
            TimeSpan timeSpan = c2.f48605d;
            if (!Boolean.TRUE.equals(c2.f48603b) || timeSpan.a() > 60000) {
                Log.w("Sentry", "Invalid app start data: app not launched in foreground or app start took too long (>60s)");
                return null;
            }
            l1 c4 = timeSpan.c();
            boolean z5 = c2.f48602a == g.COLD;
            if (c4 == null) {
                Log.w("Sentry", "App start won't be sent due to missing appStartTime");
                return null;
            }
            LinkedHashMap s6 = y.s(new Pair("pluginRegistrationTime", SentryFlutterPlugin.pluginRegistrationTime), new Pair("appStartTime", Double.valueOf(c4.d() / 1000000.0d)), new Pair("isColdStart", Boolean.valueOf(z5)));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TimeSpan timeSpan2 = new TimeSpan();
            timeSpan2.f48584a = "Process Initialization";
            timeSpan2.f48585b = timeSpan.f48585b;
            timeSpan2.g(timeSpan.f48586c);
            timeSpan2.f48587d = h.f48600y;
            addTimeSpanToMap(timeSpan2, linkedHashMap);
            TimeSpan timeSpan3 = c2.f48607f;
            Intrinsics.c(timeSpan3, "getApplicationOnCreateTimeSpan(...)");
            addTimeSpanToMap(timeSpan3, linkedHashMap);
            ArrayList arrayList = new ArrayList(c2.f48608g.values());
            Collections.sort(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TimeSpan timeSpan4 = (TimeSpan) it.next();
                Companion companion = SentryFlutterPlugin.INSTANCE;
                Intrinsics.checkNotNull(timeSpan4);
                companion.addTimeSpanToMap(timeSpan4, linkedHashMap);
            }
            ArrayList arrayList2 = new ArrayList(c2.f48609h);
            Collections.sort(arrayList2);
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                io.sentry.android.core.performance.c cVar = (io.sentry.android.core.performance.c) it2.next();
                Companion companion2 = SentryFlutterPlugin.INSTANCE;
                TimeSpan a2 = cVar.a();
                Intrinsics.c(a2, "getOnCreate(...)");
                companion2.addTimeSpanToMap(a2, linkedHashMap);
                TimeSpan b7 = cVar.b();
                Intrinsics.c(b7, "getOnStart(...)");
                companion2.addTimeSpanToMap(b7, linkedHashMap);
            }
            s6.put("nativeSpanTimes", linkedHashMap);
            String jSONObject = new JSONObject(s6).toString();
            Intrinsics.c(jSONObject, "toString(...)");
            byte[] bytes = jSONObject.getBytes(kotlin.text.a.f50919a);
            Intrinsics.c(bytes, "getBytes(...)");
            return bytes;
        }

        public final Context getApplicationContext() {
            return SentryFlutterPlugin.applicationContext;
        }

        public final Integer getDisplayRefreshRate() {
            Activity activity;
            Window window;
            WindowManager windowManager;
            Activity activity2;
            if (Build.VERSION.SDK_INT >= 30) {
                WeakReference weakReference = SentryFlutterPlugin.activity;
                Display display = (weakReference == null || (activity2 = (Activity) weakReference.get()) == null) ? null : activity2.getDisplay();
                if (display != null) {
                    return Integer.valueOf((int) display.getRefreshRate());
                }
            } else {
                WeakReference weakReference2 = SentryFlutterPlugin.activity;
                Display defaultDisplay = (weakReference2 == null || (activity = (Activity) weakReference2.get()) == null || (window = activity.getWindow()) == null || (windowManager = window.getWindowManager()) == null) ? null : windowManager.getDefaultDisplay();
                if (defaultDisplay != null) {
                    return Integer.valueOf((int) defaultDisplay.getRefreshRate());
                }
            }
            return null;
        }

        public final byte[] loadContextsAsBytes() {
            SentryOptions options = ScopesAdapter.getInstance().getOptions();
            Intrinsics.c(options, "getOptions(...)");
            Context applicationContext = getApplicationContext();
            if ((options instanceof SentryAndroidOptions) && applicationContext != null) {
                Map<String, Object> serializeScope = InternalSentrySdk.serializeScope(applicationContext, (SentryAndroidOptions) options, InternalSentrySdk.getCurrentScope());
                Intrinsics.c(serializeScope, "serializeScope(...)");
                try {
                    String jSONObject = new JSONObject(serializeScope).toString();
                    Intrinsics.c(jSONObject, "toString(...)");
                    byte[] bytes = jSONObject.getBytes(kotlin.text.a.f50919a);
                    Intrinsics.c(bytes, "getBytes(...)");
                    return bytes;
                } catch (Exception e10) {
                    Log.e("Sentry", "Failed to serialize scope", e10);
                }
            }
            return null;
        }

        public final byte[] loadDebugImagesAsBytes(Set<String> addresses) {
            List<DebugImage> list;
            List<Map<String, Object>> serialize;
            Intrinsics.d(addresses, "addresses");
            SentryOptions options = ScopesAdapter.getInstance().getOptions();
            Intrinsics.b(options, "null cannot be cast to non-null type io.sentry.android.core.SentryAndroidOptions");
            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) options;
            if (addresses.isEmpty()) {
                List c2 = sentryAndroidOptions.getDebugImagesLoader().c();
                serialize = serialize(c2 != null ? CollectionsKt.G0(c2) : null);
            } else {
                Collection b7 = sentryAndroidOptions.getDebugImagesLoader().b(addresses);
                if (b7 != null) {
                    if (b7.isEmpty()) {
                        b7 = sentryAndroidOptions.getDebugImagesLoader().c();
                    }
                    if (b7 != null) {
                        list = CollectionsKt.G0(b7);
                        serialize = serialize(list);
                    }
                }
                list = null;
                serialize = serialize(list);
            }
            try {
                String jSONArray = new JSONArray((Collection) serialize).toString();
                Intrinsics.c(jSONArray, "toString(...)");
                byte[] bytes = jSONArray.getBytes(kotlin.text.a.f50919a);
                Intrinsics.c(bytes, "getBytes(...)");
                return bytes;
            } catch (Exception e10) {
                Log.e("Sentry", "Failed to serialize debug images", e10);
                return null;
            }
        }

        public final ReplayIntegration privateSentryGetReplayIntegration() {
            return SentryFlutterPlugin.replay;
        }

        public final void removeContext(String key) {
            Intrinsics.d(key, "key");
            Sentry.configureScope(new l(key, 19));
        }

        public final void setContextFromJsonBytes(String key, byte[] bytes) {
            Intrinsics.d(key, "key");
            Intrinsics.d(bytes, "bytes");
            try {
                Sentry.configureScope(new Ca.c(10, key, parseJsonBytes(bytes)));
            } catch (Exception e10) {
                Log.e("Sentry", "Failed to set context from JSON bytes", e10);
            }
        }

        public final void setUserFromJsonBytes(byte[] bytes) {
            try {
                if (bytes == null) {
                    Sentry.setUser(null);
                    return;
                }
                SentryOptions options = ScopesAdapter.getInstance().getOptions();
                Intrinsics.c(options, "getOptions(...)");
                JsonObjectReader jsonObjectReader = jsonObjectReader(bytes);
                try {
                    User deserialize = SentryFlutterPlugin.INSTANCE.getUserDeserializer().deserialize((ObjectReader) jsonObjectReader, options.getLogger());
                    P4.y.A(jsonObjectReader, null);
                    Intrinsics.c(deserialize, "use(...)");
                    Sentry.setUser(deserialize);
                } finally {
                }
            } catch (Exception e10) {
                Log.e("Sentry", "Failed to set user from JSON bytes", e10);
            }
        }

        public final void setupBeforeSend(SentryAndroidOptions options) {
            Intrinsics.d(options, "options");
            options.setBeforeSend(new io.sentry.android.core.performance.d(2));
        }

        public final void setupReplay(SentryAndroidOptions options, ReplayRecorderCallbacks replayCallbacks) {
            Intrinsics.d(options, "options");
            tearDownReplayIntegration();
            List<Integration> integrations = options.getIntegrations();
            Intrinsics.c(integrations, "getIntegrations(...)");
            CollectionsKt.k0(integrations, new com.deliveryhero.adtechsdk.di.b(24));
            SentryReplayOptions sessionReplay = options.getSessionReplay();
            Intrinsics.c(sessionReplay, "getSessionReplay(...)");
            if ((!sessionReplay.isSessionReplayEnabled() && !sessionReplay.isSessionReplayForErrorsEnabled()) || replayCallbacks == null) {
                options.setReplayController(null);
                return;
            }
            Context context = SentryFlutterPlugin.applicationContext;
            if (context == null) {
                Log.w("Sentry", "setupReplay called before applicationContext initialized");
                return;
            }
            SafeReplayRecorderCallbacks safeReplayRecorderCallbacks = new SafeReplayRecorderCallbacks(replayCallbacks);
            Context applicationContext = context.getApplicationContext();
            Intrinsics.c(applicationContext, "getApplicationContext(...)");
            SentryFlutterPlugin.replay = new ReplayIntegration(applicationContext, io.sentry.transport.d.f49560a, new q(1, safeReplayRecorderCallbacks), null);
            ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
            Intrinsics.checkNotNull(replayIntegration);
            replayIntegration.setBreadcrumbConverter(new a());
            ReplayIntegration replayIntegration2 = SentryFlutterPlugin.replay;
            Intrinsics.checkNotNull(replayIntegration2);
            options.addIntegration(replayIntegration2);
            options.setReplayController(SentryFlutterPlugin.replay);
        }

        public final void tearDownReplayIntegration() {
            AtomicInteger atomicInteger = SafeReplayRecorderCallbacks.f49104c;
            SafeReplayRecorderCallbacks.f49104c.incrementAndGet();
            try {
                ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
                if (replayIntegration != null) {
                    replayIntegration.close();
                }
            } catch (Exception e10) {
                Log.w("Sentry", "Failed to close existing ReplayIntegration", e10);
            } finally {
                SentryFlutterPlugin.replay = null;
            }
        }

        private Companion() {
        }

        private final Map<String, Object> serialize(DebugImage debugImage) {
            return y.q(new Pair("image_addr", debugImage.getImageAddr()), new Pair("image_size", debugImage.getImageSize()), new Pair("code_file", debugImage.getCodeFile()), new Pair("type", debugImage.getType()), new Pair("debug_id", debugImage.getDebugId()), new Pair("code_id", debugImage.getCodeId()), new Pair("debug_file", debugImage.getDebugFile()));
        }
    }

    public static final void addBreadcrumbFromJsonBytes(byte[] bArr) {
        INSTANCE.addBreadcrumbFromJsonBytes(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Breadcrumb.Deserializer breadcrumbDeserializer_delegate$lambda$0() {
        return new Breadcrumb.Deserializer();
    }

    private final void closeNativeSdk(MethodChannel.Result result) {
        ScopesAdapter.getInstance().close();
        result.success("");
    }

    public static final void crash() {
        INSTANCE.crash();
    }

    public static final byte[] fetchNativeAppStartAsBytes() {
        return INSTANCE.fetchNativeAppStartAsBytes();
    }

    public static final Context getApplicationContext() {
        return INSTANCE.getApplicationContext();
    }

    public static final Integer getDisplayRefreshRate() {
        return INSTANCE.getDisplayRefreshRate();
    }

    public static final byte[] loadContextsAsBytes() {
        return INSTANCE.loadContextsAsBytes();
    }

    public static final byte[] loadDebugImagesAsBytes(Set<String> set) {
        return INSTANCE.loadDebugImagesAsBytes(set);
    }

    public static final ReplayIntegration privateSentryGetReplayIntegration() {
        return INSTANCE.privateSentryGetReplayIntegration();
    }

    public static final void removeContext(String str) {
        INSTANCE.removeContext(str);
    }

    public static final void setContextFromJsonBytes(String str, byte[] bArr) {
        INSTANCE.setContextFromJsonBytes(str, bArr);
    }

    public static final void setUserFromJsonBytes(byte[] bArr) {
        INSTANCE.setUserFromJsonBytes(bArr);
    }

    public static final void setupBeforeSend(SentryAndroidOptions sentryAndroidOptions) {
        INSTANCE.setupBeforeSend(sentryAndroidOptions);
    }

    public static final void setupReplay(SentryAndroidOptions sentryAndroidOptions, ReplayRecorderCallbacks replayRecorderCallbacks) {
        INSTANCE.setupReplay(sentryAndroidOptions, replayRecorderCallbacks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final User.Deserializer userDeserializer_delegate$lambda$1() {
        return new User.Deserializer();
    }

    @Override // Ph.a
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        activity = new WeakReference<>(binding.getActivity());
    }

    @Override // Oh.b
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        pluginRegistrationTime = Long.valueOf(System.currentTimeMillis());
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.context = context;
        applicationContext = context;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "sentry_flutter");
        this.channel = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public void onDetachedFromActivity() {
        activity = null;
    }

    @Override // Ph.a
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // Oh.b
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        if (this.channel == null) {
            return;
        }
        INSTANCE.tearDownReplayIntegration();
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.k("channel");
            throw null;
        }
        methodChannel.b(null);
        applicationContext = null;
    }

    @Override // io.flutter.plugin.common.d
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        Intrinsics.d(result, "result");
        if (Intrinsics.areEqual(call.f47337a, "closeNativeSdk")) {
            closeNativeSdk(result);
        } else {
            result.notImplemented();
        }
    }

    @Override // Ph.a
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
    }
}
