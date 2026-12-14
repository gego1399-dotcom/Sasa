package com.deliveryhero.perseus;

import Aj.l;
import B5.Y;
import C5.g;
import D.U;
import Gl.v;
import K.p;
import Kj.n;
import P.C0655c;
import android.app.Application;
import android.content.Context;
import c6.C1594g;
import com.deliveryhero.perseus.common.Coroutines;
import com.deliveryhero.perseus.core.session.OnSessionChangedListener;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.DataModule;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import com.deliveryhero.perseus.hits.EventBatcher;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.logging.StandardLogger;
import com.deliveryhero.perseus.optin.codegen.PerseusEventFactory;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import dl.C3029F;
import dl.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@kotlin.c
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\bJ\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0006H\u0081@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ9\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00060\u001cj\u0002`\u001eH\u0001¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\"H\u0007¢\u0006\u0004\b'\u0010%J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\"H\u0007¢\u0006\u0004\b)\u0010%J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\"H\u0007¢\u0006\u0004\b+\u0010%J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\"H\u0007¢\u0006\u0004\b-\u0010%J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\"H\u0007¢\u0006\u0004\b/\u0010%J\u0017\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u000104H\u0007¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\"H\u0007¢\u0006\u0004\b:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\"H\u0007¢\u0006\u0004\b?\u0010;J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b@\u0010\bJ\u001d\u0010@\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0007¢\u0006\u0004\b@\u0010\u0011J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b@\u0010\u000bJ\u000f\u0010A\u001a\u00020\u0006H\u0007¢\u0006\u0004\bA\u0010\u0003J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020<H\u0007¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020EH\u0007¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u000200H\u0007¢\u0006\u0004\bJ\u00103J\u0017\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020<H\u0007¢\u0006\u0004\bL\u0010DJ\u000f\u0010M\u001a\u00020<H\u0007¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00062\u0006\u0010P\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ1\u0010U\u001a\u00020\u00062 \u0010T\u001a\u001c\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00060SH\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010X\u001a\u00020WH\u0007¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00062\u0006\u0010X\u001a\u00020WH\u0007¢\u0006\u0004\b[\u0010ZJ\u001b\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\\H\u0007¢\u0006\u0004\b]\u0010^J\u001f\u0010a\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\"2\u0006\u0010`\u001a\u00020\"H\u0007¢\u0006\u0004\ba\u0010bJ#\u0010d\u001a\u00020\u00062\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\\H\u0007¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\"H\u0007¢\u0006\u0004\bf\u0010%J\u0017\u0010h\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\"H\u0007¢\u0006\u0004\bh\u0010%J\u001d\u0010k\u001a\u00020\u00062\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00060iH\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bm\u0010\bR\u0014\u0010n\u001a\u00020\"8\u0006X\u0086T¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020\"8\u0006X\u0086T¢\u0006\u0006\n\u0004\bp\u0010oR\u0014\u0010q\u001a\u00020\"8\u0006X\u0086T¢\u0006\u0006\n\u0004\bq\u0010oR\u0014\u0010r\u001a\u00020\"8\u0006X\u0086T¢\u0006\u0006\n\u0004\br\u0010oR\u0014\u0010s\u001a\u00020\"8\u0006X\u0086T¢\u0006\u0006\n\u0004\bs\u0010oR\u0014\u0010t\u001a\u00020\"8\u0000X\u0080T¢\u0006\u0006\n\u0004\bt\u0010oR\u0014\u0010u\u001a\u00020\"8\u0000X\u0080T¢\u0006\u0006\n\u0004\bu\u0010oR\u0014\u0010v\u001a\u00020<8\u0002X\u0082T¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010x\u001a\u00020E8\u0000X\u0080T¢\u0006\u0006\n\u0004\bx\u0010yR\u001b\u0010\u007f\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R&\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020O0\u0080\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001Ra\u0010\u0085\u0001\u001a\u001e\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u0006\u0018\u00010S2\"\u0010`\u001a\u001e\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u0006\u0018\u00010S8\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020W0\u0089\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/deliveryhero/perseus/PerseusApp;", "Lcom/deliveryhero/perseus/PerseusTracker;", "<init>", "()V", "Lcom/deliveryhero/perseus/PerseusEvent;", "event", "", "track", "(Lcom/deliveryhero/perseus/PerseusEvent;)V", "Lcom/deliveryhero/perseus/optin/codegen/PerseusEventFactory;", "eventFactory", "(Lcom/deliveryhero/perseus/optin/codegen/PerseusEventFactory;)V", "storeEventForPublishing$perseus_release", "storeEventForPublishing", "", "events", "storeEventsForPublishing$perseus_release", "(Ljava/util/List;)V", "storeEventsForPublishing", "flushTrackedEvents$perseus_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flushTrackedEvents", "Landroid/content/Context;", "context", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "config", "init", "(Landroid/content/Context;Lcom/deliveryhero/perseus/PerseusParamsConfig;)V", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "telemetryCompletionHandler", "init$perseus_release", "(Landroid/content/Context;Lcom/deliveryhero/perseus/PerseusParamsConfig;Lkotlin/jvm/functions/Function1;)V", "", "userId", "setUserId", "(Ljava/lang/String;)V", "clientId", "setClientId", "countryCode", "setCountryCode", "adjustId", "setAdjustId", "advertisingId", "setAdvertisingId", "globalEntityId", "setGlobalEntityId", "", "debounceSessionLocalStorage", "setDebounceSessionLocalStorage", "(Z)V", "Lcom/deliveryhero/perseus/Consent;", "consent", "setConsent", "(Lcom/deliveryhero/perseus/Consent;)V", "updateConfig", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;)V", "getSessionId", "()Ljava/lang/String;", "", "getSessionCreationTimeStamp", "()Ljava/lang/Long;", "getClientId", "execute", "updateSessionLastUsedDate", "batchDispatchHitsDelay", "setBatchDispatchHitsDelay", "(J)V", "", "batchSize", "setBatchSize", "(I)V", "debuggable", "setDebuggable", "retentionTime", "setRetentionTime", "getRetentionTime", "()J", "LGl/v;", "interceptor", "addInterceptor", "(LGl/v;)V", "Lkotlin/Function3;", "logPrintCallback", "setLogPrintCallback", "(LKj/n;)V", "Lcom/deliveryhero/perseus/core/session/OnSessionChangedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnSessionChangedListener", "(Lcom/deliveryhero/perseus/core/session/OnSessionChangedListener;)V", "removeOnSessionChangedListener", "", "getDefaultEventVariables", "()Ljava/util/Map;", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "setDefaultEventVariable", "(Ljava/lang/String;Ljava/lang/String;)V", Param.MAP, "addDefaultEventVariables", "(Ljava/util/Map;)V", "removeDefaultEventVariable", "firebaseInstanceId", "setFirebaseInstanceId", "Lkotlin/Function0;", "procedure", "whenInitialized", "(Lkotlin/jvm/functions/Function0;)V", "batchEventForPublishing", "EVENT_ACTION", "Ljava/lang/String;", "PERSEUS_HIT_MATCH_ID", "PERSEUS_SESSION_ID", "PERSEUS_CLIENT_ID", "PERSEUS_DATA_SOURCE", "DEPRECATED_MESSAGE", "UNINITIALIZED_ERROR_MESSAGE", "EVENT_BATCH_WINDOW_MS", "J", "EVENT_BATCH_FLUSH_THRESHOLD", "I", "Lcom/deliveryhero/perseus/hits/EventBatcher;", "eventBatcher$delegate", "Lkotlin/Lazy;", "getEventBatcher", "()Lcom/deliveryhero/perseus/hits/EventBatcher;", "eventBatcher", "", "interceptors", "Ljava/util/Set;", "getInterceptors$perseus_release", "()Ljava/util/Set;", "logPrintListener", "LKj/n;", "getLogPrintListener$perseus_release", "()LKj/n;", "", "sessionChangedListeners", "Ljava/util/List;", "getSessionChangedListeners$perseus_release", "()Ljava/util/List;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusApp implements PerseusTracker {
    public static final String DEPRECATED_MESSAGE = "Deprecated to conform with SDK guideline";
    public static final String EVENT_ACTION = "eventAction";
    public static final int EVENT_BATCH_FLUSH_THRESHOLD = 100;
    private static final long EVENT_BATCH_WINDOW_MS = 100;
    public static final String PERSEUS_CLIENT_ID = "perseusClientId";
    public static final String PERSEUS_DATA_SOURCE = "perseusDataSource";
    public static final String PERSEUS_HIT_MATCH_ID = "perseusHitMatchId";
    public static final String PERSEUS_SESSION_ID = "perseusSessionId";
    public static final String UNINITIALIZED_ERROR_MESSAGE = "Application context is missing, PerseusApp should be initialized!";
    private static n logPrintListener;
    public static final PerseusApp INSTANCE = new PerseusApp();

    /* renamed from: eventBatcher$delegate, reason: from kotlin metadata */
    private static final Lazy eventBatcher = LazyKt.lazy(new C1594g(17));
    private static final Set<v> interceptors = new LinkedHashSet();
    private static final List<OnSessionChangedListener> sessionChangedListeners = new ArrayList();

    private PerseusApp() {
    }

    @kotlin.c
    public static final void addDefaultEventVariables(Map<String, String> map) {
        Intrinsics.d(map, "map");
        CoreModule.INSTANCE.getDefaultEventVariablesProvider().addDefaultEventVariables(map);
    }

    @kotlin.c
    public static final void addInterceptor(v interceptor) {
        Intrinsics.d(interceptor, "interceptor");
        interceptors.add(interceptor);
    }

    @kotlin.c
    public static final void addOnSessionChangedListener(OnSessionChangedListener listener) {
        Intrinsics.d(listener, "listener");
        sessionChangedListeners.add(listener);
    }

    private final void batchEventForPublishing(PerseusEvent event) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getDefaultEventVariables());
        linkedHashMap.putAll(Perseus.getDefaultEventVariables(event.getEventAction()));
        linkedHashMap.putAll(event.getParams());
        linkedHashMap.put("perseusHitMatchId", event.getHitMatchId().getValue());
        linkedHashMap.put("eventAction", event.getEventAction());
        linkedHashMap.put("perseusDataSource", event.getPerseusDataSource());
        event.setParams(linkedHashMap);
        getEventBatcher().submit(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventBatcher eventBatcher_delegate$lambda$0() {
        return new EventBatcher(J.b(CoreModule.INSTANCE.getScheduler().plus(J.d()).plus(new C3029F("perseus-event-dispatch"))), EVENT_BATCH_WINDOW_MS, 100, new com.deliveryhero.adtechsdk.di.b(10), new PerseusApp$eventBatcher$2$2(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventBatcher_delegate$lambda$0$0(Throwable error) {
        Intrinsics.d(error, "error");
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Storing tracked events failed with error: ", error, false, 4, null);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void execute(PerseusEvent event) {
        Intrinsics.d(event, "event");
        if (PerseusAppComponent.INSTANCE.isInitialized()) {
            INSTANCE.storeEventForPublishing$perseus_release(event);
        } else {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        }
    }

    @kotlin.c
    public static final String getClientId() {
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        if (perseusAppComponent.isInitialized()) {
            return perseusAppComponent.getClientIdProvider().getClientIdSync();
        }
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        return "null";
    }

    @kotlin.c
    public static final Map<String, String> getDefaultEventVariables() {
        return CoreModule.INSTANCE.getDefaultEventVariablesProvider().getDefaultEventVariables();
    }

    private final EventBatcher getEventBatcher() {
        return (EventBatcher) eventBatcher.getValue();
    }

    @kotlin.c
    public static final long getRetentionTime() {
        return CoreModule.INSTANCE.getPerseusConfigProvider().getRetentionTimeSync();
    }

    @kotlin.c
    public static final Long getSessionCreationTimeStamp() {
        long longValue;
        if (!PerseusAppComponent.INSTANCE.isInitialized()) {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
            return null;
        }
        Long cachedSessionCreationTimeStamp = DataModule.INSTANCE.getPerseusUserLocalDataStore().getCachedSessionCreationTimeStamp();
        if (cachedSessionCreationTimeStamp != null) {
            longValue = cachedSessionCreationTimeStamp.longValue();
        } else {
            longValue = ((Number) J.y(l.f841a, new PerseusApp$getSessionCreationTimeStamp$1(null))).longValue();
        }
        return Long.valueOf(longValue);
    }

    @kotlin.c
    public static final String getSessionId() {
        if (!PerseusAppComponent.INSTANCE.isInitialized()) {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
            return "null";
        }
        String cachedSessionId = DataModule.INSTANCE.getPerseusUserLocalDataStore().getCachedSessionId();
        if (cachedSessionId != null) {
            return cachedSessionId;
        }
        return (String) J.y(l.f841a, new PerseusApp$getSessionId$1(null));
    }

    @kotlin.c
    public static final void init(Context context, PerseusParamsConfig config) {
        Intrinsics.d(context, "context");
        Intrinsics.d(config, "config");
        init$perseus_release(context, config, new com.deliveryhero.adtechsdk.di.b(11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0(Throwable th2) {
        return Unit.INSTANCE;
    }

    public static final void init$perseus_release(Context context, PerseusParamsConfig config, Function1<? super Throwable, Unit> telemetryCompletionHandler) {
        Intrinsics.d(context, "context");
        Intrinsics.d(config, "config");
        Intrinsics.d(telemetryCompletionHandler, "telemetryCompletionHandler");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.b(applicationContext, "null cannot be cast to non-null type android.app.Application");
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        perseusAppComponent.initializeComponent((Application) applicationContext);
        CoreModule.INSTANCE.getPerseusConfigProvider().updateConfigSync(config);
        if (config.getClientId() != null) {
            try {
                perseusAppComponent.getClientIdProvider().setClientIdSync(config.getClientId());
            } catch (Throwable th2) {
                PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Failed to set the client id: ", th2, false, 4, null);
            }
        } else {
            Coroutines.INSTANCE.enqueue(new PerseusApp$init$1(null));
        }
        Coroutines.Companion companion = Coroutines.INSTANCE;
        companion.enqueue(new PerseusApp$init$2(null));
        companion.enqueue(new PerseusApp$init$3(null));
        companion.enqueue(new PerseusApp$init$4(telemetryCompletionHandler, null));
    }

    @kotlin.c
    public static final void removeDefaultEventVariable(String key) {
        Intrinsics.d(key, "key");
        CoreModule.INSTANCE.getDefaultEventVariablesProvider().removeDefaultEventVariable(key);
    }

    @kotlin.c
    public static final void removeOnSessionChangedListener(OnSessionChangedListener listener) {
        Intrinsics.d(listener, "listener");
        sessionChangedListeners.remove(listener);
    }

    @kotlin.c
    public static final void setAdjustId(String adjustId) {
        Intrinsics.d(adjustId, "adjustId");
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new U(adjustId, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAdjustId$lambda$0(String str, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setAdjustId(str);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setAdvertisingId(String advertisingId) {
        Intrinsics.d(advertisingId, "advertisingId");
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new g(advertisingId, 26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAdvertisingId$lambda$0(String str, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setAdvertisingId(str);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setBatchDispatchHitsDelay(long batchDispatchHitsDelay) {
        PerseusAppComponent.INSTANCE.updateBatchDispatchHitsDelaySync(batchDispatchHitsDelay);
    }

    @kotlin.c
    public static final void setBatchSize(int batchSize) {
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new p(batchSize, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBatchSize$lambda$0(int i10, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setBatchSize(i10);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setClientId(String clientId) {
        Intrinsics.d(clientId, "clientId");
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        if (perseusAppComponent.isInitialized()) {
            perseusAppComponent.getClientIdProvider().setClientIdSync(clientId);
        } else {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        }
    }

    @kotlin.c
    public static final void setConsent(Consent consent) {
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new a(consent, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConsent$lambda$0(Consent consent, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setConsent(consent);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setCountryCode(String countryCode) {
        Intrinsics.d(countryCode, "countryCode");
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new U(countryCode, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCountryCode$lambda$0(String str, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setCountryCode(str);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setDebounceSessionLocalStorage(boolean debounceSessionLocalStorage) {
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new f(debounceSessionLocalStorage, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDebounceSessionLocalStorage$lambda$0(boolean z5, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setDebounceSessionLocalStorage(z5);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setDebuggable(boolean debuggable) {
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new f(debuggable, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDebuggable$lambda$0(boolean z5, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setDebuggable(z5);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setDefaultEventVariable(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        CoreModule.INSTANCE.getDefaultEventVariablesProvider().setDefaultEventVariable(key, value);
    }

    @kotlin.c
    public static final void setFirebaseInstanceId(String firebaseInstanceId) {
        Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new U(firebaseInstanceId, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setFirebaseInstanceId$lambda$0(String str, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setFirebaseInstanceId(str);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setGlobalEntityId(String globalEntityId) {
        Intrinsics.d(globalEntityId, "globalEntityId");
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new U(globalEntityId, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setGlobalEntityId$lambda$0(String str, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setGlobalEntityId(str);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setLogPrintCallback(n logPrintCallback) {
        Intrinsics.d(logPrintCallback, "logPrintCallback");
        StandardLogger standardLogger = LoggerModule.INSTANCE.getPerseusLogger().getStandardLogger();
        if (standardLogger != null) {
            standardLogger.setLogPrintCallback(new PerseusApp$sam$com_deliveryhero_perseus_logging_types_LogCallback$0(logPrintCallback));
        }
    }

    @kotlin.c
    public static final void setRetentionTime(long retentionTime) {
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new C0655c(retentionTime, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setRetentionTime$lambda$0(long j10, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setRetentionTime(j10);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void setUserId(String userId) {
        Intrinsics.d(userId, "userId");
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new g(userId, 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUserId$lambda$0(String str, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setUserId(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit storeEventForPublishing$lambda$0(PerseusEvent perseusEvent) {
        INSTANCE.batchEventForPublishing(perseusEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit storeEventsForPublishing$lambda$1(List list) {
        PerseusApp perseusApp = INSTANCE;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            perseusApp.batchEventForPublishing((PerseusEvent) it.next());
        }
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final void updateConfig(PerseusParamsConfig config) {
        Intrinsics.d(config, "config");
        CoreModule.INSTANCE.getPerseusConfigProvider().updateConfigSync(config);
    }

    @kotlin.c
    public static final void updateSessionLastUsedDate() {
        if (PerseusAppComponent.INSTANCE.isInitialized()) {
            Coroutines.INSTANCE.enqueue(new PerseusApp$updateSessionLastUsedDate$1(null));
        } else {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        }
    }

    private final void whenInitialized(Function0<Unit> procedure) {
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        boolean[] zArr = {perseusAppComponent.isInitialized(), CoreModule.INSTANCE.getPerseusConfigProvider().isConfigurationInitialized(), perseusAppComponent.getInitializationDone()};
        for (int i10 = 0; i10 < 3; i10++) {
            if (!zArr[i10]) {
                Coroutines.INSTANCE.enqueue(new PerseusApp$whenInitialized$1(procedure, null));
                return;
            }
        }
        procedure.invoke();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r6.flush(r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (r6.awaitPending(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object flushTrackedEvents$perseus_release(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.PerseusApp$flushTrackedEvents$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.PerseusApp$flushTrackedEvents$1 r0 = (com.deliveryhero.perseus.PerseusApp$flushTrackedEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.PerseusApp$flushTrackedEvents$1 r0 = new com.deliveryhero.perseus.PerseusApp$flushTrackedEvents$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r6)
            goto L53
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.a(r6)
            goto L46
        L38:
            kotlin.ResultKt.a(r6)
            com.deliveryhero.perseus.common.Coroutines$Companion r6 = com.deliveryhero.perseus.common.Coroutines.INSTANCE
            r0.label = r4
            java.lang.Object r6 = r6.awaitPending(r0)
            if (r6 != r1) goto L46
            goto L52
        L46:
            com.deliveryhero.perseus.hits.EventBatcher r6 = r5.getEventBatcher()
            r0.label = r3
            java.lang.Object r6 = r6.flush(r0)
            if (r6 != r1) goto L53
        L52:
            return r1
        L53:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.PerseusApp.flushTrackedEvents$perseus_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Set<v> getInterceptors$perseus_release() {
        return interceptors;
    }

    public final n getLogPrintListener$perseus_release() {
        return logPrintListener;
    }

    public final List<OnSessionChangedListener> getSessionChangedListeners$perseus_release() {
        return sessionChangedListeners;
    }

    public final void storeEventForPublishing$perseus_release(PerseusEvent event) {
        Intrinsics.d(event, "event");
        whenInitialized(new Y(19, event.deepCopy()));
    }

    public final void storeEventsForPublishing$perseus_release(List<PerseusEvent> events) {
        int collectionSizeOrDefault;
        Intrinsics.d(events, "events");
        List<PerseusEvent> list = events;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PerseusEvent) it.next()).deepCopy());
        }
        whenInitialized(new Fi.J(6, arrayList));
    }

    @Override // com.deliveryhero.perseus.PerseusTracker
    public void track(PerseusEvent event) {
        Intrinsics.d(event, "event");
        execute(event);
    }

    @Override // com.deliveryhero.perseus.PerseusTracker
    public void track(PerseusEventFactory eventFactory) {
        Intrinsics.d(eventFactory, "eventFactory");
        execute(eventFactory);
    }

    @kotlin.c
    public static final void execute(List<PerseusEvent> events) {
        Intrinsics.d(events, "events");
        if (PerseusAppComponent.INSTANCE.isInitialized()) {
            INSTANCE.storeEventsForPublishing$perseus_release(events);
        } else {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        }
    }

    @kotlin.c
    public static final void execute(PerseusEventFactory eventFactory) {
        Intrinsics.d(eventFactory, "eventFactory");
        if (!PerseusAppComponent.INSTANCE.isInitialized()) {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        } else {
            INSTANCE.storeEventForPublishing$perseus_release(eventFactory.toPerseusEvent());
        }
    }
}
