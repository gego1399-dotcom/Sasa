package com.deliveryhero.perseus;

import Aj.l;
import Bj.h;
import Gl.v;
import Kj.n;
import P4.y;
import android.content.Context;
import com.deliveryhero.perseus.constants.InfrastructureType;
import com.deliveryhero.perseus.core.session.OnSessionChangedListener;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceItem;
import com.deliveryhero.perseus.data.remote.api.model.HitDetails;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.DataModule;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.optin.codegen.PerseusEventFactory;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import dl.J;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xj.C5222f;

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002ghB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\u0007\u0010\u000bJ7\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fH\u0087@¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0087@¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\fH\u0087@¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u001fH\u0087@¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0087@¢\u0006\u0004\b'\u0010(J«\u0001\u0010%\u001a\u00020\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010/2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0007¢\u0006\u0004\b%\u00107J¬\u0001\u0010'\u001a\u00020\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010/2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0087@¢\u0006\u0004\b'\u00108J\u0019\u0010%\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0004\b%\u0010;J\u001a\u0010'\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u000109H\u0087@¢\u0006\u0004\b'\u0010<J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J1\u0010D\u001a\u00020\u00062 \u0010C\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00060AH\u0007¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00062\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bJ\u0010IJ%\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0K2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\bL\u0010MJ)\u0010P\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010N\u001a\u00020\f2\u0006\u0010O\u001a\u00020\fH\u0007¢\u0006\u0004\bP\u0010QJ-\u0010S\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0KH\u0007¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0006H\u0007¢\u0006\u0004\bU\u0010\u0003J!\u0010V\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010N\u001a\u00020\fH\u0007¢\u0006\u0004\bV\u0010WJ\u001f\u0010Z\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020X2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\\\u0010\bJ\u001d\u0010\\\u001a\u00020\u00062\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0007¢\u0006\u0004\b\\\u0010^J\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\\\u0010\u000bR\u0014\u0010_\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010a\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010`R\u0014\u0010b\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u0010`R\u0014\u0010c\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010`R\u0014\u0010d\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010`R\u0014\u0010e\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\be\u0010`R\u0014\u0010f\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\bf\u0010`¨\u0006i"}, d2 = {"Lcom/deliveryhero/perseus/Perseus;", "Lcom/deliveryhero/perseus/PerseusTracker;", "<init>", "()V", "Lcom/deliveryhero/perseus/PerseusEvent;", "event", "", "track", "(Lcom/deliveryhero/perseus/PerseusEvent;)V", "Lcom/deliveryhero/perseus/optin/codegen/PerseusEventFactory;", "eventFactory", "(Lcom/deliveryhero/perseus/optin/codegen/PerseusEventFactory;)V", "", "eventAction", "", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "ecommerceItems", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "ecommerceComponents", "eventModelPayload", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/deliveryhero/perseus/PerseusEvent;", "sessionId", "()Ljava/lang/String;", "sessionIdAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/Date;", "sessionCreationDate", "()Ljava/util/Date;", "sessionCreationDateAsync", "clientId", "clientIdAsync", "", "retentionTime", "()J", "retentionTimeAsync", "Lcom/deliveryhero/perseus/Perseus$Config;", "config", "update", "(Lcom/deliveryhero/perseus/Perseus$Config;)V", "updateAsync", "(Lcom/deliveryhero/perseus/Perseus$Config;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adjustId", "advertisingId", "batchDispatchHitsDelay", "", "batchSize", "countryCode", "", "debounceSessionLocalStorage", "debuggable", "globalEntityId", "userId", "firebaseInstanceId", "Lcom/deliveryhero/perseus/constants/InfrastructureType;", "infrastructure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/deliveryhero/perseus/constants/InfrastructureType;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/deliveryhero/perseus/constants/InfrastructureType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/Consent;", "consent", "(Lcom/deliveryhero/perseus/Consent;)V", "(Lcom/deliveryhero/perseus/Consent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LGl/v;", "interceptor", "addInterceptor", "(LGl/v;)V", "Lkotlin/Function3;", "", "logPrintCallback", "setLogger", "(LKj/n;)V", "Lcom/deliveryhero/perseus/core/session/OnSessionChangedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnSessionChangedListener", "(Lcom/deliveryhero/perseus/core/session/OnSessionChangedListener;)V", "removeOnSessionChangedListener", "", "getDefaultEventVariables", "(Ljava/lang/String;)Ljava/util/Map;", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "setDefaultEventVariable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", Param.MAP, "addDefaultEventVariables", "(Ljava/lang/String;Ljava/util/Map;)V", "updateSessionLastUsedDate", "removeDefaultEventVariable", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;Lcom/deliveryhero/perseus/Perseus$Config;)V", "execute", "events", "(Ljava/util/List;)V", "EVENT_ACTION", "Ljava/lang/String;", "PERSEUS_HIT_MATCH_ID", "PERSEUS_SESSION_ID", "PERSEUS_CLIENT_ID", "PERSEUS_DATA_SOURCE", "UNINITIALIZED_ERROR_MESSAGE", "DEPRECATED_ASYNC_MESSAGE", "Environment", "Config", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Perseus implements PerseusTracker {
    public static final String DEPRECATED_ASYNC_MESSAGE = "Deprecated to conform with SDK guideline. Use the corresponding sync Perseus API instead.";
    public static final String EVENT_ACTION = "eventAction";
    public static final Perseus INSTANCE = new Perseus();
    public static final String PERSEUS_CLIENT_ID = "perseusClientId";
    public static final String PERSEUS_DATA_SOURCE = "perseusDataSource";
    public static final String PERSEUS_HIT_MATCH_ID = "perseusHitMatchId";
    public static final String PERSEUS_SESSION_ID = "perseusSessionId";
    public static final String UNINITIALIZED_ERROR_MESSAGE = "Application context is missing, PerseusApp should be initialized!";
    private final /* synthetic */ PerseusApp $$delegate_0 = PerseusApp.INSTANCE;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BÇ\u0002\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012 \b\u0002\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0\u001b0\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012&\b\u0002\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b0\u001b0 0\u001a\u0012\b\b\u0002\u0010\"\u001a\u00020\u0010\u0012\b\b\u0002\u0010#\u001a\u00020\u0010\u0012\b\b\u0002\u0010$\u001a\u00020\u0010\u0012\b\b\u0002\u0010%\u001a\u00020&¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/deliveryhero/perseus/Perseus$Config;", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "advertisingId", "", "appId", "appName", "appVersionName", "adjustId", "uaId", "entity", "debuggable", "", "baseUrl", "batchSize", "", "retentionTime", "", "countryCode", "userId", "globalEntityId", "consent", "Lcom/deliveryhero/perseus/Consent;", "clientId", "debounceSessionLocalStorage", "appBuildVersion", "routing", "", "Lkotlin/Function1;", "Lcom/deliveryhero/perseus/data/remote/api/model/HitDetails;", "rechargeTo", "firebaseInstanceId", "priorityMapping", "", "Lcom/deliveryhero/perseus/PerseusEvent;", "dispatchDelay", "maxBackoffTime", "telemetryDelay", "infrastructureType", "Lcom/deliveryhero/perseus/constants/InfrastructureType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/deliveryhero/perseus/Consent;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;JJJLcom/deliveryhero/perseus/constants/InfrastructureType;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Config extends PerseusParamsConfig {
        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108352, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67107840, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67106816, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67104768, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67100672, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67092480, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67076096, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, false, null, null, null, null, null, 0L, 0L, 0L, null, 67043328, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, null, null, null, null, null, 0L, 0L, 0L, null, 66977792, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, null, null, null, null, 0L, 0L, 0L, null, 66846720, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, null, null, null, 0L, 0L, 0L, null, 66584576, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, str7, null, null, 0L, 0L, 0L, null, 66060288, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, str7, firebaseInstanceId, null, 0L, 0L, 0L, null, 65011712, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
            Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, str7, firebaseInstanceId, priorityMapping, 0L, 0L, 0L, null, 62914560, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
            Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
            Intrinsics.d(priorityMapping, "priorityMapping");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, str7, firebaseInstanceId, priorityMapping, j11, 0L, 0L, null, 58720256, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
            Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
            Intrinsics.d(priorityMapping, "priorityMapping");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11, long j12) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, str7, firebaseInstanceId, priorityMapping, j11, j12, 0L, null, 50331648, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
            Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
            Intrinsics.d(priorityMapping, "priorityMapping");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11, long j12, long j13) {
            this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, str7, firebaseInstanceId, priorityMapping, j11, j12, j13, null, 33554432, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
            Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
            Intrinsics.d(priorityMapping, "priorityMapping");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String entity, boolean z5, String baseUrl) {
            this(str, appId, appName, appVersionName, str2, null, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108384, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String entity, boolean z5, String baseUrl) {
            this(str, appId, appName, appVersionName, null, null, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108400, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Config(String appId, String appName, String appVersionName, String entity, boolean z5, String baseUrl) {
            this(null, appId, appName, appVersionName, null, null, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108401, null);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Config(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11, long j12, long j13, InfrastructureType infrastructureType) {
            super(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, userId, str4, consent, str5, z6, str6, routing, str7, firebaseInstanceId, priorityMapping, j11, j12, j13, infrastructureType);
            Intrinsics.d(appId, "appId");
            Intrinsics.d(appName, "appName");
            Intrinsics.d(appVersionName, "appVersionName");
            Intrinsics.d(entity, "entity");
            Intrinsics.d(baseUrl, "baseUrl");
            Intrinsics.d(countryCode, "countryCode");
            Intrinsics.d(userId, "userId");
            Intrinsics.d(routing, "routing");
            Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
            Intrinsics.d(priorityMapping, "priorityMapping");
            Intrinsics.d(infrastructureType, "infrastructureType");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ Config(java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, boolean r42, java.lang.String r43, int r44, long r45, java.lang.String r47, java.lang.String r48, java.lang.String r49, com.deliveryhero.perseus.Consent r50, java.lang.String r51, boolean r52, java.lang.String r53, java.util.Map r54, java.lang.String r55, java.lang.String r56, java.util.Map r57, long r58, long r60, long r62, com.deliveryhero.perseus.constants.InfrastructureType r64, int r65, kotlin.jvm.internal.DefaultConstructorMarker r66) {
            /*
                Method dump skipped, instructions count: 226
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.Perseus.Config.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, long, java.lang.String, java.lang.String, java.lang.String, com.deliveryhero.perseus.Consent, java.lang.String, boolean, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.util.Map, long, long, long, com.deliveryhero.perseus.constants.InfrastructureType, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/deliveryhero/perseus/Perseus$Environment;", "", "basePath", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getBasePath", "()Ljava/lang/String;", "STAGING", "PRODUCTION", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Environment {
        private static final /* synthetic */ Dj.a $ENTRIES;
        private static final /* synthetic */ Environment[] $VALUES;
        private final String basePath;
        public static final Environment STAGING = new Environment("STAGING", 0, "https://perseus-stg.deliveryhero.net");
        public static final Environment PRODUCTION = new Environment("PRODUCTION", 1, "https://perseus-productanalytics.deliveryhero.net");

        private static final /* synthetic */ Environment[] $values() {
            return new Environment[]{STAGING, PRODUCTION};
        }

        static {
            Environment[] $values = $values();
            $VALUES = $values;
            $ENTRIES = y.P($values);
        }

        private Environment(String str, int i10, String str2) {
            this.basePath = str2;
        }

        public static Dj.a getEntries() {
            return $ENTRIES;
        }

        public static Environment valueOf(String str) {
            return (Environment) Enum.valueOf(Environment.class, str);
        }

        public static Environment[] values() {
            return (Environment[]) $VALUES.clone();
        }

        public final String getBasePath() {
            return this.basePath;
        }
    }

    private Perseus() {
    }

    public static final void addDefaultEventVariables(String eventAction, Map<String, String> map) {
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(map, "map");
        if (eventAction.length() == 0) {
            CoreModule.INSTANCE.getDefaultEventVariablesProvider().addDefaultEventVariables(map);
        } else {
            CoreModule.INSTANCE.getDefaultEventVariablesProvider().addDefaultEventVariables(eventAction, map);
        }
    }

    public static /* synthetic */ void addDefaultEventVariables$default(String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        addDefaultEventVariables(str, map);
    }

    public static final void addInterceptor(v interceptor) {
        Intrinsics.d(interceptor, "interceptor");
        PerseusApp.addInterceptor(interceptor);
    }

    public static final void addOnSessionChangedListener(OnSessionChangedListener listener) {
        Intrinsics.d(listener, "listener");
        PerseusApp.addOnSessionChangedListener(listener);
    }

    public static final String clientId() {
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        if (perseusAppComponent.isInitialized()) {
            return perseusAppComponent.getClientIdProvider().getClientIdSync();
        }
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        return "null";
    }

    @kotlin.c
    public static final Object clientIdAsync(Continuation<? super String> continuation) {
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        if (perseusAppComponent.isInitialized()) {
            return perseusAppComponent.getClientIdProvider().getClientId(continuation);
        }
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        return "null";
    }

    public static final PerseusEvent eventModelPayload(String eventAction, List<EcommerceItem> ecommerceItems, List<EcommerceComponent> ecommerceComponents) {
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(ecommerceItems, "ecommerceItems");
        Intrinsics.d(ecommerceComponents, "ecommerceComponents");
        C5222f c5222f = new C5222f();
        c5222f.put("perseusSessionId", "");
        c5222f.put("perseusClientId", "");
        Unit unit = Unit.INSTANCE;
        return new PerseusEvent(null, eventAction, null, c5222f.b(), ecommerceItems, ecommerceComponents, 5, null);
    }

    public static /* synthetic */ PerseusEvent eventModelPayload$default(String str, List list, List list2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i10 & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return eventModelPayload(str, list, list2);
    }

    public static final void execute(PerseusEvent event) {
        Intrinsics.d(event, "event");
        PerseusApp.execute(event);
    }

    public static final Map<String, String> getDefaultEventVariables(String eventAction) {
        Intrinsics.d(eventAction, "eventAction");
        return eventAction.length() == 0 ? CoreModule.INSTANCE.getDefaultEventVariablesProvider().getDefaultEventVariables() : CoreModule.INSTANCE.getDefaultEventVariablesProvider().getDefaultEventVariables(eventAction);
    }

    public static /* synthetic */ Map getDefaultEventVariables$default(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        return getDefaultEventVariables(str);
    }

    public static final void init(Context context, Config config) {
        Intrinsics.d(context, "context");
        Intrinsics.d(config, "config");
        PerseusApp.init(context, config);
    }

    public static final void removeDefaultEventVariable(String eventAction, String key) {
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(key, "key");
        if (eventAction.length() == 0) {
            CoreModule.INSTANCE.getDefaultEventVariablesProvider().removeDefaultEventVariable(key);
        } else {
            CoreModule.INSTANCE.getDefaultEventVariablesProvider().removeDefaultEventVariable(eventAction, key);
        }
    }

    public static /* synthetic */ void removeDefaultEventVariable$default(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        removeDefaultEventVariable(str, str2);
    }

    public static final void removeOnSessionChangedListener(OnSessionChangedListener listener) {
        Intrinsics.d(listener, "listener");
        PerseusApp.removeOnSessionChangedListener(listener);
    }

    public static final long retentionTime() {
        return CoreModule.INSTANCE.getPerseusConfigProvider().getRetentionTimeSync();
    }

    @kotlin.c
    public static final Object retentionTimeAsync(Continuation<? super Long> continuation) {
        return CoreModule.INSTANCE.getPerseusConfigProvider().getRetentionTime(continuation);
    }

    public static final Date sessionCreationDate() {
        if (!PerseusAppComponent.INSTANCE.isInitialized()) {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
            return null;
        }
        Long cachedSessionCreationTimeStamp = DataModule.INSTANCE.getPerseusUserLocalDataStore().getCachedSessionCreationTimeStamp();
        if (cachedSessionCreationTimeStamp != null) {
            return new Date(cachedSessionCreationTimeStamp.longValue());
        }
        return (Date) J.y(l.f841a, new Perseus$sessionCreationDate$2(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @kotlin.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object sessionCreationDateAsync(kotlin.coroutines.Continuation<? super java.util.Date> r6) {
        /*
            boolean r0 = r6 instanceof com.deliveryhero.perseus.Perseus$sessionCreationDateAsync$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.Perseus$sessionCreationDateAsync$1 r0 = (com.deliveryhero.perseus.Perseus$sessionCreationDateAsync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.Perseus$sessionCreationDateAsync$1 r0 = new com.deliveryhero.perseus.Perseus$sessionCreationDateAsync$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.a(r6)
            com.deliveryhero.perseus.di.PerseusAppComponent r6 = com.deliveryhero.perseus.di.PerseusAppComponent.INSTANCE
            boolean r2 = r6.isInitialized()
            if (r2 == 0) goto L55
            com.deliveryhero.perseus.core.session.AppSessionManager r6 = r6.getAppSessionProvider()
            r0.label = r3
            java.lang.Object r6 = r6.getUserSessionCreationTimeStamp(r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            java.lang.Number r6 = (java.lang.Number) r6
            long r0 = r6.longValue()
            java.util.Date r6 = new java.util.Date
            r6.<init>(r0)
            return r6
        L55:
            com.deliveryhero.perseus.di.LoggerModule r6 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r6.getPerseusLogger()
            r4 = 6
            r5 = 0
            java.lang.String r1 = "Application context is missing, PerseusApp should be initialized!"
            r2 = 0
            r3 = 0
            com.deliveryhero.perseus.logger.PerseusLogger.e$default(r0, r1, r2, r3, r4, r5)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.Perseus.sessionCreationDateAsync(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final String sessionId() {
        if (!PerseusAppComponent.INSTANCE.isInitialized()) {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
            return "null";
        }
        String cachedSessionId = DataModule.INSTANCE.getPerseusUserLocalDataStore().getCachedSessionId();
        if (cachedSessionId != null) {
            return cachedSessionId;
        }
        return (String) J.y(l.f841a, new Perseus$sessionId$1(null));
    }

    @kotlin.c
    public static final Object sessionIdAsync(Continuation<? super String> continuation) {
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        if (perseusAppComponent.isInitialized()) {
            return perseusAppComponent.getAppSessionProvider().getUserSessionId(continuation);
        }
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        return "null";
    }

    public static final void setDefaultEventVariable(String eventAction, String key, String value) {
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        if (eventAction.length() == 0) {
            CoreModule.INSTANCE.getDefaultEventVariablesProvider().setDefaultEventVariable(key, value);
        } else {
            CoreModule.INSTANCE.getDefaultEventVariablesProvider().setDefaultEventVariable(eventAction, key, value);
        }
    }

    public static /* synthetic */ void setDefaultEventVariable$default(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        setDefaultEventVariable(str, str2, str3);
    }

    public static final void setLogger(n logPrintCallback) {
        Intrinsics.d(logPrintCallback, "logPrintCallback");
        PerseusApp.setLogPrintCallback(logPrintCallback);
    }

    public static final void update() {
        update$default(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ void update$default(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11, String str6, String str7, InfrastructureType infrastructureType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        if ((i10 & 8) != 0) {
            num = null;
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            str4 = null;
        }
        if ((i10 & 64) != 0) {
            bool = null;
        }
        if ((i10 & 128) != 0) {
            bool2 = null;
        }
        if ((i10 & 256) != 0) {
            str5 = null;
        }
        if ((i10 & 512) != 0) {
            l11 = null;
        }
        if ((i10 & 1024) != 0) {
            str6 = null;
        }
        if ((i10 & 2048) != 0) {
            str7 = null;
        }
        if ((i10 & 4096) != 0) {
            infrastructureType = null;
        }
        update(str, str2, l10, num, str3, str4, bool, bool2, str5, l11, str6, str7, infrastructureType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$1(String str, String str2, String str3, String str4, String str5, Boolean bool, Integer num, Boolean bool2, Long l10, String str6, InfrastructureType infrastructureType, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        if (str != null) {
            mutateConfigSync.setUserId(str);
        }
        if (str2 != null) {
            mutateConfigSync.setCountryCode(str2);
        }
        if (str3 != null) {
            mutateConfigSync.setAdjustId(str3);
        }
        if (str4 != null) {
            mutateConfigSync.setAdvertisingId(str4);
        }
        if (str5 != null) {
            mutateConfigSync.setGlobalEntityId(str5);
        }
        if (bool != null) {
            mutateConfigSync.setDebounceSessionLocalStorage(bool.booleanValue());
        }
        if (num != null) {
            mutateConfigSync.setBatchSize(num.intValue());
        }
        if (bool2 != null) {
            mutateConfigSync.setDebuggable(bool2.booleanValue());
        }
        if (l10 != null) {
            mutateConfigSync.setRetentionTime(l10.longValue());
        }
        if (str6 != null) {
            mutateConfigSync.setFirebaseInstanceId(str6);
        }
        if (infrastructureType != null) {
            mutateConfigSync.setInfrastructureType(infrastructureType);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$2(Consent consent, PerseusParamsConfig mutateConfigSync) {
        Intrinsics.d(mutateConfigSync, "$this$mutateConfigSync");
        mutateConfigSync.setConsent(consent);
        return Unit.INSTANCE;
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11, String str6, String str7, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, str4, bool, bool2, str5, l11, str6, str7, null, continuation, 4096, null);
    }

    public static /* synthetic */ Object updateAsync$default(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11, String str6, String str7, InfrastructureType infrastructureType, Continuation continuation, int i10, Object obj) {
        return updateAsync((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : bool, (i10 & 128) != 0 ? null : bool2, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? null : l11, (i10 & 1024) != 0 ? null : str6, (i10 & 2048) != 0 ? null : str7, (i10 & 4096) != 0 ? null : infrastructureType, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$0(String str) {
        return str != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$1(String str) {
        return str != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$10(Long l10) {
        return l10 != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$11(String str) {
        return str != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$12(InfrastructureType infrastructureType) {
        return infrastructureType != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$2(String str) {
        return str != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$3(String str) {
        return str != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$4(String str) {
        return str != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$5(String str) {
        return str != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$6(Boolean bool) {
        return bool != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$7(Integer num) {
        return num != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$8(Long l10) {
        return l10 != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAsync$lambda$0$9(Boolean bool) {
        return bool != null;
    }

    public static final void updateSessionLastUsedDate() {
        PerseusApp.updateSessionLastUsedDate();
    }

    @Override // com.deliveryhero.perseus.PerseusTracker
    public void track(PerseusEvent event) {
        Intrinsics.d(event, "event");
        this.$$delegate_0.track(event);
    }

    public static final void execute(List<PerseusEvent> events) {
        Intrinsics.d(events, "events");
        PerseusApp.execute(events);
    }

    public static final void update(String str) {
        update$default(str, null, null, null, null, null, null, null, null, null, null, null, null, 8190, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11, String str6, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, str4, bool, bool2, str5, l11, str6, null, null, continuation, 6144, null);
    }

    @Override // com.deliveryhero.perseus.PerseusTracker
    public void track(PerseusEventFactory eventFactory) {
        Intrinsics.d(eventFactory, "eventFactory");
        this.$$delegate_0.track(eventFactory);
    }

    public static final void execute(PerseusEventFactory eventFactory) {
        Intrinsics.d(eventFactory, "eventFactory");
        PerseusApp.execute(eventFactory);
    }

    public static final void update(String str, String str2) {
        update$default(str, str2, null, null, null, null, null, null, null, null, null, null, null, 8188, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, str4, bool, bool2, str5, l11, null, null, null, continuation, 7168, null);
    }

    public static final void update(String str, String str2, Long l10) {
        update$default(str, str2, l10, null, null, null, null, null, null, null, null, null, null, 8184, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, str4, bool, bool2, str5, null, null, null, null, continuation, 7680, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num) {
        update$default(str, str2, l10, num, null, null, null, null, null, null, null, null, null, 8176, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, str4, bool, bool2, null, null, null, null, null, continuation, 7936, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3) {
        update$default(str, str2, l10, num, str3, null, null, null, null, null, null, null, null, 8160, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, str4, bool, null, null, null, null, null, null, continuation, 8064, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3, String str4) {
        update$default(str, str2, l10, num, str3, str4, null, null, null, null, null, null, null, 8128, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, String str4, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, str4, null, null, null, null, null, null, null, continuation, 8128, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool) {
        update$default(str, str2, l10, num, str3, str4, bool, null, null, null, null, null, null, 8064, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, String str3, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, str3, null, null, null, null, null, null, null, null, continuation, 8160, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2) {
        update$default(str, str2, l10, num, str3, str4, bool, bool2, null, null, null, null, null, 7936, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Integer num, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, num, null, null, null, null, null, null, null, null, null, continuation, 8176, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5) {
        update$default(str, str2, l10, num, str3, str4, bool, bool2, str5, null, null, null, null, 7680, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Long l10, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, l10, null, null, null, null, null, null, null, null, null, null, continuation, 8184, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11) {
        update$default(str, str2, l10, num, str3, str4, bool, bool2, str5, l11, null, null, null, 7168, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, String str2, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, str2, null, null, null, null, null, null, null, null, null, null, null, continuation, 8188, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11, String str6) {
        update$default(str, str2, l10, num, str3, str4, bool, bool2, str5, l11, str6, null, null, 6144, null);
    }

    @kotlin.c
    public static final Object updateAsync(String str, Continuation<? super Unit> continuation) {
        return updateAsync$default(str, null, null, null, null, null, null, null, null, null, null, null, null, continuation, 8190, null);
    }

    public static final void update(String str, String str2, Long l10, Integer num, String str3, String str4, Boolean bool, Boolean bool2, String str5, Long l11, String str6, String str7) {
        update$default(str, str2, l10, num, str3, str4, bool, bool2, str5, l11, str6, str7, null, 4096, null);
    }

    @kotlin.c
    public static final Object updateAsync(Continuation<? super Unit> continuation) {
        return updateAsync$default(null, null, null, null, null, null, null, null, null, null, null, null, null, continuation, 8191, null);
    }

    public static final void update(Config config) {
        Intrinsics.d(config, "config");
        CoreModule.INSTANCE.getPerseusConfigProvider().updateConfigSync(config);
    }

    @kotlin.c
    public static final Object updateAsync(Config config, Continuation<? super Unit> continuation) {
        Object updateConfig = CoreModule.INSTANCE.getPerseusConfigProvider().updateConfig(config, continuation);
        return updateConfig == h.getCOROUTINE_SUSPENDED() ? updateConfig : Unit.INSTANCE;
    }

    public static final void update(final String adjustId, final String advertisingId, Long batchDispatchHitsDelay, final Integer batchSize, String clientId, final String countryCode, final Boolean debounceSessionLocalStorage, final Boolean debuggable, final String globalEntityId, final Long retentionTime, final String userId, final String firebaseInstanceId, final InfrastructureType infrastructure) {
        if (clientId != null) {
            PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
            if (perseusAppComponent.isInitialized()) {
                perseusAppComponent.getClientIdProvider().setClientIdSync(clientId);
            }
        }
        if (batchDispatchHitsDelay != null) {
            PerseusAppComponent.INSTANCE.updateBatchDispatchHitsDelaySync(batchDispatchHitsDelay.longValue());
        }
        List listOf = CollectionsKt.listOf(adjustId, advertisingId, batchSize, countryCode, debounceSessionLocalStorage, debuggable, globalEntityId, retentionTime, userId, firebaseInstanceId, infrastructure);
        if ((listOf instanceof Collection) && listOf.isEmpty()) {
            return;
        }
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new Function1() { // from class: com.deliveryhero.perseus.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit update$lambda$1;
                        update$lambda$1 = Perseus.update$lambda$1(userId, countryCode, adjustId, advertisingId, globalEntityId, debounceSessionLocalStorage, batchSize, debuggable, retentionTime, firebaseInstanceId, infrastructure, (PerseusParamsConfig) obj);
                        return update$lambda$1;
                    }
                });
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x01c6 -> B:10:0x01ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x01c9 -> B:10:0x01ce). Please report as a decompilation issue!!! */
    @kotlin.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object updateAsync(java.lang.String r19, java.lang.String r20, final java.lang.Long r21, java.lang.Integer r22, java.lang.String r23, java.lang.String r24, final java.lang.Boolean r25, final java.lang.Boolean r26, java.lang.String r27, final java.lang.Long r28, java.lang.String r29, java.lang.String r30, com.deliveryhero.perseus.constants.InfrastructureType r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.Perseus.updateAsync(java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, com.deliveryhero.perseus.constants.InfrastructureType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void update(Consent consent) {
        CoreModule.INSTANCE.getPerseusConfigProvider().mutateConfigSync(new a(consent, 0));
    }

    @kotlin.c
    public static final Object updateAsync(Consent consent, Continuation<? super Unit> continuation) {
        Object consent2 = CoreModule.INSTANCE.getPerseusConfigProvider().setConsent(consent, continuation);
        return consent2 == h.getCOROUTINE_SUSPENDED() ? consent2 : Unit.INSTANCE;
    }
}
