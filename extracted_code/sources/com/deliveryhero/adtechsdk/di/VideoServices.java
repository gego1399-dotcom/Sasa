package com.deliveryhero.adtechsdk.di;

import F2.o;
import G2.e;
import G2.t;
import G2.w;
import V2.n;
import android.content.Context;
import c6.C1594g;
import com.deliveryhero.adtechsdk.data.data_source.DownloadDependenciesResolver;
import com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import com.deliveryhero.adtechsdk.infrastructure.util.ExcludeFromCoverage;
import dl.AbstractC3026C;
import dl.AbstractC3045h0;
import dl.InterfaceC3028E;
import dl.V;
import io.sentry.SentryEvent;
import java.io.File;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ExcludeFromCoverage
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\rR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\rR\u001b\u0010$\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\r\u001a\u0004\b,\u0010-R\u0011\u00100\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00105\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/deliveryhero/adtechsdk/di/VideoServices;", "", "<init>", "()V", "Lcom/deliveryhero/adtechsdk/di/CoreDependencies;", "dependencies", "", "attach", "(Lcom/deliveryhero/adtechsdk/di/CoreDependencies;)V", "attachedDependencies", "Lcom/deliveryhero/adtechsdk/di/CoreDependencies;", "LF2/o;", "httpDataSourceFactory$delegate", "Lkotlin/Lazy;", "getHttpDataSourceFactory", "()LF2/o;", "httpDataSourceFactory", "LE2/c;", "databaseProvider$delegate", "getDatabaseProvider", "()LE2/c;", "databaseProvider", "LG2/w;", "cache$delegate", "getCache", "()LG2/w;", "cache", "Lkotlin/Lazy;", "LG2/e;", "cacheDataSourceFactory", "LV2/n;", "downloadManager", "Lcom/deliveryhero/adtechsdk/di/MediaSourceFactoryProvider;", "mediaSourceFactoryProvider$delegate", "getMediaSourceFactoryProvider", "()Lcom/deliveryhero/adtechsdk/di/MediaSourceFactoryProvider;", "mediaSourceFactoryProvider", "Lcom/deliveryhero/adtechsdk/data/data_source/DownloadDependenciesResolver;", "downloadDependenciesResolver$delegate", "getDownloadDependenciesResolver", "()Lcom/deliveryhero/adtechsdk/data/data_source/DownloadDependenciesResolver;", "downloadDependenciesResolver", "Lcom/deliveryhero/adtechsdk/data/data_source/VideoAssetDataSource;", "videoAssetDataSource$delegate", "getVideoAssetDataSource", "()Lcom/deliveryhero/adtechsdk/data/data_source/VideoAssetDataSource;", "videoAssetDataSource", "", "isAttached", "()Z", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "getLogger", "()Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", SentryEvent.JsonKeys.LOGGER, "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class VideoServices {
    private static volatile CoreDependencies attachedDependencies;
    public static final VideoServices INSTANCE = new VideoServices();

    /* renamed from: httpDataSourceFactory$delegate, reason: from kotlin metadata */
    private static final Lazy httpDataSourceFactory = LazyKt.lazy(new C1594g(5));

    /* renamed from: databaseProvider$delegate, reason: from kotlin metadata */
    private static final Lazy databaseProvider = LazyKt.lazy(new C1594g(6));

    /* renamed from: cache$delegate, reason: from kotlin metadata */
    private static final Lazy cache = LazyKt.lazy(new C1594g(7));
    private static final Lazy<e> cacheDataSourceFactory = LazyKt.lazy(new C1594g(8));
    private static final Lazy<n> downloadManager = LazyKt.lazy(new C1594g(9));

    /* renamed from: mediaSourceFactoryProvider$delegate, reason: from kotlin metadata */
    private static final Lazy mediaSourceFactoryProvider = LazyKt.lazy(new C1594g(10));

    /* renamed from: downloadDependenciesResolver$delegate, reason: from kotlin metadata */
    private static final Lazy downloadDependenciesResolver = LazyKt.lazy(new C1594g(11));

    /* renamed from: videoAssetDataSource$delegate, reason: from kotlin metadata */
    private static final Lazy videoAssetDataSource = LazyKt.lazy(new C1594g(12));

    private VideoServices() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e cacheDataSourceFactory$lambda$3() {
        e eVar = new e();
        VideoServices videoServices = INSTANCE;
        eVar.c(videoServices.getCache());
        eVar.e(videoServices.getHttpDataSourceFactory());
        eVar.d();
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w cache_delegate$lambda$2() {
        CoreDependencies coreDependencies = attachedDependencies;
        if (coreDependencies == null) {
            Intrinsics.k("attachedDependencies");
            throw null;
        }
        File file = new File(coreDependencies.getApplicationContext().getCacheDir(), "adtechsdk_media_cache");
        CoreDependencies coreDependencies2 = attachedDependencies;
        if (coreDependencies2 != null) {
            return new w(file, new t(coreDependencies2.getVideoCacheSizeBytes()), INSTANCE.getDatabaseProvider());
        }
        Intrinsics.k("attachedDependencies");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E2.c databaseProvider_delegate$lambda$1() {
        CoreDependencies coreDependencies = attachedDependencies;
        if (coreDependencies != null) {
            return new E2.c(coreDependencies.getApplicationContext());
        }
        Intrinsics.k("attachedDependencies");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadDependenciesResolver downloadDependenciesResolver_delegate$lambda$7() {
        CoreDependencies coreDependencies = attachedDependencies;
        if (coreDependencies != null) {
            return new DownloadDependenciesResolver(coreDependencies.getIoDispatcher(), downloadManager, cacheDataSourceFactory, INSTANCE.getLogger());
        }
        Intrinsics.k("attachedDependencies");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n downloadManager$lambda$5() {
        Executor v10;
        CoreDependencies coreDependencies = attachedDependencies;
        if (coreDependencies == null) {
            Intrinsics.k("attachedDependencies");
            throw null;
        }
        Context applicationContext = coreDependencies.getApplicationContext();
        VideoServices videoServices = INSTANCE;
        AbstractC3045h0 abstractC3045h0 = null;
        E2.c databaseProvider2 = videoServices.getDatabaseProvider();
        w cache2 = videoServices.getCache();
        o httpDataSourceFactory2 = videoServices.getHttpDataSourceFactory();
        CoreDependencies coreDependencies2 = attachedDependencies;
        if (coreDependencies2 == null) {
            Intrinsics.k("attachedDependencies");
            throw null;
        }
        AbstractC3026C ioDispatcher = coreDependencies2.getIoDispatcher();
        if (ioDispatcher instanceof AbstractC3045h0) {
            abstractC3045h0 = (AbstractC3045h0) ioDispatcher;
        }
        if (abstractC3045h0 == null || (v10 = abstractC3045h0.T()) == null) {
            v10 = new V(ioDispatcher);
        }
        n nVar = new n(applicationContext, databaseProvider2, cache2, httpDataSourceFactory2, v10);
        nVar.b();
        nVar.c();
        return nVar;
    }

    private final w getCache() {
        return (w) cache.getValue();
    }

    private final E2.c getDatabaseProvider() {
        return (E2.c) databaseProvider.getValue();
    }

    private final o getHttpDataSourceFactory() {
        return (o) httpDataSourceFactory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o httpDataSourceFactory_delegate$lambda$0() {
        return new o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaSourceFactoryProvider mediaSourceFactoryProvider_delegate$lambda$6() {
        return new MediaSourceFactoryProvider(cacheDataSourceFactory, INSTANCE.getHttpDataSourceFactory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoAssetDataSource videoAssetDataSource_delegate$lambda$8() {
        CoreDependencies coreDependencies = attachedDependencies;
        if (coreDependencies == null) {
            Intrinsics.k("attachedDependencies");
            throw null;
        }
        AbstractC3026C ioDispatcher = coreDependencies.getIoDispatcher();
        CoreDependencies coreDependencies2 = attachedDependencies;
        if (coreDependencies2 == null) {
            Intrinsics.k("attachedDependencies");
            throw null;
        }
        InterfaceC3028E coroutineExceptionHandler = coreDependencies2.getCoroutineExceptionHandler();
        CoreDependencies coreDependencies3 = attachedDependencies;
        if (coreDependencies3 != null) {
            return new VideoAssetDataSource(ioDispatcher, coroutineExceptionHandler, coreDependencies3.getSdkScope(), INSTANCE.getDownloadDependenciesResolver());
        }
        Intrinsics.k("attachedDependencies");
        throw null;
    }

    public final void attach(CoreDependencies dependencies) {
        Intrinsics.d(dependencies, "dependencies");
        attachedDependencies = dependencies;
    }

    public final DownloadDependenciesResolver getDownloadDependenciesResolver() {
        return (DownloadDependenciesResolver) downloadDependenciesResolver.getValue();
    }

    public final AdtechSDKLogger getLogger() {
        CoreDependencies coreDependencies = attachedDependencies;
        if (coreDependencies != null) {
            return coreDependencies.getLogger();
        }
        Intrinsics.k("attachedDependencies");
        throw null;
    }

    public final MediaSourceFactoryProvider getMediaSourceFactoryProvider() {
        return (MediaSourceFactoryProvider) mediaSourceFactoryProvider.getValue();
    }

    public final VideoAssetDataSource getVideoAssetDataSource() {
        return (VideoAssetDataSource) videoAssetDataSource.getValue();
    }

    public final boolean isAttached() {
        return attachedDependencies != null;
    }
}
