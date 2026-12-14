package com.deliveryhero.adtechsdk.di;

import android.content.Context;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import com.deliveryhero.adtechsdk.infrastructure.util.ExcludeFromCoverage;
import dl.AbstractC3026C;
import dl.G;
import dl.InterfaceC3028E;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ExcludeFromCoverage
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/deliveryhero/adtechsdk/di/CoreDependencies;", "", "Landroid/content/Context;", "applicationContext", "Ldl/C;", "ioDispatcher", "Ldl/G;", "sdkScope", "Ldl/E;", "coroutineExceptionHandler", "", "videoCacheSizeBytes", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", SentryEvent.JsonKeys.LOGGER, "<init>", "(Landroid/content/Context;Ldl/C;Ldl/G;Ldl/E;JLcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;)V", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Ldl/C;", "getIoDispatcher", "()Ldl/C;", "Ldl/G;", "getSdkScope", "()Ldl/G;", "Ldl/E;", "getCoroutineExceptionHandler", "()Ldl/E;", "J", "getVideoCacheSizeBytes", "()J", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "getLogger", "()Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CoreDependencies {
    private final Context applicationContext;
    private final InterfaceC3028E coroutineExceptionHandler;
    private final AbstractC3026C ioDispatcher;
    private final AdtechSDKLogger logger;
    private final G sdkScope;
    private final long videoCacheSizeBytes;

    public CoreDependencies(Context applicationContext, AbstractC3026C ioDispatcher, G sdkScope, InterfaceC3028E coroutineExceptionHandler, long j10, AdtechSDKLogger logger) {
        Intrinsics.d(applicationContext, "applicationContext");
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        Intrinsics.d(sdkScope, "sdkScope");
        Intrinsics.d(coroutineExceptionHandler, "coroutineExceptionHandler");
        Intrinsics.d(logger, "logger");
        this.applicationContext = applicationContext;
        this.ioDispatcher = ioDispatcher;
        this.sdkScope = sdkScope;
        this.coroutineExceptionHandler = coroutineExceptionHandler;
        this.videoCacheSizeBytes = j10;
        this.logger = logger;
    }

    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final InterfaceC3028E getCoroutineExceptionHandler() {
        return this.coroutineExceptionHandler;
    }

    public final AbstractC3026C getIoDispatcher() {
        return this.ioDispatcher;
    }

    public final AdtechSDKLogger getLogger() {
        return this.logger;
    }

    public final G getSdkScope() {
        return this.sdkScope;
    }

    public final long getVideoCacheSizeBytes() {
        return this.videoCacheSizeBytes;
    }
}
