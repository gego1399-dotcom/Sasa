package com.deliveryhero.adtechsdk.data.data_source;

import G2.e;
import V2.n;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import dl.AbstractC3026C;
import dl.J;
import io.sentry.SentryEvent;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/DownloadDependenciesResolver;", "", "Ldl/C;", "ioDispatcher", "Lkotlin/Lazy;", "LV2/n;", "downloadManager", "LG2/e;", "cacheDataSourceFactory", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", SentryEvent.JsonKeys.LOGGER, "<init>", "(Ldl/C;Lkotlin/Lazy;Lkotlin/Lazy;Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;)V", "T", "lazyValue", "resolveOrNull", "(Lkotlin/Lazy;)Ljava/lang/Object;", "Lkotlin/Pair;", "resolve", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldl/C;", "Lkotlin/Lazy;", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DownloadDependenciesResolver {
    private final Lazy<e> cacheDataSourceFactory;
    private final Lazy<n> downloadManager;
    private final AbstractC3026C ioDispatcher;
    private final AdtechSDKLogger logger;

    public DownloadDependenciesResolver(AbstractC3026C ioDispatcher, Lazy<n> downloadManager, Lazy<e> cacheDataSourceFactory, AdtechSDKLogger logger) {
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        Intrinsics.d(downloadManager, "downloadManager");
        Intrinsics.d(cacheDataSourceFactory, "cacheDataSourceFactory");
        Intrinsics.d(logger, "logger");
        this.ioDispatcher = ioDispatcher;
        this.downloadManager = downloadManager;
        this.cacheDataSourceFactory = cacheDataSourceFactory;
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T resolveOrNull(Lazy<? extends T> lazyValue) {
        try {
            return lazyValue.getValue();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            this.logger.error("Error creating video asset download dependencies", e11, t.f50853a);
            return null;
        }
    }

    public final Object resolve(Continuation<? super Pair<n, e>> continuation) {
        return (this.downloadManager.isInitialized() && this.cacheDataSourceFactory.isInitialized()) ? new Pair(this.downloadManager.getValue(), this.cacheDataSourceFactory.getValue()) : J.C(this.ioDispatcher, new DownloadDependenciesResolver$resolve$2(this, null), continuation);
    }
}
