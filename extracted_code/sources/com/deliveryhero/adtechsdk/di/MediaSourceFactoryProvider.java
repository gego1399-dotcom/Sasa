package com.deliveryhero.adtechsdk.di;

import F2.InterfaceC0374g;
import G2.e;
import c3.C1572p;
import c3.InterfaceC1549B;
import com.deliveryhero.adtechsdk.infrastructure.util.ExcludeFromCoverage;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ExcludeFromCoverage
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0017\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/deliveryhero/adtechsdk/di/MediaSourceFactoryProvider;", "", "Lkotlin/Lazy;", "LG2/e;", "cacheDataSourceFactory", "LF2/g;", "httpDataSourceFactory", "<init>", "(Lkotlin/Lazy;LF2/g;)V", "", "isCacheEnabled", "Lc3/B;", "getFactory", "(Z)Lc3/B;", "Lkotlin/Lazy;", "LF2/g;", "Lc3/p;", "cachedFactory$delegate", "getCachedFactory", "()Lc3/p;", "cachedFactory", "httpFactory$delegate", "getHttpFactory", "httpFactory", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MediaSourceFactoryProvider {
    private final Lazy<e> cacheDataSourceFactory;

    /* renamed from: cachedFactory$delegate, reason: from kotlin metadata */
    private final Lazy cachedFactory;
    private final InterfaceC0374g httpDataSourceFactory;

    /* renamed from: httpFactory$delegate, reason: from kotlin metadata */
    private final Lazy httpFactory;

    public MediaSourceFactoryProvider(Lazy<e> cacheDataSourceFactory, InterfaceC0374g httpDataSourceFactory) {
        Intrinsics.d(cacheDataSourceFactory, "cacheDataSourceFactory");
        Intrinsics.d(httpDataSourceFactory, "httpDataSourceFactory");
        this.cacheDataSourceFactory = cacheDataSourceFactory;
        this.httpDataSourceFactory = httpDataSourceFactory;
        final int i10 = 0;
        this.cachedFactory = LazyKt.lazy(new Function0(this) { // from class: com.deliveryhero.adtechsdk.di.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MediaSourceFactoryProvider f26649b;

            {
                this.f26649b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C1572p cachedFactory_delegate$lambda$0;
                C1572p httpFactory_delegate$lambda$1;
                switch (i10) {
                    case 0:
                        cachedFactory_delegate$lambda$0 = MediaSourceFactoryProvider.cachedFactory_delegate$lambda$0(this.f26649b);
                        return cachedFactory_delegate$lambda$0;
                    default:
                        httpFactory_delegate$lambda$1 = MediaSourceFactoryProvider.httpFactory_delegate$lambda$1(this.f26649b);
                        return httpFactory_delegate$lambda$1;
                }
            }
        });
        final int i11 = 1;
        this.httpFactory = LazyKt.lazy(new Function0(this) { // from class: com.deliveryhero.adtechsdk.di.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MediaSourceFactoryProvider f26649b;

            {
                this.f26649b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C1572p cachedFactory_delegate$lambda$0;
                C1572p httpFactory_delegate$lambda$1;
                switch (i11) {
                    case 0:
                        cachedFactory_delegate$lambda$0 = MediaSourceFactoryProvider.cachedFactory_delegate$lambda$0(this.f26649b);
                        return cachedFactory_delegate$lambda$0;
                    default:
                        httpFactory_delegate$lambda$1 = MediaSourceFactoryProvider.httpFactory_delegate$lambda$1(this.f26649b);
                        return httpFactory_delegate$lambda$1;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1572p cachedFactory_delegate$lambda$0(MediaSourceFactoryProvider mediaSourceFactoryProvider) {
        return new C1572p(mediaSourceFactoryProvider.cacheDataSourceFactory.getValue());
    }

    private final C1572p getCachedFactory() {
        return (C1572p) this.cachedFactory.getValue();
    }

    private final C1572p getHttpFactory() {
        return (C1572p) this.httpFactory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1572p httpFactory_delegate$lambda$1(MediaSourceFactoryProvider mediaSourceFactoryProvider) {
        return new C1572p(mediaSourceFactoryProvider.httpDataSourceFactory);
    }

    public final InterfaceC1549B getFactory(boolean isCacheEnabled) {
        return (isCacheEnabled && this.cacheDataSourceFactory.isInitialized()) ? getCachedFactory() : getHttpFactory();
    }
}
