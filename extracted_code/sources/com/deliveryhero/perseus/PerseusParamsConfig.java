package com.deliveryhero.perseus;

import com.deliveryhero.perseus.constants.InfrastructureType;
import com.deliveryhero.perseus.data.remote.api.model.HitDetails;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@kotlin.c
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bC\b\u0017\u0018\u00002\u00020\u0001BÇ\u0002\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012 \b\u0002\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0\u001b0\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012&\b\u0002\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b0\u001b0 0\u001a\u0012\b\b\u0002\u0010\"\u001a\u00020\u0010\u0012\b\b\u0002\u0010#\u001a\u00020\u0010\u0012\b\b\u0002\u0010$\u001a\u00020\u0010\u0012\b\b\u0002\u0010%\u001a\u00020&¢\u0006\u0004\b'\u0010(J\r\u0010g\u001a\u00020\u0003H\u0000¢\u0006\u0002\bhR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010*\"\u0004\b1\u0010,R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010*\"\u0004\bB\u0010,R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010*\"\u0004\bD\u0010,R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010*\"\u0004\bF\u0010,R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010*R\u001a\u0010\u0017\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00105\"\u0004\bM\u00107R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010*\"\u0004\bO\u0010,R)\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010*\"\u0004\bS\u0010,R\u001a\u0010\u001e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010*\"\u0004\bU\u0010,R8\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b0\u001b0 0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010XR\u001a\u0010\"\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010>\"\u0004\bZ\u0010@R\u001a\u0010#\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010>\"\u0004\b\\\u0010@R\u001a\u0010$\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010>\"\u0004\b^\u0010@R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010d\u001a\u00020\u00032\u0006\u0010c\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010*\"\u0004\bf\u0010,¨\u0006i"}, d2 = {"Lcom/deliveryhero/perseus/PerseusParamsConfig;", "", "advertisingId", "", "appId", "appName", "appVersionName", "adjustId", "uaId", "entity", "debuggable", "", "baseUrl", "batchSize", "", "retentionTime", "", "countryCode", "userId", "globalEntityId", "consent", "Lcom/deliveryhero/perseus/Consent;", "clientId", "debounceSessionLocalStorage", "appBuildVersion", "routing", "", "Lkotlin/Function1;", "Lcom/deliveryhero/perseus/data/remote/api/model/HitDetails;", "rechargeTo", "firebaseInstanceId", "priorityMapping", "", "Lcom/deliveryhero/perseus/PerseusEvent;", "dispatchDelay", "maxBackoffTime", "telemetryDelay", "infrastructureType", "Lcom/deliveryhero/perseus/constants/InfrastructureType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/deliveryhero/perseus/Consent;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;JJJLcom/deliveryhero/perseus/constants/InfrastructureType;)V", "getAdvertisingId", "()Ljava/lang/String;", "setAdvertisingId", "(Ljava/lang/String;)V", "getAppId", "getAppName", "getAppVersionName", "getAdjustId", "setAdjustId", "getUaId", "getEntity", "getDebuggable", "()Z", "setDebuggable", "(Z)V", "getBaseUrl", "getBatchSize", "()I", "setBatchSize", "(I)V", "getRetentionTime", "()J", "setRetentionTime", "(J)V", "getCountryCode", "setCountryCode", "getUserId", "setUserId", "getGlobalEntityId", "setGlobalEntityId", "getConsent", "()Lcom/deliveryhero/perseus/Consent;", "setConsent", "(Lcom/deliveryhero/perseus/Consent;)V", "getClientId", "getDebounceSessionLocalStorage", "setDebounceSessionLocalStorage", "getAppBuildVersion", "setAppBuildVersion", "getRouting", "()Ljava/util/Map;", "getRechargeTo", "setRechargeTo", "getFirebaseInstanceId", "setFirebaseInstanceId", "getPriorityMapping", "setPriorityMapping", "(Ljava/util/Map;)V", "getDispatchDelay", "setDispatchDelay", "getMaxBackoffTime", "setMaxBackoffTime", "getTelemetryDelay", "setTelemetryDelay", "getInfrastructureType", "()Lcom/deliveryhero/perseus/constants/InfrastructureType;", "setInfrastructureType", "(Lcom/deliveryhero/perseus/constants/InfrastructureType;)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "sdkVersionName", "getSdkVersionName", "setSdkVersionName$perseus_release", "getDefaultEndpoint", "getDefaultEndpoint$perseus_release", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class PerseusParamsConfig {
    private String adjustId;
    private String advertisingId;
    private String appBuildVersion;
    private final String appId;
    private final String appName;
    private final String appVersionName;
    private final String baseUrl;
    private int batchSize;
    private final String clientId;
    private Consent consent;
    private String countryCode;
    private boolean debounceSessionLocalStorage;
    private boolean debuggable;
    private long dispatchDelay;
    private final String entity;
    private String firebaseInstanceId;
    private String globalEntityId;
    private InfrastructureType infrastructureType;
    private long maxBackoffTime;
    private Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping;
    private String rechargeTo;
    private long retentionTime;
    private final Map<String, Function1<HitDetails, Boolean>> routing;
    private String sdkVersionName;
    private long telemetryDelay;
    private final String uaId;
    private String userId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl) {
        this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108352, null);
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(entity, "entity");
        Intrinsics.d(baseUrl, "baseUrl");
    }

    public final String getAdjustId() {
        return this.adjustId;
    }

    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    public final String getAppBuildVersion() {
        return this.appBuildVersion;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersionName() {
        return this.appVersionName;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final int getBatchSize() {
        return this.batchSize;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final Consent getConsent() {
        return this.consent;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final boolean getDebounceSessionLocalStorage() {
        return this.debounceSessionLocalStorage;
    }

    public final boolean getDebuggable() {
        return this.debuggable;
    }

    public final String getDefaultEndpoint$perseus_release() {
        return this.baseUrl + "/v1" + this.infrastructureType.getUrlPrefix() + "insert/" + this.entity + "/hits";
    }

    public final long getDispatchDelay() {
        return this.dispatchDelay;
    }

    public final String getEntity() {
        return this.entity;
    }

    public final String getFirebaseInstanceId() {
        return this.firebaseInstanceId;
    }

    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    public final InfrastructureType getInfrastructureType() {
        return this.infrastructureType;
    }

    public final long getMaxBackoffTime() {
        return this.maxBackoffTime;
    }

    public final Map<Integer, List<Function1<PerseusEvent, Boolean>>> getPriorityMapping() {
        return this.priorityMapping;
    }

    public final String getRechargeTo() {
        return this.rechargeTo;
    }

    public final long getRetentionTime() {
        return this.retentionTime;
    }

    public final Map<String, Function1<HitDetails, Boolean>> getRouting() {
        return this.routing;
    }

    public final String getSdkVersionName() {
        return this.sdkVersionName;
    }

    public final long getTelemetryDelay() {
        return this.telemetryDelay;
    }

    public final String getUaId() {
        return this.uaId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setAdjustId(String str) {
        this.adjustId = str;
    }

    public final void setAdvertisingId(String str) {
        this.advertisingId = str;
    }

    public final void setAppBuildVersion(String str) {
        this.appBuildVersion = str;
    }

    public final void setBatchSize(int i10) {
        this.batchSize = i10;
    }

    public final void setConsent(Consent consent) {
        this.consent = consent;
    }

    public final void setCountryCode(String str) {
        Intrinsics.d(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setDebounceSessionLocalStorage(boolean z5) {
        this.debounceSessionLocalStorage = z5;
    }

    public final void setDebuggable(boolean z5) {
        this.debuggable = z5;
    }

    public final void setDispatchDelay(long j10) {
        this.dispatchDelay = j10;
    }

    public final void setFirebaseInstanceId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.firebaseInstanceId = str;
    }

    public final void setGlobalEntityId(String str) {
        this.globalEntityId = str;
    }

    public final void setInfrastructureType(InfrastructureType infrastructureType) {
        Intrinsics.d(infrastructureType, "<set-?>");
        this.infrastructureType = infrastructureType;
    }

    public final void setMaxBackoffTime(long j10) {
        this.maxBackoffTime = j10;
    }

    public final void setPriorityMapping(Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> map) {
        Intrinsics.d(map, "<set-?>");
        this.priorityMapping = map;
    }

    public final void setRechargeTo(String str) {
        this.rechargeTo = str;
    }

    public final void setRetentionTime(long j10) {
        this.retentionTime = j10;
    }

    public final void setSdkVersionName$perseus_release(String str) {
        Intrinsics.d(str, "<set-?>");
        this.sdkVersionName = str;
    }

    public final void setTelemetryDelay(long j10) {
        this.telemetryDelay = j10;
    }

    public final void setUserId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.userId = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10) {
        this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67107840, null);
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(entity, "entity");
        Intrinsics.d(baseUrl, "baseUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10) {
        this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67106816, null);
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(entity, "entity");
        Intrinsics.d(baseUrl, "baseUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode) {
        this(str, appId, appName, appVersionName, str2, str3, entity, z5, baseUrl, i10, j10, countryCode, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67104768, null);
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(entity, "entity");
        Intrinsics.d(baseUrl, "baseUrl");
        Intrinsics.d(countryCode, "countryCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11, long j12) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11, long j12, long j13) {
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
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String entity, boolean z5, String baseUrl) {
        this(str, appId, appName, appVersionName, str2, null, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108384, null);
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(entity, "entity");
        Intrinsics.d(baseUrl, "baseUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String entity, boolean z5, String baseUrl) {
        this(str, appId, appName, appVersionName, null, null, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108400, null);
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(entity, "entity");
        Intrinsics.d(baseUrl, "baseUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerseusParamsConfig(String appId, String appName, String appVersionName, String entity, boolean z5, String baseUrl) {
        this(null, appId, appName, appVersionName, null, null, entity, z5, baseUrl, 0, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67108401, null);
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(entity, "entity");
        Intrinsics.d(baseUrl, "baseUrl");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PerseusParamsConfig(String str, String appId, String appName, String appVersionName, String str2, String str3, String entity, boolean z5, String baseUrl, int i10, long j10, String countryCode, String userId, String str4, Consent consent, String str5, boolean z6, String str6, Map<String, ? extends Function1<? super HitDetails, Boolean>> routing, String str7, String firebaseInstanceId, Map<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> priorityMapping, long j11, long j12, long j13, InfrastructureType infrastructureType) {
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
        this.advertisingId = str;
        this.appId = appId;
        this.appName = appName;
        this.appVersionName = appVersionName;
        this.adjustId = str2;
        this.uaId = str3;
        this.entity = entity;
        this.debuggable = z5;
        this.baseUrl = baseUrl;
        this.batchSize = i10;
        this.retentionTime = j10;
        this.countryCode = countryCode;
        this.userId = userId;
        this.globalEntityId = str4;
        this.consent = consent;
        this.clientId = str5;
        this.debounceSessionLocalStorage = z6;
        this.appBuildVersion = str6;
        this.routing = routing;
        this.rechargeTo = str7;
        this.firebaseInstanceId = firebaseInstanceId;
        this.priorityMapping = priorityMapping;
        this.dispatchDelay = j11;
        this.maxBackoffTime = j12;
        this.telemetryDelay = j13;
        this.infrastructureType = infrastructureType;
        this.sdkVersionName = "5.11.0";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ PerseusParamsConfig(java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, boolean r42, java.lang.String r43, int r44, long r45, java.lang.String r47, java.lang.String r48, java.lang.String r49, com.deliveryhero.perseus.Consent r50, java.lang.String r51, boolean r52, java.lang.String r53, java.util.Map r54, java.lang.String r55, java.lang.String r56, java.util.Map r57, long r58, long r60, long r62, com.deliveryhero.perseus.constants.InfrastructureType r64, int r65, kotlin.jvm.internal.DefaultConstructorMarker r66) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.PerseusParamsConfig.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, long, java.lang.String, java.lang.String, java.lang.String, com.deliveryhero.perseus.Consent, java.lang.String, boolean, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.util.Map, long, long, long, com.deliveryhero.perseus.constants.InfrastructureType, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
