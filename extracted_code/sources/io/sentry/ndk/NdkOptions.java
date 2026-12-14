package io.sentry.ndk;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes.dex */
public final class NdkOptions {
    private final String dist;
    private final String dsn;
    private final String environment;
    private final boolean isDebug;
    private final int maxBreadcrumbs;
    private final String outboxPath;
    private final String release;
    private final String sdkName;
    private a ndkHandlerStrategy = a.SENTRY_HANDLER_STRATEGY_DEFAULT;
    private float tracesSampleRate = BitmapDescriptorFactory.HUE_RED;
    private boolean enableAppHangTracking = false;
    private long appHangTimeoutMillis = 5000;
    private boolean enableLogs = false;

    public NdkOptions(String str, boolean z5, String str2, String str3, String str4, String str5, int i10, String str6) {
        this.dsn = str;
        this.isDebug = z5;
        this.outboxPath = str2;
        this.release = str3;
        this.environment = str4;
        this.dist = str5;
        this.maxBreadcrumbs = i10;
        this.sdkName = str6;
    }

    public long getAppHangTimeoutMillis() {
        return this.appHangTimeoutMillis;
    }

    public String getDist() {
        return this.dist;
    }

    public String getDsn() {
        return this.dsn;
    }

    public String getEnvironment() {
        return this.environment;
    }

    public int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public int getNdkHandlerStrategy() {
        return this.ndkHandlerStrategy.getValue();
    }

    public String getOutboxPath() {
        return this.outboxPath;
    }

    public String getRelease() {
        return this.release;
    }

    public String getSdkName() {
        return this.sdkName;
    }

    public float getTracesSampleRate() {
        return this.tracesSampleRate;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public boolean isEnableAppHangTracking() {
        return this.enableAppHangTracking;
    }

    public boolean isEnableLogs() {
        return this.enableLogs;
    }

    public void setAppHangTimeoutMillis(long j10) {
        this.appHangTimeoutMillis = j10;
    }

    public void setEnableAppHangTracking(boolean z5) {
        this.enableAppHangTracking = z5;
    }

    public void setEnableLogs(boolean z5) {
        this.enableLogs = z5;
    }

    public void setNdkHandlerStrategy(a aVar) {
        this.ndkHandlerStrategy = aVar;
    }

    public void setTracesSampleRate(float f6) {
        this.tracesSampleRate = f6;
    }
}
